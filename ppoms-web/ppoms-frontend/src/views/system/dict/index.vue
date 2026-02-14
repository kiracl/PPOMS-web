<template>
  <div class="app-container">
    <div class="filter-container">
      <el-input
        v-model="queryParams.dictName"
        placeholder="Dict Name"
        style="width: 200px;"
        class="filter-item"
        @keyup.enter="handleQuery"
      />
      <el-input
        v-model="queryParams.dictType"
        placeholder="Dict Type"
        style="width: 200px;"
        class="filter-item"
        @keyup.enter="handleQuery"
      />
      <el-button class="filter-item" type="primary" icon="Search" @click="handleQuery">
        Search
      </el-button>
      <el-button class="filter-item" type="primary" icon="Plus" @click="handleAdd">
        Add Dict Type
      </el-button>
    </div>

    <el-table
      v-loading="loading"
      :data="typeList"
      border
      fit
      highlight-current-row
      style="width: 100%;"
    >
      <el-table-column label="ID" prop="id" align="center" width="80" />
      <el-table-column label="Dict Name" prop="dictName" align="center" />
      <el-table-column label="Dict Type" align="center">
        <template #default="scope">
          <router-link :to="'/system/dict-data/index/' + scope.row.dictType" class="link-type">
            <span>{{ scope.row.dictType }}</span>
          </router-link>
        </template>
      </el-table-column>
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
          <el-button type="primary" link icon="List" @click="handleData(scope.row)">
            Data
          </el-button>
          <el-popconfirm title="Are you sure to delete this dict type?" @confirm="handleDelete(scope.row)">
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
        <el-form-item label="Dict Name" prop="dictName">
          <el-input v-model="form.dictName" />
        </el-form-item>
        <el-form-item label="Dict Type" prop="dictType">
          <el-input v-model="form.dictType" />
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
import { useRouter } from 'vue-router'
import { getDictTypePage, addDictType, updateDictType, deleteDictType } from '@/api/system/dict'
import { ElMessage, type FormInstance } from 'element-plus'

const router = useRouter()
const loading = ref(false)
const total = ref(0)
const typeList = ref([])
const dialogVisible = ref(false)
const dialogTitle = ref('')
const formRef = ref<FormInstance>()

const queryParams = reactive({
  pageNum: 1,
  pageSize: 10,
  dictName: '',
  dictType: ''
})

const form = reactive({
  id: undefined,
  dictName: '',
  dictType: '',
  status: '0',
  remark: ''
})

const rules = {
  dictName: [{ required: true, message: 'Please input dict name', trigger: 'blur' }],
  dictType: [{ required: true, message: 'Please input dict type', trigger: 'blur' }]
}

onMounted(() => {
  handleQuery()
})

const handleQuery = async () => {
  loading.value = true
  try {
    const res = await getDictTypePage(queryParams)
    typeList.value = res.data.records
    total.value = res.data.total
  } finally {
    loading.value = false
  }
}

const handleAdd = () => {
  resetForm()
  dialogTitle.value = 'Add Dict Type'
  dialogVisible.value = true
}

const handleEdit = (row: any) => {
  resetForm()
  Object.assign(form, row)
  dialogTitle.value = 'Edit Dict Type'
  dialogVisible.value = true
}

const handleData = (row: any) => {
    router.push(`/system/dict-data/index/${row.dictType}`)
}

const handleDelete = async (row: any) => {
  try {
    await deleteDictType(row.id)
    ElMessage.success('Deleted successfully')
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
          await updateDictType(form)
          ElMessage.success('Updated successfully')
        } else {
          await addDictType(form)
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
  form.dictName = ''
  form.dictType = ''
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
.link-type {
    color: #409eff;
    cursor: pointer;
    text-decoration: none;
}
</style>
