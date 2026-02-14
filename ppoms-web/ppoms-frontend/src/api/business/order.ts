import request from '@/utils/request'

export function getOrderPage(params: any) {
  return request({
    url: '/business/orders/page',
    method: 'get',
    params
  })
}

export function getOrder(number: string) {
  return request({
    url: `/business/orders/${number}`,
    method: 'get'
  })
}

export function deleteOrder(number: string) {
  return request({
    url: `/business/orders/${number}`,
    method: 'delete'
  })
}

export function generateOrder(planId: number) {
  return request({
    url: `/business/orders/generate/${planId}`,
    method: 'post'
  })
}

export function exportOrder() {
  return request({
    url: '/business/orders/export',
    method: 'get',
    responseType: 'blob'
  })
}
