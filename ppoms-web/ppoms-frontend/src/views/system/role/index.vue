<template>
  <div class="app-container">
    <div class="filter-container">
      <el-input
        v-model="queryParams.roleName"
        placeholder="Role Name"
        style="width: 200px;"
        class="filter-item"
        @keyup.enter="handleQuery"
      />
      <el-button class="filter-item" type="primary" icon="Search" @click="handleQuery">
        Search
      </el-button>
      <el-button class="filter-item" type="primary" icon="Plus" @click="handleAdd">
        Add Role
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
      <el-table-column label="Role Name" prop="roleName" align="center" />
      <el-table-column label="Role Code" prop="roleCode" align="center" />
      <el-table-column label="Description" prop="description" align="center" />
      <el-table-column label="Create Time" prop="createTime" align="center" width="180" />
      <el-table-column label="Actions" align="center" width="230" class-name="small-padding fixed-width">
        <template #default="scope">
          <el-button type="primary" link icon="Edit" @click="handleEdit(scope.row)">
            Edit
          </el-button>
          <el-button type="primary" link icon="Setting" @click="handlePermission(scope.row)">
            Perms
          </el-button>
          <el-popconfirm title="Are you sure to delete this role?" @confirm="handleDelete(scope.row)">
            <template #reference>
              <el-button type="danger" link icon="Delete">
                Delete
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
        <el-form-item label="Role Name" prop="roleName">
          <el-input v-model="form.roleName" />
        </el-form-item>
        <el-form-item label="Role Code" prop="roleCode">
          <el-input v-model="form.roleCode" />
        </el-form-item>
        <el-form-item label="Description" prop="description">
          <el-input type="textarea" v-model="form.description" />
        </el-form-item>
      </el-form>
      <template #footer>
        <div class="dialog-footer">
          <el-button @click="dialogVisible = false">Cancel</el-button>
          <el-button type="primary" @click="submitForm">Confirm</el-button>
        </div>
      </template>
    </el-dialog>

    <!-- Permission Dialog -->
    <el-dialog title="Assign Permissions" v-model="permDialogVisible" width="500px">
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
          <el-button @click="permDialogVisible = false">Cancel</el-button>
          <el-button type="primary" @click="submitPermForm">Confirm</el-button>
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
  description: ''
})

const rules = {
  roleName: [{ required: true, message: 'Please input role name', trigger: 'blur' }],
  roleCode: [{ required: true, message: 'Please input role code', trigger: 'blur' }]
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
  dialogTitle.value = 'Add Role'
  dialogVisible.value = true
}

const handleEdit = (row: any) => {
  resetForm()
  Object.assign(form, row)
  dialogTitle.value = 'Edit Role'
  dialogVisible.value = true
}

const handleDelete = async (row: any) => {
  try {
    await deleteRole(row.id)
    ElMessage.success('Deleted successfully')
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
          ElMessage.success('Updated successfully')
        } else {
          await addRole(form)
          ElMessage.success('Added successfully')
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
    ElMessage.success('Permissions assigned successfully')
    permDialogVisible.value = false
  } catch (error) {
  }
}

const resetForm = () => {
  form.id = undefined
  form.roleName = ''
  form.roleCode = ''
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
