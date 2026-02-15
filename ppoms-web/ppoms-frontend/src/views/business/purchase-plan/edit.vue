<template>
  <div class="app-container">
    <el-card>
      <template #header>
        <div class="card-header">
          <span>{{ isEdit ? '编辑计划' : '创建计划' }}</span>
          <div class="button-group">
            <el-button @click="handleCancel">取消</el-button>
            <el-button type="success" @click="handleSubmit('1')" v-if="form.status === '0'">提交</el-button>
            <el-button type="primary" @click="handleSubmit('0')">保存</el-button>
          </div>
        </div>
      </template>
      
      <el-form ref="formRef" :model="form" :rules="rules" label-width="100px">
        <el-row>
          <el-col :span="12">
            <el-form-item label="任务名称" prop="taskName">
              <el-input v-model="form.taskName" placeholder="请输入任务名称" />
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="部门" prop="department">
              <el-tree-select
                v-if="isAdmin"
                v-model="form.deptId"
                :data="deptOptions"
                :props="{ value: 'id', label: 'deptName', children: 'children' }"
                value-key="id"
                placeholder="请选择部门"
                check-strictly
                style="width: 100%"
                @change="handleDeptChange"
              />
              <el-input v-else v-model="form.department" disabled />
            </el-form-item>
          </el-col>
          <el-col :span="4">
            <el-form-item label="计划月份" prop="planMonth">
              <DictSelect v-model="form.planMonth" dict-type="business_plan_month" placeholder="请选择计划月份" />
            </el-form-item>
          </el-col>
        </el-row>
      </el-form>

      <div class="table-container">
        <div class="table-header">
          <h3>计划明细</h3>
          <el-button type="primary" link icon="Plus" @click="handleAddItem">添加明细</el-button>
        </div>
        <el-table :data="form.items" border style="width: 100%">
          <el-table-column label="序号" type="index" width="50" align="center" />
          <el-table-column label="物品名称" prop="itemName">
            <template #default="scope">
              <el-input v-model="scope.row.itemName" />
            </template>
          </el-table-column>
          <el-table-column label="规格型号" prop="specModel">
            <template #default="scope">
              <el-input v-model="scope.row.specModel" />
            </template>
          </el-table-column>
          <el-table-column label="单位" prop="unit" width="100">
            <template #default="scope">
              <el-input v-model="scope.row.unit" />
            </template>
          </el-table-column>
          <el-table-column label="数量" prop="planQty" width="120">
            <template #default="scope">
              <el-input-number 
                v-model="scope.row.planQty" 
                :min="0" 
                :precision="0" 
                :controls="false" 
                style="width: 100%" 
              />
            </template>
          </el-table-column>
          <el-table-column label="预算" prop="planBudget" width="180">
            <template #default="scope">
              <el-input-number 
                v-model="scope.row.planBudget" 
                :min="0" 
                :precision="2" 
                :controls="false" 
                style="width: 100%" 
              />
            </template>
          </el-table-column>
          <el-table-column label="备注" prop="remarks">
            <template #default="scope">
              <el-input v-model="scope.row.remarks" />
            </template>
          </el-table-column>
          <el-table-column label="操作" width="80" align="center">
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
import { ref, reactive, onMounted, computed, watch } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { getPurchasePlan, addPurchasePlan, updatePurchasePlan } from '@/api/business/purchase-plan'
import { getDeptList } from '@/api/system/dept'
import { ElMessage, type FormInstance } from 'element-plus'
import { useUserStore } from '@/store/user'
import { handleTree } from '@/utils/tree'
import DictSelect from '@/components/DictSelect/index.vue'
import { getCurrentPlanMonth } from '@/utils/date'

const route = useRoute()
const router = useRouter()
const userStore = useUserStore()
const formRef = ref<FormInstance>()
const deptOptions = ref([])

// Check if user is admin (role_code='admin' or id=1)
const isAdmin = computed(() => {
  return userStore.userInfo.id === 1 || userStore.roles.some((role: any) => role.roleCode === 'admin')
})

const form = reactive({
  id: undefined,
  planMonth: getCurrentPlanMonth(),
  department: '',
  deptId: undefined,
  taskName: '',
  status: '0',
  items: [] as any[]
})

const rules = {
  planMonth: [{ required: true, message: '必填项', trigger: 'blur' }],
  department: [{ required: true, message: '必填项', trigger: 'blur' }],
  taskName: [{ required: true, message: '必填项', trigger: 'blur' }]
}

const isEdit = computed(() => !!form.id)

const handleDeptChange = (val: any) => {
  if (!val) {
    form.department = ''
    return
  }
  // Find dept name recursive
  const findDeptName = (nodes: any[], id: number | string): string | null => {
    for (const node of nodes) {
      if (node.id == id) return node.deptName
      if (node.children) {
        const name = findDeptName(node.children, id)
        if (name) return name
      }
    }
    return null
  }
  const name = findDeptName(deptOptions.value, val)
  form.department = name || ''
}

onMounted(async () => {
  // Get dept list for admin
  if (isAdmin.value) {
    const res = await getDeptList()
    deptOptions.value = handleTree(res.data)
  }

  const id = route.params.id
  if (id) {
    const res = await getPurchasePlan(Number(id))
    Object.assign(form, res.data)
  } else {
    // New plan: set default dept for non-admin
    if (!isAdmin.value) {
      const setDept = (info: any) => {
        if (info) {
          form.department = info.deptName || ''
          form.deptId = info.deptId
        }
      }
      
      // Watch userInfo changes
      watch(() => userStore.userInfo, (newVal) => {
         setDept(newVal)
      }, { immediate: true, deep: true })
      
    } else {
      // For admin, default to self dept if not editing
      if (userStore.userInfo && userStore.userInfo.deptName) {
        form.deptId = userStore.userInfo.deptId
        form.department = userStore.userInfo.deptName
      } else {
        watch(() => userStore.userInfo, (newVal) => {
          if (newVal && newVal.deptName) {
            form.deptId = newVal.deptId
            form.department = newVal.deptName
          }
        }, { immediate: true, deep: true })
      }
    }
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

const handleSubmit = async (status: string) => {
  if (!formRef.value) return
  await formRef.value.validate(async (valid) => {
    if (valid) {
      try {
        form.status = status
        if (isEdit.value) {
          await updatePurchasePlan(form)
          ElMessage.success('更新成功')
        } else {
          await addPurchasePlan(form)
          ElMessage.success('创建成功')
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
