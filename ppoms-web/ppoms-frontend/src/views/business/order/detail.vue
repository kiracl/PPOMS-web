<template>
  <div class="app-container">
    <el-card>
      <template #header>
        <div class="card-header">
          <span>订单详情: {{ order.number }}</span>
          <div>
            <el-button type="primary" @click="handlePrint">打印</el-button>
            <el-button @click="handleBack">返回</el-button>
          </div>
        </div>
      </template>
      
      <el-descriptions border :column="3">
        <el-descriptions-item label="订单编号">{{ order.number }}</el-descriptions-item>
        <el-descriptions-item label="年月">{{ order.yymm }}</el-descriptions-item>
        <el-descriptions-item label="类别">{{ order.category }}</el-descriptions-item>
        <el-descriptions-item label="任务名称">{{ order.taskName }}</el-descriptions-item>
        <el-descriptions-item label="单位">{{ order.unit }}</el-descriptions-item>
        <el-descriptions-item label="日期">{{ order.date }}</el-descriptions-item>
      </el-descriptions>

      <div class="table-container">
        <h3>订单明细</h3>
        <el-table :data="order.details" border style="width: 100%">
          <el-table-column label="明细编号" prop="detailNo" width="120" />
          <el-table-column label="物品名称" prop="itemName" />
          <el-table-column label="规格型号" prop="specModel" />
          <el-table-column label="单位" prop="unit" width="80" />
          <el-table-column label="数量" prop="purchaseQty" width="100">
            <template #default="scope">
              {{ formatQuantity(scope.row.purchaseQty) }}
            </template>
          </el-table-column>
          <el-table-column label="预算(万)" prop="budgetWan" width="100">
            <template #default="scope">
              {{ formatMoney(scope.row.budgetWan) }}
            </template>
          </el-table-column>
          <el-table-column label="备注" prop="remark" />
        </el-table>
      </div>
    </el-card>
  </div>
</template>

<script setup lang="ts">
import { ref, onMounted } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { getOrder } from '@/api/business/order'
import { formatQuantity, formatMoney } from '@/utils/format'

const route = useRoute()
const router = useRouter()
const order = ref<any>({
  details: []
})

onMounted(async () => {
  const number = route.params.number as string
  if (number) {
    const res = await getOrder(number)
    order.value = res.data
  }
})

const handleBack = () => {
  router.push('/business/order')
}

const handlePrint = () => {
  router.push(`/business/order/print/${order.value.number}`)
}
</script>

<style scoped lang="scss">
.app-container {
  padding: 20px;
}
.card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
}
.table-container {
  margin-top: 20px;
}
</style>
