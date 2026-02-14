<template>
  <div class="app-container">
    <div class="filter-container">
      <el-input
        v-model="queryParams.name"
        placeholder="Supplier Name"
        style="width: 200px;"
        class="filter-item"
        @keyup.enter="handleQuery"
      />
      <el-button class="filter-item" type="primary" icon="Search" @click="handleQuery">
        Search
      </el-button>
      <el-button class="filter-item" type="primary" icon="Plus" @click="handleAdd">
        Add Supplier
      </el-button>
    </div>

    <el-table
      v-loading="loading"
      :data="supplierList"
      border
      fit
      highlight-current-row
      style="width: 100%;"
    >
      <el-table-column label="ID" prop="id" align="center" width="80" />
      <el-table-column label="Name" prop="name" align="center" />
      <el-table-column label="Code" prop="code" align="center" />
      <el-table-column label="Contact" prop="contact" align="center" />
      <el-table-column label="Phone" prop="phone" align="center" />
      <el-table-column label="Status" prop="status" align="center">
        <template #default="scope">
          <el-tag :type="scope.row.status === '0' ? 'success' : 'danger'">
            {{ scope.row.status === '0' ? 'Active' : 'Disabled' }}
          </el-tag>
        </template>
      </el-table-column>
      <el-table-column label="Create Time" prop="createTime" align="center" width="180" />
      <el-table-column label="Actions" align="center" width="230" class-name="small-padding fixed-width">
        <template #default="scope">
          <el-button type="primary" link icon="Edit" @click="handleEdit(scope.row)">
            Edit
          </el-button>
          <el-popconfirm title="Are you sure to delete this supplier?" @confirm="handleDelete(scope.row)">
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

    <!-- Dialog -->
    <el-dialog :title="dialogTitle" v-model="dialogVisible" width="500px">
      <el-form ref="formRef" :model="form" :rules="rules" label-width="100px">
        <el-form-item label="Name" prop="name">
          <el-input v-model="form.name" />
        </el-form-item>
        <el-form-item label="Code" prop="code">
          <el-input v-model="form.code" />
        </el-form-item>
        <el-form-item label="Contact" prop="contact">
          <el-input v-model="form.contact" />
        </el-form-item>
        <el-form-item label="Phone" prop="phone">
          <el-input v-model="form.phone" />
        </el-form-item>
        <el-form-item label="Address" prop="address">
          <el-input type="textarea" v-model="form.address" />
        </el-form-item>
        <el-form-item label="Status" prop="status">
          <el-radio-group v-model="form.status">
            <el-radio label="0">Active</el-radio>
            <el-radio label="1">Disabled</el-radio>
          </el-radio-group>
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
import { getSupplierPage, addSupplier, updateSupplier, deleteSupplier } from '@/api/business/supplier'
import { ElMessage, type FormInstance } from 'element-plus'

const loading = ref(false)
const total = ref(0)
const supplierList = ref([])
const dialogVisible = ref(false)
const dialogTitle = ref('')
const formRef = ref<FormInstance>()

const queryParams = reactive({
  pageNum: 1,
  pageSize: 10,
  name: ''
})

const form = reactive({
  id: undefined,
  name: '',
  code: '',
  contact: '',
  phone: '',
  address: '',
  status: '0'
})

const rules = {
  name: [{ required: true, message: 'Please input supplier name', trigger: 'blur' }]
}

onMounted(() => {
  handleQuery()
})

const handleQuery = async () => {
  loading.value = true
  try {
    const res = await getSupplierPage(queryParams)
    supplierList.value = res.data.records
    total.value = res.data.total
  } finally {
    loading.value = false
  }
}

const handleAdd = () => {
  resetForm()
  dialogTitle.value = 'Add Supplier'
  dialogVisible.value = true
}

const handleEdit = (row: any) => {
  resetForm()
  Object.assign(form, row)
  dialogTitle.value = 'Edit Supplier'
  dialogVisible.value = true
}

const handleDelete = async (row: any) => {
  try {
    await deleteSupplier(row.id)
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
          await updateSupplier(form)
          ElMessage.success('Updated successfully')
        } else {
          await addSupplier(form)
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
  form.name = ''
  form.code = ''
  form.contact = ''
  form.phone = ''
  form.address = ''
  form.status = '0'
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
