<template>
  <div class="app-container">
    <div class="filter-container">
      <el-upload
        class="upload-demo"
        action="/api/knowledge/upload"
        :headers="headers"
        :on-success="handleSuccess"
        :show-file-list="false"
      >
        <el-button type="primary" icon="Upload">Upload Document</el-button>
      </el-upload>
    </div>

    <el-table
      v-loading="loading"
      :data="docList"
      border
      fit
      highlight-current-row
      style="width: 100%; margin-top: 20px;"
    >
      <el-table-column label="ID" prop="id" align="center" width="80" />
      <el-table-column label="Filename" prop="filename" align="center" />
      <el-table-column label="Type" prop="docType" align="center" width="100" />
      <el-table-column label="Upload Time" prop="uploadTime" align="center" width="180" />
      <el-table-column label="Chunk Count" prop="chunkCount" align="center" width="120" />
      <el-table-column label="Actions" align="center" width="180" class-name="small-padding fixed-width">
        <template #default="scope">
          <el-popconfirm title="Are you sure to delete this document?" @confirm="handleDelete(scope.row)">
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
  </div>
</template>

<script setup lang="ts">
import { ref, reactive, onMounted, computed } from 'vue'
import { getKnowledgePage, deleteKnowledge } from '@/api/knowledge'
import { useUserStore } from '@/store/user'
import { ElMessage } from 'element-plus'

const userStore = useUserStore()
const loading = ref(false)
const total = ref(0)
const docList = ref([])

const queryParams = reactive({
  pageNum: 1,
  pageSize: 10
})

const headers = computed(() => {
  return {
    Authorization: `Bearer ${userStore.token}`
  }
})

onMounted(() => {
  handleQuery()
})

const handleQuery = async () => {
  loading.value = true
  try {
    const res = await getKnowledgePage(queryParams)
    docList.value = res.data.records
    total.value = res.data.total
  } finally {
    loading.value = false
  }
}

const handleSuccess = () => {
  ElMessage.success('Upload successfully')
  handleQuery()
}

const handleDelete = async (row: any) => {
  try {
    await deleteKnowledge(row.id)
    ElMessage.success('Deleted successfully')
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
}
.pagination-container {
  margin-top: 20px;
  display: flex;
  justify-content: flex-end;
}
</style>
