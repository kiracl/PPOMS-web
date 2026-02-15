<template>
  <div class="app-container">
    <div class="filter-container">
      <el-input
        v-model="queryParams.taskName"
        placeholder="任务名称"
        style="width: 200px;"
        class="filter-item"
        @keyup.enter="handleQuery"
      />
      <DictSelect
        v-model="queryParams.planMonth"
        dict-type="business_plan_month"
        placeholder="计划月份"
        style="width: 200px;"
        class="filter-item"
        @change="handleQuery"
      />
      <el-tree-select
        v-model="queryParams.deptId"
        :data="deptOptions"
        :props="{ value: 'id', label: 'deptName', children: 'children' }"
        value-key="id"
        placeholder="部门"
        check-strictly
        style="width: 200px;"
        class="filter-item"
        @change="handleQuery"
      />
      <el-button class="filter-item" type="primary" icon="Search" @click="handleQuery">
        搜索
      </el-button>
      <el-button class="filter-item" type="primary" icon="Plus" @click="handleAdd">
        创建计划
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
      <el-table-column label="任务名称" prop="taskName" align="center" show-overflow-tooltip />
      <el-table-column label="计划月份" prop="planMonth" align="center" />
      <el-table-column label="部门" prop="department" align="center" />
      <el-table-column label="状态" prop="status" align="center">
        <template #default="scope">
          <el-tag :type="statusMap[scope.row.status]?.type || 'info'">
            {{ statusMap[scope.row.status]?.label || scope.row.status }}
          </el-tag>
        </template>
      </el-table-column>
      <el-table-column label="总金额" prop="totalAmount" align="center">
        <template #default="scope">
          {{ formatMoney(scope.row.totalAmount) }}
        </template>
      </el-table-column>
      <el-table-column label="操作" align="center" width="230" class-name="small-padding fixed-width">
        <template #default="scope">
          <el-button type="primary" link icon="Edit" @click="handleEdit(scope.row)">
            编辑
          </el-button>
          <el-popconfirm title="确定删除该计划吗？" @confirm="handleDelete(scope.row)">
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
  </div>
</template>

<script setup lang="ts">
import { ref, reactive, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import { getPurchasePlanPage, deletePurchasePlan } from '@/api/business/purchase-plan'
import { ElMessage } from 'element-plus'
import { formatQuantity, formatMoney } from '@/utils/format'

import DictSelect from '@/components/DictSelect/index.vue'

import { getDeptList } from '@/api/system/dept'
import { handleTree } from '@/utils/tree'

const router = useRouter()
const loading = ref(false)
const total = ref(0)
const planList = ref([])
const deptOptions = ref([])

const queryParams = reactive({
  pageNum: 1,
  pageSize: 10,
  taskName: '',
  planMonth: '',
  deptId: undefined
})

const statusMap: Record<string, { label: string, type: string }> = {
  '0': { label: '草稿', type: 'info' },
  '1': { label: '已提交', type: 'primary' },
  '2': { label: '已审批', type: 'success' }
}

onMounted(async () => {
  const res = await getDeptList()
  deptOptions.value = handleTree(res.data)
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
    ElMessage.success('删除成功')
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
