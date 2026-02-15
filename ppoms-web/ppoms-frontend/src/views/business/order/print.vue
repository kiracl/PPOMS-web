<template>
  <div class="print-container">
    <div class="print-actions">
      <el-button type="primary" @click="handlePrint">打印</el-button>
      <el-button @click="handleBack">返回</el-button>
    </div>

    <div class="print-content" id="print-section">
      <h1 class="title">采购订单</h1>
      <div class="header-info">
        <div class="info-row">
          <span>订单编号: {{ order.number }}</span>
          <span>日期: {{ order.date }}</span>
        </div>
        <div class="info-row">
          <span>单位: {{ order.unit }}</span>
          <span>任务: {{ order.taskName }}</span>
        </div>
      </div>

      <table class="order-table">
        <thead>
          <tr>
            <th>序号</th>
            <th>物品名称</th>
            <th>规格型号</th>
            <th>单位</th>
            <th>数量</th>
            <th>预算</th>
            <th>备注</th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="(item, index) in order.details" :key="index">
            <td>{{ Number(index) + 1 }}</td>
            <td>{{ item.itemName }}</td>
            <td>{{ item.specModel }}</td>
            <td>{{ item.unit }}</td>
            <td>{{ formatQuantity(item.purchaseQty) }}</td>
            <td>{{ formatMoney(item.budgetWan) }}</td>
            <td>{{ item.remark }}</td>
          </tr>
        </tbody>
      </table>

      <div class="footer-info">
        <div class="info-row">
          <span>制单人: Admin</span>
          <span>审批人: ____________</span>
        </div>
      </div>
    </div>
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
