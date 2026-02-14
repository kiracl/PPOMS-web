<template>
  <div class="app-container">
    <div class="filter-container">
      <el-input
        v-model="queryParams.reconciliationNo"
        placeholder="Reconciliation No"
        style="width: 200px;"
        class="filter-item"
        @keyup.enter="handleQuery"
      />
      <el-button class="filter-item" type="primary" icon="Search" @click="handleQuery">
        Search
      </el-button>
      <el-button class="filter-item" type="primary" icon="Plus" @click="handleAdd">
        Add Reconciliation
      </el-button>
    </div>

    <el-table
      v-loading="loading"
      :data="reconList"
      border
      fit
      highlight-current-row
      style="width: 100%;"
    >
      <el-table-column label="ID" prop="id" align="center" width="80" />
      <el-table-column label="Recon No" prop="reconciliationNo" align="center" />
      <el-table-column label="Supplier" prop="supplier" align="center" />
      <el-table-column label="Total Amount" prop="totalAmount" align="center" />
      <el-table-column label="Status" prop="status" align="center" />
      <el-table-column label="Create Time" prop="createTime" align="center" width="180" />
      <el-table-column label="Actions" align="center" width="180" class-name="small-padding fixed-width">
        <template #default="scope">
          <el-popconfirm title="Are you sure to delete this reconciliation?" @confirm="handleDelete(scope.row)">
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

    <!-- Simple Add Dialog -->
    <el-dialog title="Add Reconciliation" v-model="dialogVisible" width="500px">
      <el-form :model="form" label-width="120px">
        <el-form-item label="Recon No">
          <el-input v-model="form.reconciliationNo" />
        </el-form-item>
        <el-form-item label="Supplier">
          <el-input v-model="form.supplier" />
        </el-form-item>
        <el-form-item label="Total Amount">
          <el-input-number v-model="form.totalAmount" :min="0" style="width: 100%" />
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
import { getReconciliationPage, addReconciliation, deleteReconciliation } from '@/api/business/reconciliation'
import { ElMessage } from 'element-plus'

const loading = ref(false)
const total = ref(0)
const reconList = ref([])
const dialogVisible = ref(false)

const queryParams = reactive({
  pageNum: 1,
  pageSize: 10,
  reconciliationNo: ''
})

const form = reactive({
  reconciliationNo: '',
  supplier: '',
  totalAmount: 0
})

onMounted(() => {
  handleQuery()
})

const handleQuery = async () => {
  loading.value = true
  try {
    const res = await getReconciliationPage(queryParams)
    reconList.value = res.data.records
    total.value = res.data.total
  } finally {
    loading.value = false
  }
}

const handleAdd = () => {
  form.reconciliationNo = ''
  form.supplier = ''
  form.totalAmount = 0
  dialogVisible.value = true
}

const handleDelete = async (row: any) => {
  try {
    await deleteReconciliation(row.id)
    ElMessage.success('Deleted successfully')
    handleQuery()
  } catch (error) {
  }
}

const submitForm = async () => {
  try {
    await addReconciliation(form)
    ElMessage.success('Added successfully')
    dialogVisible.value = false
    handleQuery()
  } catch (error) {
  }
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
