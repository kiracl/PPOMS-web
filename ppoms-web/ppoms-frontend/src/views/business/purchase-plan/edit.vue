<template>
  <div class="app-container">
    <el-card>
      <template #header>
        <div class="card-header">
          <span>{{ isEdit ? 'Edit Plan' : 'Create Plan' }}</span>
          <div class="button-group">
            <el-button @click="handleCancel">Cancel</el-button>
            <el-button type="primary" @click="handleSubmit">Save</el-button>
          </div>
        </div>
      </template>
      
      <el-form ref="formRef" :model="form" :rules="rules" label-width="100px">
        <el-row>
          <el-col :span="8">
            <el-form-item label="Plan Month" prop="planMonth">
              <el-input v-model="form.planMonth" placeholder="e.g. 2601" />
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="Department" prop="department">
              <el-input v-model="form.department" />
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="Status" prop="status">
              <el-select v-model="form.status">
                <el-option label="Draft" value="0" />
                <el-option label="Submitted" value="1" />
                <el-option label="Approved" value="2" />
              </el-select>
            </el-form-item>
          </el-col>
        </el-row>
      </el-form>

      <div class="table-container">
        <div class="table-header">
          <h3>Plan Items</h3>
          <el-button type="primary" link icon="Plus" @click="handleAddItem">Add Item</el-button>
        </div>
        <el-table :data="form.items" border style="width: 100%">
          <el-table-column label="No." type="index" width="50" align="center" />
          <el-table-column label="Item Name" prop="itemName">
            <template #default="scope">
              <el-input v-model="scope.row.itemName" />
            </template>
          </el-table-column>
          <el-table-column label="Spec Model" prop="specModel">
            <template #default="scope">
              <el-input v-model="scope.row.specModel" />
            </template>
          </el-table-column>
          <el-table-column label="Unit" prop="unit" width="100">
            <template #default="scope">
              <el-input v-model="scope.row.unit" />
            </template>
          </el-table-column>
          <el-table-column label="Qty" prop="planQty" width="120">
            <template #default="scope">
              <el-input-number v-model="scope.row.planQty" :min="0" :precision="2" :controls="false" style="width: 100%" />
            </template>
          </el-table-column>
          <el-table-column label="Budget" prop="planBudget" width="150">
            <template #default="scope">
              <el-input-number v-model="scope.row.planBudget" :min="0" :precision="2" :controls="false" style="width: 100%" />
            </template>
          </el-table-column>
          <el-table-column label="Remarks" prop="remarks">
            <template #default="scope">
              <el-input v-model="scope.row.remarks" />
            </template>
          </el-table-column>
          <el-table-column label="Action" width="80" align="center">
            <template #default="scope">
              <el-button type="danger" link icon="Delete" @click="handleRemoveItem(scope.$index)" />
            </template>
          </el-table-column>
        </el-table>
      </div>
    </el-card>
  </div>
</template>

<script setup lang="ts">
import { ref, reactive, onMounted, computed } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { getPurchasePlan, addPurchasePlan, updatePurchasePlan } from '@/api/business/purchase-plan'
import { ElMessage, type FormInstance } from 'element-plus'

const route = useRoute()
const router = useRouter()
const formRef = ref<FormInstance>()

const form = reactive({
  id: undefined,
  planMonth: '',
  department: '',
  status: '0',
  items: [] as any[]
})

const rules = {
  planMonth: [{ required: true, message: 'Required', trigger: 'blur' }],
  department: [{ required: true, message: 'Required', trigger: 'blur' }]
}

const isEdit = computed(() => !!form.id)

onMounted(async () => {
  const id = route.params.id
  if (id) {
    const res = await getPurchasePlan(Number(id))
    Object.assign(form, res.data)
  }
})

const handleAddItem = () => {
  form.items.push({
    itemName: '',
    specModel: '',
    unit: '',
    planQty: 0,
    planBudget: 0,
    remarks: ''
  })
}

const handleRemoveItem = (index: number) => {
  form.items.splice(index, 1)
}

const handleSubmit = async () => {
  if (!formRef.value) return
  await formRef.value.validate(async (valid) => {
    if (valid) {
      try {
        if (isEdit.value) {
          await updatePurchasePlan(form)
          ElMessage.success('Updated successfully')
        } else {
          await addPurchasePlan(form)
          ElMessage.success('Created successfully')
        }
        router.push('/business/purchase-plan')
      } catch (error) {
      }
    }
  })
}

const handleCancel = () => {
  router.push('/business/purchase-plan')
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
  .table-header {
    display: flex;
    justify-content: space-between;
    align-items: center;
    margin-bottom: 10px;
    h3 {
      margin: 0;
    }
  }
}
</style>
