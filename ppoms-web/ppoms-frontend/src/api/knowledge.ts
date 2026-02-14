import request from '@/utils/request'

export function getKnowledgePage(params: any) {
  return request({
    url: '/knowledge/page',
    method: 'get',
    params
  })
}

export function deleteKnowledge(id: number) {
  return request({
    url: `/knowledge/${id}`,
    method: 'delete'
  })
}
