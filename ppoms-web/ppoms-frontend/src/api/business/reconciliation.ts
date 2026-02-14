import request from '@/utils/request'

export function getReconciliationPage(params: any) {
  return request({
    url: '/business/reconciliations/page',
    method: 'get',
    params
  })
}

export function addReconciliation(data: any) {
  return request({
    url: '/business/reconciliations',
    method: 'post',
    data
  })
}

export function deleteReconciliation(id: number) {
  return request({
    url: `/business/reconciliations/${id}`,
    method: 'delete'
  })
}
