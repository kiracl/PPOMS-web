<template>
  <div class="print-container">
    <div class="print-actions">
      <el-button type="primary" @click="handlePrint">Print</el-button>
      <el-button @click="handleBack">Back</el-button>
    </div>

    <div class="print-content" id="print-section">
      <h1 class="title">Purchase Order</h1>
      <div class="header-info">
        <div class="info-row">
          <span>Order Number: {{ order.number }}</span>
          <span>Date: {{ order.date }}</span>
        </div>
        <div class="info-row">
          <span>Unit: {{ order.unit }}</span>
          <span>Task: {{ order.taskName }}</span>
        </div>
      </div>

      <table class="order-table">
        <thead>
          <tr>
            <th>No.</th>
            <th>Item Name</th>
            <th>Spec Model</th>
            <th>Unit</th>
            <th>Qty</th>
            <th>Budget</th>
            <th>Remark</th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="(item, index) in order.details" :key="index">
            <td>{{ Number(index) + 1 }}</td>
            <td>{{ item.itemName }}</td>
            <td>{{ item.specModel }}</td>
            <td>{{ item.unit }}</td>
            <td>{{ item.purchaseQty }}</td>
            <td>{{ item.budgetWan }}</td>
            <td>{{ item.remark }}</td>
          </tr>
        </tbody>
      </table>

      <div class="footer-info">
        <div class="info-row">
          <span>Created By: Admin</span>
          <span>Approved By: ____________</span>
        </div>
      </div>
    </div>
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

const handlePrint = () => {
  window.print()
}

const handleBack = () => {
  router.back()
}
</script>

<style scoped lang="scss">
.print-container {
  padding: 20px;
  background: #fff;
}

.print-actions {
  margin-bottom: 20px;
  @media print {
    display: none;
  }
}

.print-content {
  width: 210mm; /* A4 width */
  margin: 0 auto;
  padding: 20px;
  border: 1px solid #eee;
  
  @media print {
    border: none;
    padding: 0;
    width: 100%;
  }

  .title {
    text-align: center;
    margin-bottom: 30px;
  }

  .header-info, .footer-info {
    margin-bottom: 20px;
    .info-row {
      display: flex;
      justify-content: space-between;
      margin-bottom: 10px;
    }
  }

  .footer-info {
    margin-top: 50px;
  }

  .order-table {
    width: 100%;
    border-collapse: collapse;
    
    th, td {
      border: 1px solid #000;
      padding: 8px;
      text-align: center;
    }
  }
}
</style>
