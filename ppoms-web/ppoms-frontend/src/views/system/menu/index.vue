<template>
  <div class="app-container">
    <div class="filter-container">
      <el-button class="filter-item" type="primary" icon="Plus" @click="handleAdd">
        Add Menu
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
      <el-table-column label="Menu Name" prop="menuName" width="200" />
      <el-table-column label="Icon" prop="icon" align="center" width="80">
        <template #default="scope">
            <el-icon v-if="scope.row.icon">
                <component :is="scope.row.icon" />
            </el-icon>
        </template>
      </el-table-column>
      <el-table-column label="Order" prop="orderNum" align="center" width="80" />
      <el-table-column label="Path" prop="path" />
      <el-table-column label="Component" prop="component" />
      <el-table-column label="Perms" prop="perms" />
      <el-table-column label="Type" prop="menuType" align="center" width="80">
        <template #default="scope">
          <el-tag v-if="scope.row.menuType === 'M'" type="warning">Dir</el-tag>
          <el-tag v-else-if="scope.row.menuType === 'C'" type="success">Menu</el-tag>
          <el-tag v-else type="info">Btn</el-tag>
        </template>
      </el-table-column>
      <el-table-column label="Actions" align="center" width="200" class-name="small-padding fixed-width">
        <template #default="scope">
          <el-button type="primary" link icon="Edit" @click="handleEdit(scope.row)">
            Edit
          </el-button>
          <el-button type="primary" link icon="Plus" @click="handleAdd(scope.row)">
            Add
          </el-button>
          <el-popconfirm title="Are you sure to delete this menu?" @confirm="handleDelete(scope.row)">
            <template #reference>
              <el-button type="danger" link icon="Delete">
                Delete
              </el-button>
            </template>
          </el-popconfirm>
        </template>
      </el-table-column>
    </el-table>

    <!-- Dialog -->
    <el-dialog :title="dialogTitle" v-model="dialogVisible" width="600px">
      <el-form ref="formRef" :model="form" :rules="rules" label-width="100px">
        <el-form-item label="Parent Menu" prop="parentId">
          <el-tree-select
            v-model="form.parentId"
            :data="menuOptions"
            :props="{ label: 'menuName', children: 'children', value: 'id' }"
            check-strictly
            placeholder="Select Parent Menu"
          />
        </el-form-item>
        <el-form-item label="Menu Type" prop="menuType">
          <el-radio-group v-model="form.menuType">
            <el-radio label="M">Directory</el-radio>
            <el-radio label="C">Menu</el-radio>
            <el-radio label="F">Button</el-radio>
          </el-radio-group>
        </el-form-item>
        <el-form-item label="Menu Name" prop="menuName">
          <el-input v-model="form.menuName" />
        </el-form-item>
        <el-form-item v-if="form.menuType !== 'F'" label="Icon" prop="icon">
          <el-input v-model="form.icon" placeholder="e.g. user" />
        </el-form-item>
        <el-form-item v-if="form.menuType !== 'F'" label="Path" prop="path">
          <el-input v-model="form.path" />
        </el-form-item>
        <el-form-item v-if="form.menuType === 'C'" label="Component" prop="component">
          <el-input v-model="form.component" />
        </el-form-item>
        <el-form-item v-if="form.menuType !== 'M'" label="Perms" prop="perms">
          <el-input v-model="form.perms" />
        </el-form-item>
        <el-form-item label="Order" prop="orderNum">
          <el-input-number v-model="form.orderNum" :min="0" />
        </el-form-item>
      </el-form>
      <template #footer>
        <div class="dialog-footer">
          <el-button @click="dialogVisible = false">Cancel</el-button>
          <el-button type="primary" @click="submitForm">Confirm</el-button>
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
  menuName: [{ required: true, message: 'Please input menu name', trigger: 'blur' }],
  orderNum: [{ required: true, message: 'Please input order', trigger: 'blur' }]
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
    menuOptions.value = [{ id: 0, menuName: 'Main Root', children: res.data }]
  } finally {
    loading.value = false
  }
}

const handleAdd = (row?: any) => {
  resetForm()
  if (row && row.id) {
    form.parentId = row.id
  }
  dialogTitle.value = 'Add Menu'
  dialogVisible.value = true
}

const handleEdit = (row: any) => {
  resetForm()
  Object.assign(form, row)
  dialogTitle.value = 'Edit Menu'
  dialogVisible.value = true
}

const handleDelete = async (row: any) => {
  try {
    await deleteMenu(row.id)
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
          await updateMenu(form)
          ElMessage.success('Updated successfully')
        } else {
          await addMenu(form)
          ElMessage.success('Added successfully')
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
