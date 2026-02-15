<template>
  <div class="app-container">
    <div class="filter-container">
      <el-input
        v-model="queryParams.roleName"
        placeholder="角色名称"
        style="width: 200px;"
        class="filter-item"
        @keyup.enter="handleQuery"
      />
      <el-button class="filter-item" type="primary" icon="Search" @click="handleQuery">
        搜索
      </el-button>
      <el-button class="filter-item" type="primary" icon="Plus" @click="handleAdd">
        新增角色
      </el-button>
    </div>

    <el-table
      v-loading="loading"
      :data="roleList"
      border
      fit
      highlight-current-row
      style="width: 100%;"
    >
      <el-table-column label="ID" prop="id" align="center" width="80" />
      <el-table-column label="角色名称" prop="roleName" align="center" />
      <el-table-column label="角色编码" prop="roleCode" align="center" />
      <el-table-column label="数据权限" prop="dataScope" align="center">
        <template #default="scope">
          <el-tag v-if="scope.row.dataScope === '1'" type="danger">全部数据</el-tag>
          <el-tag v-else-if="scope.row.dataScope === '2'" type="warning">本部门数据</el-tag>
          <el-tag v-else type="info">仅本人数据</el-tag>
        </template>
      </el-table-column>
      <el-table-column label="描述" prop="description" align="center" />
      <el-table-column label="创建时间" prop="createTime" align="center" width="180" />
      <el-table-column label="操作" align="center" width="230" class-name="small-padding fixed-width">
        <template #default="scope">
          <el-button type="primary" link icon="Edit" @click="handleEdit(scope.row)">
            编辑
          </el-button>
          <el-button type="primary" link icon="Setting" @click="handlePermission(scope.row)">
            权限
          </el-button>
          <el-popconfirm title="确定删除该角色吗？" @confirm="handleDelete(scope.row)">
            <template #reference>
              <el-button type="danger" link icon="Delete">
                删除
              </el-button>
            </template>
          </el-popconfirm>
        </template>
      </el-table-column>
    </el-table>

    <div class="pagination-container">
      <el-pagination
        v-model:current-page="queryParams.pageNum"
        v-model:page-size="queryParams.pageSize"
        :page-sizes="[10, 20, 30, 50]"
        layout="total, sizes, prev, pager, next, jumper"
        :total="total"
        @size-change="handleQuery"
        @current-change="handleQuery"
      />
    </div>

    <!-- Role Dialog -->
    <el-dialog :title="dialogTitle" v-model="dialogVisible" width="500px">
      <el-form ref="formRef" :model="form" :rules="rules" label-width="100px">
        <el-form-item label="角色名称" prop="roleName">
          <el-input v-model="form.roleName" placeholder="请输入角色名称" />
        </el-form-item>
        <el-form-item label="角色编码" prop="roleCode">
          <el-input v-model="form.roleCode" placeholder="请输入角色编码" />
        </el-form-item>
        <el-form-item label="数据权限" prop="dataScope">
          <el-select v-model="form.dataScope" placeholder="请选择数据权限">
            <el-option label="全部数据权限" value="1" />
            <el-option label="本部门数据权限" value="2" />
            <el-option label="仅本人数据权限" value="3" />
          </el-select>
        </el-form-item>
        <el-form-item label="描述" prop="description">
          <el-input type="textarea" v-model="form.description" placeholder="请输入描述" />
        </el-form-item>
      </el-form>
      <template #footer>
        <div class="dialog-footer">
          <el-button @click="dialogVisible = false">取消</el-button>
          <el-button type="primary" @click="submitForm">确定</el-button>
        </div>
      </template>
    </el-dialog>

    <!-- Permission Dialog -->
    <el-dialog title="分配权限" v-model="permDialogVisible" width="500px">
      <el-tree
        ref="menuTreeRef"
        :data="menuOptions"
        :props="{ label: 'menuName', children: 'children' }"
        show-checkbox
        node-key="id"
        default-expand-all
      />
      <template #footer>
        <div class="dialog-footer">
          <el-button @click="permDialogVisible = false">取消</el-button>
          <el-button type="primary" @click="submitPermForm">确定</el-button>
        </div>
      </template>
    </el-dialog>
  </div>
</template>

<script setup lang="ts">
import { ref, reactive, onMounted, nextTick } from 'vue'
import { getRolePage, addRole, updateRole, deleteRole, getRoleMenuIds, saveRoleMenus } from '@/api/system/role'
import { getMenuTree } from '@/api/system/menu'
import { ElMessage, type FormInstance, type ElTree } from 'element-plus'

const loading = ref(false)
const total = ref(0)
const roleList = ref([])
const dialogVisible = ref(false)
const dialogTitle = ref('')
const formRef = ref<FormInstance>()
const permDialogVisible = ref(false)
const menuOptions = ref([])
const menuTreeRef = ref<InstanceType<typeof ElTree>>()
const currentRoleId = ref<number>()

const queryParams = reactive({
  pageNum: 1,
  pageSize: 10,
  roleName: ''
})

const form = reactive({
  id: undefined,
  roleName: '',
  roleCode: '',
  dataScope: '3',
  description: ''
})

const rules = {
  roleName: [{ required: true, message: '请输入角色名称', trigger: 'blur' }],
  roleCode: [{ required: true, message: '请输入角色编码', trigger: 'blur' }]
}

onMounted(() => {
  handleQuery()
})

const handleQuery = async () => {
  loading.value = true
  try {
    const res = await getRolePage(queryParams)
    roleList.value = res.data.records
    total.value = res.data.total
  } finally {
    loading.value = false
  }
}

const handleAdd = () => {
  resetForm()
  dialogTitle.value = '新增角色'
  dialogVisible.value = true
}

const handleEdit = (row: any) => {
  resetForm()
  Object.assign(form, row)
  dialogTitle.value = '编辑角色'
  dialogVisible.value = true
}

const handleDelete = async (row: any) => {
  try {
    await deleteRole(row.id)
    ElMessage.success('删除成功')
    handleQuery()
  } catch (error) {
  }
}

const submitForm = async () => {
  if (!formRef.value) return
  await formRef.value.validate(async (valid) => {
    if (valid) {
      try {
        if (form.id) {
          await updateRole(form)
          ElMessage.success('更新成功')
        } else {
          await addRole(form)
          ElMessage.success('新增成功')
        }
        dialogVisible.value = false
        handleQuery()
      } catch (error) {
      }
    }
  })
}

const handlePermission = async (row: any) => {
  currentRoleId.value = row.id
  permDialogVisible.value = true
  // Fetch menu tree
  const menuRes = await getMenuTree()
  menuOptions.value = menuRes.data
  // Fetch role menus
  const roleMenusRes = await getRoleMenuIds(row.id)
  nextTick(() => {
    menuTreeRef.value?.setCheckedKeys(roleMenusRes.data, false)
  })
}

const submitPermForm = async () => {
  if (!currentRoleId.value || !menuTreeRef.value) return
  const checkedKeys = menuTreeRef.value.getCheckedKeys()
  const halfCheckedKeys = menuTreeRef.value.getHalfCheckedKeys()
  const finalKeys = [...checkedKeys, ...halfCheckedKeys]
  
  try {
    await saveRoleMenus(currentRoleId.value, finalKeys as number[])
    ElMessage.success('权限分配成功')
    permDialogVisible.value = false
  } catch (error) {
  }
}

const resetForm = () => {
  form.id = undefined
  form.roleName = ''
  form.roleCode = ''
  form.dataScope = '3'
  form.description = ''
}
</script>

<style scoped lang="scss">
.app-container {
  padding: 20px;
}
.filter-container {
  margin-bottom: 20px;
  .filter-item {
    margin-right: 10px;
  }
}
.pagination-container {
  margin-top: 20px;
  display: flex;
  justify-content: flex-end;
}
</style>
