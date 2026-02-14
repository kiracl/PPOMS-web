<template>
  <div class="app-container">
    <div class="filter-container">
      <el-select v-model="queryParams.dictType" placeholder="Dict Type" class="filter-item">
        <el-option
          v-for="item in typeOptions"
          :key="item.dictType"
          :label="item.dictName"
          :value="item.dictType"
        />
      </el-select>
      <el-input
        v-model="queryParams.dictLabel"
        placeholder="Dict Label"
        style="width: 200px;"
        class="filter-item"
        @keyup.enter="handleQuery"
      />
      <el-button class="filter-item" type="primary" icon="Search" @click="handleQuery">
        Search
      </el-button>
      <el-button class="filter-item" type="primary" icon="Plus" @click="handleAdd">
        Add Data
      </el-button>
      <el-button class="filter-item" type="warning" icon="Close" @click="handleClose">
        Close
      </el-button>
    </div>

    <el-table
      v-loading="loading"
      :data="dataList"
      border
      fit
      highlight-current-row
      style="width: 100%;"
    >
      <el-table-column label="ID" prop="id" align="center" width="80" />
      <el-table-column label="Dict Label" prop="dictLabel" align="center" />
      <el-table-column label="Dict Value" prop="dictValue" align="center" />
      <el-table-column label="Dict Sort" prop="dictSort" align="center" />
      <el-table-column label="Status" prop="status" align="center">
        <template #default="scope">
          <el-tag :type="scope.row.status === '0' ? 'success' : 'danger'">
            {{ scope.row.status === '0' ? 'Normal' : 'Disabled' }}
          </el-tag>
        </template>
      </el-table-column>
      <el-table-column label="Remark" prop="remark" align="center" />
      <el-table-column label="Create Time" prop="createTime" align="center" width="180" />
      <el-table-column label="Actions" align="center" width="230" class-name="small-padding fixed-width">
        <template #default="scope">
          <el-button type="primary" link icon="Edit" @click="handleEdit(scope.row)">
            Edit
          </el-button>
          <el-popconfirm title="Are you sure to delete this data?" @confirm="handleDelete(scope.row)">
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

    <!-- Dialog -->
    <el-dialog :title="dialogTitle" v-model="dialogVisible" width="500px">
      <el-form ref="formRef" :model="form" :rules="rules" label-width="100px">
        <el-form-item label="Dict Type">
          <el-input v-model="form.dictType" disabled />
        </el-form-item>
        <el-form-item label="Data Label" prop="dictLabel">
          <el-input v-model="form.dictLabel" />
        </el-form-item>
        <el-form-item label="Data Value" prop="dictValue">
          <el-input v-model="form.dictValue" />
        </el-form-item>
        <el-form-item label="Sort" prop="dictSort">
          <el-input-number v-model="form.dictSort" :min="0" />
        </el-form-item>
        <el-form-item label="Status" prop="status">
          <el-radio-group v-model="form.status">
            <el-radio label="0">Normal</el-radio>
            <el-radio label="1">Disabled</el-radio>
          </el-radio-group>
        </el-form-item>
        <el-form-item label="Remark" prop="remark">
          <el-input type="textarea" v-model="form.remark" />
        </el-form-item>
      </el-form>
      <template #footer>
        <div class="dialog-footer">
          <el-button @click="dialogVisible = false">Cancel</el-button>
          <el-button type="primary" @click="submitForm">Confirm</el-button>
        </div>
      </template>
    </el-dialog>
  </div>
</template>

<script setup lang="ts">
import { ref, reactive, onMounted } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { getDictDataPage, addDictData, updateDictData, deleteDictData, getDictTypeList } from '@/api/system/dict'
import { ElMessage, type FormInstance } from 'element-plus'

const route = useRoute()
const router = useRouter()
const loading = ref(false)
const total = ref(0)
const dataList = ref([])
const typeOptions = ref<any[]>([])
const dialogVisible = ref(false)
const dialogTitle = ref('')
const formRef = ref<FormInstance>()

const queryParams = reactive({
  pageNum: 1,
  pageSize: 10,
  dictName: '',
  dictType: '',
  dictLabel: ''
})

const form = reactive({
  id: undefined,
  dictType: '',
  dictLabel: '',
  dictValue: '',
  dictSort: 0,
  status: '0',
  remark: ''
})

const rules = {
  dictLabel: [{ required: true, message: 'Please input dict label', trigger: 'blur' }],
  dictValue: [{ required: true, message: 'Please input dict value', trigger: 'blur' }],
  dictSort: [{ required: true, message: 'Please input dict sort', trigger: 'blur' }]
}

onMounted(async () => {
  const dictType = route.params.dictType as string
  queryParams.dictType = dictType
  await getTypeList()
  handleQuery()
})

const getTypeList = async () => {
    const res = await getDictTypeList()
    typeOptions.value = res.data
}

const handleQuery = async () => {
  loading.value = true
  try {
    const res = await getDictDataPage(queryParams)
    dataList.value = res.data.records
    total.value = res.data.total
  } finally {
    loading.value = false
  }
}

const handleAdd = () => {
  resetForm()
  form.dictType = queryParams.dictType
  dialogTitle.value = 'Add Dict Data'
  dialogVisible.value = true
}

const handleEdit = (row: any) => {
  resetForm()
  Object.assign(form, row)
  dialogTitle.value = 'Edit Dict Data'
  dialogVisible.value = true
}

const handleDelete = async (row: any) => {
  try {
    await deleteDictData(row.id)
    ElMessage.success('Deleted successfully')
    handleQuery()
  } catch (error) {
  }
}

const handleClose = () => {
    router.push('/system/dict')
}

const submitForm = async () => {
  if (!formRef.value) return
  await formRef.value.validate(async (valid) => {
    if (valid) {
      try {
        if (form.id) {
          await updateDictData(form)
          ElMessage.success('Updated successfully')
        } else {
          await addDictData(form)
          ElMessage.success('Added successfully')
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
  form.dictLabel = ''
  form.dictValue = ''
  form.dictSort = 0
  form.status = '0'
  form.remark = ''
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
