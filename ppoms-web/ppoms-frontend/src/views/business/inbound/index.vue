<template>
  <div class="app-container">
    <div class="filter-container">
      <el-input
        v-model="queryParams.inboundNo"
        placeholder="Inbound No"
        style="width: 200px;"
        class="filter-item"
        @keyup.enter="handleQuery"
      />
      <el-input
        v-model="queryParams.orderNo"
        placeholder="Order No"
        style="width: 200px;"
        class="filter-item"
        @keyup.enter="handleQuery"
      />
      <el-button class="filter-item" type="primary" icon="Search" @click="handleQuery">
        Search
      </el-button>
      <el-button class="filter-item" type="primary" icon="Plus" @click="handleAdd">
        Add Inbound
      </el-button>
    </div>

    <el-table
      v-loading="loading"
      :data="inboundList"
      border
      fit
      highlight-current-row
      style="width: 100%;"
    >
      <el-table-column label="ID" prop="id" align="center" width="80" />
      <el-table-column label="Inbound No" prop="inboundNo" align="center" />
      <el-table-column label="Order No" prop="orderNo" align="center" />
      <el-table-column label="Spec Model" prop="specModel" align="center" />
      <el-table-column label="Order Qty" prop="orderQty" align="center" />
      <el-table-column label="Inbound Qty" prop="inboundQty" align="center" />
      <el-table-column label="Warehouse" prop="warehouseNo" align="center" />
      <el-table-column label="Inbound Date" prop="inboundDate" align="center" />
      <el-table-column label="Operator" prop="operator" align="center" />
      <el-table-column label="Actions" align="center" width="180" class-name="small-padding fixed-width">
        <template #default="scope">
          <el-button type="primary" link icon="Edit" @click="handleEdit(scope.row)">
            Edit
          </el-button>
          <el-popconfirm title="Are you sure to delete this inbound order?" @confirm="handleDelete(scope.row)">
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
    <el-dialog :title="dialogTitle" v-model="dialogVisible" width="600px">
      <el-form ref="formRef" :model="form" :rules="rules" label-width="120px">
        <el-form-item label="Inbound No" prop="inboundNo">
          <el-input v-model="form.inboundNo" />
        </el-form-item>
        <el-form-item label="Order No" prop="orderNo">
          <el-input v-model="form.orderNo" />
        </el-form-item>
        <el-form-item label="Spec Model" prop="specModel">
          <el-input v-model="form.specModel" />
        </el-form-item>
        <el-form-item label="Order Qty" prop="orderQty">
          <el-input-number v-model="form.orderQty" :min="0" style="width: 100%" />
        </el-form-item>
        <el-form-item label="Inbound Qty" prop="inboundQty">
          <el-input-number v-model="form.inboundQty" :min="0" style="width: 100%" />
        </el-form-item>
        <el-form-item label="Warehouse No" prop="warehouseNo">
          <el-input v-model="form.warehouseNo" />
        </el-form-item>
        <el-form-item label="Inbound Date" prop="inboundDate">
          <el-date-picker v-model="form.inboundDate" type="date" value-format="YYYY-MM-DD" style="width: 100%" />
        </el-form-item>
        <el-form-item label="Operator" prop="operator">
          <el-input v-model="form.operator" />
        </el-form-item>
        <el-form-item label="Remarks" prop="remarks">
          <el-input type="textarea" v-model="form.remarks" />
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
import { getInboundOrderPage, addInboundOrder, updateInboundOrder, deleteInboundOrder } from '@/api/business/inbound'
import { ElMessage, type FormInstance } from 'element-plus'

const loading = ref(false)
const total = ref(0)
const inboundList = ref([])
const dialogVisible = ref(false)
const dialogTitle = ref('')
const formRef = ref<FormInstance>()

const queryParams = reactive({
  pageNum: 1,
  pageSize: 10,
  inboundNo: '',
  orderNo: ''
})

const form = reactive({
  id: undefined,
  inboundNo: '',
  orderNo: '',
  specModel: '',
  orderQty: 0,
  inboundQty: 0,
  warehouseNo: '',
  inboundDate: '',
  operator: '',
  remarks: ''
})

const rules = {
  inboundNo: [{ required: true, message: 'Required', trigger: 'blur' }],
  orderNo: [{ required: true, message: 'Required', trigger: 'blur' }]
}

onMounted(() => {
  handleQuery()
})

const handleQuery = async () => {
  loading.value = true
  try {
    const res = await getInboundOrderPage(queryParams)
    inboundList.value = res.data.records
    total.value = res.data.total
  } finally {
    loading.value = false
  }
}

const handleAdd = () => {
  resetForm()
  dialogTitle.value = 'Add Inbound Order'
  dialogVisible.value = true
}

const handleEdit = (row: any) => {
  resetForm()
  Object.assign(form, row)
  dialogTitle.value = 'Edit Inbound Order'
  dialogVisible.value = true
}

const handleDelete = async (row: any) => {
  try {
    await deleteInboundOrder(row.id)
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
          await updateInboundOrder(form)
          ElMessage.success('Updated successfully')
        } else {
          await addInboundOrder(form)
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
  form.inboundNo = ''
  form.orderNo = ''
  form.specModel = ''
  form.orderQty = 0
  form.inboundQty = 0
  form.warehouseNo = ''
  form.inboundDate = ''
  form.operator = ''
  form.remarks = ''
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
