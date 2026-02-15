<template>
  <div class="app-container">
    <div class="filter-container">
      <el-button class="filter-item" type="primary" icon="Plus" @click="handleAdd">
        新增菜单
      </el-button>
    </div>

    <el-table
      v-loading="loading"
      :data="menuList"
      row-key="id"
      border
      default-expand-all
      :tree-props="{ children: 'children', hasChildren: 'hasChildren' }"
    >
      <el-table-column label="菜单名称" prop="menuName" width="200" />
      <el-table-column label="图标" prop="icon" align="center" width="80">
        <template #default="scope">
            <el-icon v-if="scope.row.icon">
                <component :is="scope.row.icon" />
            </el-icon>
        </template>
      </el-table-column>
      <el-table-column label="排序" prop="orderNum" align="center" width="80" />
      <el-table-column label="路由路径" prop="path" />
      <el-table-column label="组件路径" prop="component" />
      <el-table-column label="权限标识" prop="perms" />
      <el-table-column label="类型" prop="menuType" align="center" width="80">
        <template #default="scope">
          <el-tag v-if="scope.row.menuType === 'M'" type="warning">目录</el-tag>
          <el-tag v-else-if="scope.row.menuType === 'C'" type="success">菜单</el-tag>
          <el-tag v-else type="info">按钮</el-tag>
        </template>
      </el-table-column>
      <el-table-column label="操作" align="center" width="200" class-name="small-padding fixed-width">
        <template #default="scope">
          <el-button type="primary" link icon="Edit" @click="handleEdit(scope.row)">
            编辑
          </el-button>
          <el-button type="primary" link icon="Plus" @click="handleAdd(scope.row)">
            新增
          </el-button>
          <el-popconfirm title="确定删除该菜单吗？" @confirm="handleDelete(scope.row)">
            <template #reference>
              <el-button type="danger" link icon="Delete">
                删除
              </el-button>
            </template>
          </el-popconfirm>
        </template>
      </el-table-column>
    </el-table>

    <!-- Dialog -->
    <el-dialog :title="dialogTitle" v-model="dialogVisible" width="600px">
      <el-form ref="formRef" :model="form" :rules="rules" label-width="100px">
        <el-form-item label="上级菜单" prop="parentId">
          <el-tree-select
            v-model="form.parentId"
            :data="menuOptions"
            :props="{ label: 'menuName', children: 'children', value: 'id' }"
            check-strictly
            placeholder="选择上级菜单"
          />
        </el-form-item>
        <el-form-item label="菜单类型" prop="menuType">
          <el-radio-group v-model="form.menuType">
            <el-radio label="M">目录</el-radio>
            <el-radio label="C">菜单</el-radio>
            <el-radio label="F">按钮</el-radio>
          </el-radio-group>
        </el-form-item>
        <el-form-item label="菜单名称" prop="menuName">
          <el-input v-model="form.menuName" placeholder="请输入菜单名称" />
        </el-form-item>
        <el-form-item v-if="form.menuType !== 'F'" label="图标" prop="icon">
          <el-input v-model="form.icon" placeholder="例如: user" />
        </el-form-item>
        <el-form-item v-if="form.menuType !== 'F'" label="路由路径" prop="path">
          <el-input v-model="form.path" placeholder="请输入路由路径" />
        </el-form-item>
        <el-form-item v-if="form.menuType === 'C'" label="组件路径" prop="component">
          <el-input v-model="form.component" placeholder="请输入组件路径" />
        </el-form-item>
        <el-form-item v-if="form.menuType !== 'M'" label="权限标识" prop="perms">
          <el-input v-model="form.perms" placeholder="请输入权限标识" />
        </el-form-item>
        <el-form-item label="排序" prop="orderNum">
          <el-input-number v-model="form.orderNum" :min="0" />
        </el-form-item>
      </el-form>
      <template #footer>
        <div class="dialog-footer">
          <el-button @click="dialogVisible = false">取消</el-button>
          <el-button type="primary" @click="submitForm">确定</el-button>
        </div>
      </template>
    </el-dialog>
  </div>
</template>

<script setup lang="ts">
import { ref, reactive, onMounted } from 'vue'
import { getMenuTree, addMenu, updateMenu, deleteMenu } from '@/api/system/menu'
import { ElMessage, type FormInstance } from 'element-plus'

const loading = ref(false)
const menuList = ref([])
const menuOptions = ref<any[]>([])
const dialogVisible = ref(false)
const dialogTitle = ref('')
const formRef = ref<FormInstance>()

const form = reactive({
  id: undefined,
  parentId: 0,
  menuName: '',
  icon: '',
  menuType: 'M',
  orderNum: 0,
  path: '',
  component: '',
  perms: ''
})

const rules = {
  menuName: [{ required: true, message: '请输入菜单名称', trigger: 'blur' }],
  orderNum: [{ required: true, message: '请输入排序', trigger: 'blur' }]
}

onMounted(() => {
  handleQuery()
})

const handleQuery = async () => {
  loading.value = true
  try {
    const res = await getMenuTree()
    menuList.value = res.data
    // Build options for tree select (add root node)
    menuOptions.value = [{ id: 0, menuName: '主类目', children: res.data }]
  } finally {
    loading.value = false
  }
}

const handleAdd = (row?: any) => {
  resetForm()
  if (row && row.id) {
    form.parentId = row.id
  }
  dialogTitle.value = '新增菜单'
  dialogVisible.value = true
}

const handleEdit = (row: any) => {
  resetForm()
  Object.assign(form, row)
  dialogTitle.value = '编辑菜单'
  dialogVisible.value = true
}

const handleDelete = async (row: any) => {
  try {
    await deleteMenu(row.id)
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
          await updateMenu(form)
          ElMessage.success('更新成功')
        } else {
          await addMenu(form)
          ElMessage.success('新增成功')
        }
        dialogVisible.value = false
        handleQuery()
      } catch (error) {
      }
    }
  })
}

const resetForm = () => {
  form.id = undefined
  form.parentId = 0
  form.menuName = ''
  form.icon = ''
  form.menuType = 'M'
  form.orderNum = 0
  form.path = ''
  form.component = ''
  form.perms = ''
}
</script>

<style scoped lang="scss">
.app-container {
  padding: 20px;
}
.filter-container {
  margin-bottom: 20px;
}
</style>
