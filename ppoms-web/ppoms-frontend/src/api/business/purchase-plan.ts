import request from '@/utils/request'

export function getPurchasePlanPage(params: any) {
  return request({
    url: '/business/purchase-plans/page',
    method: 'get',
    params
  })
}

export function getPurchasePlan(id: number) {
  return request({
    url: `/business/purchase-plans/${id}`,
    method: 'get'
  })
}

export function addPurchasePlan(data: any) {
  return request({
    url: '/business/purchase-plans',
    method: 'post',
    data
  })
}

export function updatePurchasePlan(data: any) {
  return request({
    url: '/business/purchase-plans',
    method: 'put',
    data
  })
}

export function deletePurchasePlan(id: number) {
  return request({
    url: `/business/purchase-plans/${id}`,
    method: 'delete'
  })
}
