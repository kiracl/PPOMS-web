<template>
  <div class="app-container">
    <div class="filter-container">
      <el-input
        v-model="queryParams.inboundNo"
        placeholder="入库单号"
        style="width: 200px;"
        class="filter-item"
        @keyup.enter="handleQuery"
      />
      <el-input
        v-model="queryParams.orderNo"
        placeholder="订单编号"
        style="width: 200px;"
        class="filter-item"
        @keyup.enter="handleQuery"
      />
      <el-button class="filter-item" type="primary" icon="Search" @click="handleQuery">
        搜索
      </el-button>
      <el-button class="filter-item" type="primary" icon="Plus" @click="handleAdd">
        新增入库单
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
      <el-table-column label="入库单号" prop="inboundNo" align="center" />
      <el-table-column label="订单编号" prop="orderNo" align="center" />
      <el-table-column label="规格型号" prop="specModel" align="center" />
      <el-table-column label="订单数量" prop="orderQty" align="center">
        <template #default="scope">
          {{ formatQuantity(scope.row.orderQty) }}
        </template>
      </el-table-column>
      <el-table-column label="入库数量" prop="inboundQty" align="center">
        <template #default="scope">
          {{ formatQuantity(scope.row.inboundQty) }}
        </template>
      </el-table-column>
      <el-table-column label="仓库" prop="warehouseNo" align="center" />
      <el-table-column label="入库日期" prop="inboundDate" align="center" />
      <el-table-column label="操作员" prop="operator" align="center" />
      <el-table-column label="操作" align="center" width="180" class-name="small-padding fixed-width">
        <template #default="scope">
          <el-button type="primary" link icon="Edit" @click="handleEdit(scope.row)">
            编辑
          </el-button>
          <el-popconfirm title="确定删除该入库单吗？" @confirm="handleDelete(scope.row)">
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

    <!-- Dialog -->
    <el-dialog :title="dialogTitle" v-model="dialogVisible" width="600px">
      <el-form ref="formRef" :model="form" :rules="rules" label-width="120px">
        <el-form-item label="入库单号" prop="inboundNo">
          <el-input v-model="form.inboundNo" />
        </el-form-item>
        <el-form-item label="订单编号" prop="orderNo">
          <el-input v-model="form.orderNo" />
        </el-form-item>
        <el-form-item label="规格型号" prop="specModel">
          <el-input v-model="form.specModel" />
        </el-form-item>
        <el-form-item label="订单数量" prop="orderQty">
          <el-input-number v-model="form.orderQty" :min="0" :precision="0" :controls="false" style="width: 100%" />
        </el-form-item>
        <el-form-item label="入库数量" prop="inboundQty">
          <el-input-number v-model="form.inboundQty" :min="0" :precision="0" :controls="false" style="width: 100%" />
        </el-form-item>
        <el-form-item label="仓库编号" prop="warehouseNo">
          <el-input v-model="form.warehouseNo" />
        </el-form-item>
        <el-form-item label="入库日期" prop="inboundDate">
          <el-date-picker v-model="form.inboundDate" type="date" value-format="YYYY-MM-DD" style="width: 100%" />
        </el-form-item>
        <el-form-item label="操作员" prop="operator">
          <el-input v-model="form.operator" />
        </el-form-item>
        <el-form-item label="备注" prop="remarks">
          <el-input type="textarea" v-model="form.remarks" />
        </el-form-item>
      </el-form>
      <template #footer>
        <div class="dialog-footer">
          <el-button @click="dialogVisible = false">取消</el-button>
          <el-button type="primary" @click="submitForm">确定</el-button>
        </div>
      </template>
    </el-dialog>
  </div>
</template>

<script setup lang="ts">
import { ref, reactive, onMounted } from 'vue'
import { getInboundOrderPage, addInboundOrder, updateInboundOrder, deleteInboundOrder } from '@/api/business/inbound'
import { ElMessage, type FormInstance } from 'element-plus'
import { formatQuantity } from '@/utils/format'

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
  inboundNo: [{ required: true, message: '必填项', trigger: 'blur' }],
  orderNo: [{ required: true, message: '必填项', trigger: 'blur' }]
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
  dialogTitle.value = '新增入库单'
  dialogVisible.value = true
}

const handleEdit = (row: any) => {
  resetForm()
  Object.assign(form, row)
  dialogTitle.value = '编辑入库单'
  dialogVisible.value = true
}

const handleDelete = async (row: any) => {
  try {
    await deleteInboundOrder(row.id)
    ElMessage.success('删除成功')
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
          ElMessage.success('更新成功')
        } else {
          await addInboundOrder(form)
          ElMessage.success('添加成功')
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
