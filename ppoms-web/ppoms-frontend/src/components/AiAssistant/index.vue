<template>
  <div class="ai-assistant">
    <el-popover
      placement="top-start"
      :width="400"
      trigger="click"
      v-model:visible="visible"
    >
      <template #reference>
        <div class="ai-float-btn">
          <el-icon><ChatDotRound /></el-icon>
        </div>
      </template>
      
      <div class="chat-container">
        <div class="chat-header">
          <span>AI 助手</span>
          <el-button link @click="clearChat">清空</el-button>
        </div>
        <div class="chat-messages" ref="chatRef">
          <div v-for="(msg, index) in messages" :key="index" :class="['message', msg.role]">
            <div class="content">{{ msg.content }}</div>
          </div>
          <div v-if="loading" class="message assistant">
            <div class="content">思考中...</div>
          </div>
        </div>
        <div class="chat-input">
          <el-input
            v-model="input"
            placeholder="询问 AI..."
            @keyup.enter="handleSend"
          >
            <template #append>
              <el-button @click="handleSend">发送</el-button>
            </template>
          </el-input>
        </div>
      </div>
    </el-popover>
  </div>
</template>

<script setup lang="ts">
import { ref, reactive, nextTick } from 'vue'
import { chatWithAi } from '@/api/ai'

const visible = ref(false)
const input = ref('')
const loading = ref(false)
const messages = reactive<any[]>([
  { role: 'assistant', content: '你好！今天有什么可以帮你的吗？' }
])
const chatRef = ref<HTMLElement>()

const handleSend = async () => {
  if (!input.value.trim()) return
  
  const userMsg = input.value
  messages.push({ role: 'user', content: userMsg })
  input.value = ''
  scrollToBottom()
  
  loading.value = true
  try {
    const res = await chatWithAi(userMsg)
    messages.push({ role: 'assistant', content: res.data })
  } catch (error) {
    messages.push({ role: 'assistant', content: '错误：获取响应失败。' })
  } finally {
    loading.value = false
    scrollToBottom()
  }
}

const clearChat = () => {
  messages.length = 0
  messages.push({ role: 'assistant', content: '你好！今天有什么可以帮你的吗？' })
}

const scrollToBottom = () => {
  nextTick(() => {
    if (chatRef.value) {
      chatRef.value.scrollTop = chatRef.value.scrollHeight
    }
  })
}
</script>

<style scoped lang="scss">
.ai-assistant {
  position: fixed;
  bottom: 30px;
  right: 30px;
  z-index: 2000;
}

.ai-float-btn {
  width: 50px;
  height: 50px;
  background-color: #409eff;
  border-radius: 50%;
  display: flex;
  justify-content: center;
  align-items: center;
  cursor: pointer;
  color: #fff;
  font-size: 24px;
  box-shadow: 0 2px 12px 0 rgba(0, 0, 0, 0.1);
  transition: all 0.3s;
  
  &:hover {
    transform: scale(1.1);
  }
}

.chat-container {
  height: 500px;
  display: flex;
  flex-direction: column;
  
  .chat-header {
    padding-bottom: 10px;
    border-bottom: 1px solid #eee;
    display: flex;
    justify-content: space-between;
    align-items: center;
    font-weight: bold;
  }
  
  .chat-messages {
    flex: 1;
    overflow-y: auto;
    padding: 10px 0;
    
    .message {
      margin-bottom: 10px;
      display: flex;
      
      .content {
        padding: 8px 12px;
        border-radius: 8px;
        max-width: 80%;
        word-break: break-word;
      }
      
      &.user {
        justify-content: flex-end;
        .content {
          background-color: #95ec69;
          color: #000;
        }
      }
      
      &.assistant {
        justify-content: flex-start;
        .content {
          background-color: #f4f4f5;
          color: #333;
        }
      }
    }
  }
  
  .chat-input {
    padding-top: 10px;
    border-top: 1px solid #eee;
  }
}
</style>
