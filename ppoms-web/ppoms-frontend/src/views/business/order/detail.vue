<template>
  <div class="app-container">
    <el-card>
      <template #header>
        <div class="card-header">
          <span>Order Detail: {{ order.number }}</span>
          <div>
            <el-button type="primary" @click="handlePrint">Print</el-button>
            <el-button @click="handleBack">Back</el-button>
          </div>
        </div>
      </template>
      
      <el-descriptions border :column="3">
        <el-descriptions-item label="Order Number">{{ order.number }}</el-descriptions-item>
        <el-descriptions-item label="YYMM">{{ order.yymm }}</el-descriptions-item>
        <el-descriptions-item label="Category">{{ order.category }}</el-descriptions-item>
        <el-descriptions-item label="Task Name">{{ order.taskName }}</el-descriptions-item>
        <el-descriptions-item label="Unit">{{ order.unit }}</el-descriptions-item>
        <el-descriptions-item label="Date">{{ order.date }}</el-descriptions-item>
      </el-descriptions>

      <div class="table-container">
        <h3>Order Items</h3>
        <el-table :data="order.details" border style="width: 100%">
          <el-table-column label="Detail No" prop="detailNo" width="120" />
          <el-table-column label="Item Name" prop="itemName" />
          <el-table-column label="Spec Model" prop="specModel" />
          <el-table-column label="Unit" prop="unit" width="80" />
          <el-table-column label="Qty" prop="purchaseQty" width="100" />
          <el-table-column label="Budget" prop="budgetWan" width="100" />
          <el-table-column label="Remark" prop="remark" />
        </el-table>
      </div>
    </el-card>
  </div>
</template>

<script setup lang="ts">
import { ref, onMounted } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { getOrder } from '@/api/business/order'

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
