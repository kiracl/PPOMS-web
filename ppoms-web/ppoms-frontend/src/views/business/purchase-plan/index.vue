<template>
  <div class="app-container">
    <div class="filter-container">
      <el-input
        v-model="queryParams.planMonth"
        placeholder="Plan Month (e.g. 2601)"
        style="width: 200px;"
        class="filter-item"
        @keyup.enter="handleQuery"
      />
      <el-input
        v-model="queryParams.department"
        placeholder="Department"
        style="width: 200px;"
        class="filter-item"
        @keyup.enter="handleQuery"
      />
      <el-button class="filter-item" type="primary" icon="Search" @click="handleQuery">
        Search
      </el-button>
      <el-button class="filter-item" type="primary" icon="Plus" @click="handleAdd">
        Create Plan
      </el-button>
    </div>

    <el-table
      v-loading="loading"
      :data="planList"
      border
      fit
      highlight-current-row
      style="width: 100%;"
    >
      <el-table-column label="ID" prop="id" align="center" width="80" />
      <el-table-column label="Plan Month" prop="planMonth" align="center" />
      <el-table-column label="Department" prop="department" align="center" />
      <el-table-column label="Status" prop="status" align="center">
        <template #default="scope">
          <el-tag :type="statusMap[scope.row.status]?.type || 'info'">
            {{ statusMap[scope.row.status]?.label || scope.row.status }}
          </el-tag>
        </template>
      </el-table-column>
      <el-table-column label="Create By" prop="createBy" align="center" />
      <el-table-column label="Create Time" prop="createTime" align="center" width="180" />
      <el-table-column label="Actions" align="center" width="230" class-name="small-padding fixed-width">
        <template #default="scope">
          <el-button type="primary" link icon="Edit" @click="handleEdit(scope.row)">
            Edit
          </el-button>
          <el-popconfirm title="Are you sure to delete this plan?" @confirm="handleDelete(scope.row)">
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
  </div>
</template>

<script setup lang="ts">
import { ref, reactive, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import { getPurchasePlanPage, deletePurchasePlan } from '@/api/business/purchase-plan'
import { ElMessage } from 'element-plus'

const router = useRouter()
const loading = ref(false)
const total = ref(0)
const planList = ref([])

const queryParams = reactive({
  pageNum: 1,
  pageSize: 10,
  planMonth: '',
  department: ''
})

const statusMap: Record<string, { label: string, type: string }> = {
  '0': { label: 'Draft', type: 'info' },
  '1': { label: 'Submitted', type: 'primary' },
  '2': { label: 'Approved', type: 'success' }
}

onMounted(() => {
  handleQuery()
})

const handleQuery = async () => {
  loading.value = true
  try {
    const res = await getPurchasePlanPage(queryParams)
    planList.value = res.data.records
    total.value = res.data.total
  } finally {
    loading.value = false
  }
}

const handleAdd = () => {
  router.push('/business/purchase-plan/edit')
}

const handleEdit = (row: any) => {
  router.push(`/business/purchase-plan/edit/${row.id}`)
}

const handleDelete = async (row: any) => {
  try {
    await deletePurchasePlan(row.id)
    ElMessage.success('Deleted successfully')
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
