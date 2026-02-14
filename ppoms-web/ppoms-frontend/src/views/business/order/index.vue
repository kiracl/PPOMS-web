<template>
  <div class="app-container">
    <div class="filter-container">
      <el-input
        v-model="queryParams.number"
        placeholder="Order Number"
        style="width: 200px;"
        class="filter-item"
        @keyup.enter="handleQuery"
      />
      <el-button class="filter-item" type="primary" icon="Search" @click="handleQuery">
        Search
      </el-button>
      <el-button class="filter-item" type="success" icon="MagicStick" @click="handleGenerate">
        Generate from Plan
      </el-button>
      <el-button class="filter-item" type="warning" icon="Download" @click="handleExport">
        Export
      </el-button>
    </div>

    <el-table
      v-loading="loading"
      :data="orderList"
      border
      fit
      highlight-current-row
      style="width: 100%;"
    >
      <el-table-column label="Order Number" prop="number" align="center" width="200" />
      <el-table-column label="YYMM" prop="yymm" align="center" width="100" />
      <el-table-column label="Category" prop="category" align="center" width="100" />
      <el-table-column label="Task Name" prop="taskName" align="center" />
      <el-table-column label="Unit" prop="unit" align="center" width="120" />
      <el-table-column label="Date" prop="date" align="center" width="120" />
      <el-table-column label="Actions" align="center" width="180" class-name="small-padding fixed-width">
        <template #default="scope">
          <el-button type="primary" link icon="View" @click="handleDetail(scope.row)">
            Detail
          </el-button>
          <el-popconfirm title="Are you sure to delete this order?" @confirm="handleDelete(scope.row)">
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

    <!-- Generate Dialog -->
    <el-dialog title="Generate Order from Plan" v-model="generateDialogVisible" width="500px">
      <el-form :model="generateForm" label-width="100px">
        <el-form-item label="Plan ID">
          <el-input v-model="generateForm.planId" placeholder="Enter Plan ID (e.g. 1)" />
        </el-form-item>
      </el-form>
      <template #footer>
        <div class="dialog-footer">
          <el-button @click="generateDialogVisible = false">Cancel</el-button>
          <el-button type="primary" @click="confirmGenerate">Generate</el-button>
        </div>
      </template>
    </el-dialog>
  </div>
</template>

<script setup lang="ts">
import { ref, reactive, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import { getOrderPage, deleteOrder, generateOrder, exportOrder } from '@/api/business/order'
import { ElMessage } from 'element-plus'

const router = useRouter()
const loading = ref(false)
const total = ref(0)
const orderList = ref([])
const generateDialogVisible = ref(false)
const generateForm = reactive({
  planId: ''
})

const queryParams = reactive({
  pageNum: 1,
  pageSize: 10,
  number: ''
})

onMounted(() => {
  handleQuery()
})

const handleQuery = async () => {
  loading.value = true
  try {
    const res = await getOrderPage(queryParams)
    orderList.value = res.data.records
    total.value = res.data.total
  } finally {
    loading.value = false
  }
}

const handleDetail = (row: any) => {
  router.push(`/business/order/detail/${row.number}`)
}

const handleDelete = async (row: any) => {
  try {
    await deleteOrder(row.number)
    ElMessage.success('Deleted successfully')
    handleQuery()
  } catch (error) {
  }
}

const handleGenerate = () => {
  generateForm.planId = ''
  generateDialogVisible.value = true
}

const confirmGenerate = async () => {
  if (!generateForm.planId) return
  try {
    await generateOrder(Number(generateForm.planId))
    ElMessage.success('Generated successfully')
    generateDialogVisible.value = false
    handleQuery()
  } catch (error) {
  }
}

const handleExport = async () => {
  try {
    const res = await exportOrder()
    const blob = new Blob([res as any], { type: 'application/vnd.openxmlformats-officedocument.spreadsheetml.sheet' })
    const link = document.createElement('a')
    link.href = URL.createObjectURL(blob)
    link.download = 'Orders.xlsx'
    link.click()
    URL.revokeObjectURL(link.href)
  } catch (error) {
    ElMessage.error('Export failed')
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
