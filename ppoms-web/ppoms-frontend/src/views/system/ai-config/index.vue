<template>
  <div class="app-container">
    <el-card>
      <template #header>
        <div class="card-header">
          <span>AI 配置</span>
          <el-button type="primary" @click="handleSave">保存</el-button>
        </div>
      </template>
      <el-form :model="form" label-width="120px">
        <el-form-item label="配置键">
          <el-input v-model="form.configKey" placeholder="例如: default" />
        </el-form-item>
        <el-form-item label="提供商">
          <el-select v-model="form.provider">
            <el-option label="OpenAI" value="openai" />
            <el-option label="DeepSeek" value="deepseek" />
            <el-option label="Local" value="local" />
          </el-select>
        </el-form-item>
        <el-form-item label="接口地址">
          <el-input v-model="form.baseUrl" placeholder="https://api.openai.com/v1" />
        </el-form-item>
        <el-form-item label="API 密钥">
          <el-input v-model="form.apiKey" type="password" show-password />
        </el-form-item>
        <el-form-item label="模型名称">
          <el-input v-model="form.modelName" placeholder="gpt-3.5-turbo" />
        </el-form-item>
        <el-form-item label="系统提示词">
          <el-input v-model="form.systemPrompt" type="textarea" :rows="4" />
        </el-form-item>
      </el-form>
    </el-card>
  </div>
</template>

<script setup lang="ts">
import { reactive, onMounted } from 'vue'
import { getAiConfigList, saveAiConfig } from '@/api/ai'
import { ElMessage } from 'element-plus'

const form = reactive({
  configKey: 'default',
  provider: 'openai',
  baseUrl: '',
  apiKey: '',
  modelName: '',
  systemPrompt: ''
})

onMounted(async () => {
  const res = await getAiConfigList()
  if (res.data && res.data.length > 0) {
    Object.assign(form, res.data[0])
  }
})

const handleSave = async () => {
  try {
    await saveAiConfig(form)
    ElMessage.success('保存成功')
  } catch (error) {
  }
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
</style>
