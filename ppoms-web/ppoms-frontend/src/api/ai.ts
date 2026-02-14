import request from '@/utils/request'

export function getAiConfigList() {
  return request({
    url: '/ai/config/list',
    method: 'get'
  })
}

export function saveAiConfig(data: any) {
  return request({
    url: '/ai/config',
    method: 'post',
    data
  })
}

export function chatWithAi(message: string) {
  return request({
    url: '/ai/chat',
    method: 'post',
    data: { message }
  })
}
