import request from '@/utils/request'

export function getInboundOrderPage(params: any) {
  return request({
    url: '/business/inbound-orders/page',
    method: 'get',
    params
  })
}

export function getInboundOrder(id: number) {
  return request({
    url: `/business/inbound-orders/${id}`,
    method: 'get'
  })
}

export function addInboundOrder(data: any) {
  return request({
    url: '/business/inbound-orders',
    method: 'post',
    data
  })
}

export function updateInboundOrder(data: any) {
  return request({
    url: '/business/inbound-orders',
    method: 'put',
    data
  })
}

export function deleteInboundOrder(id: number) {
  return request({
    url: `/business/inbound-orders/${id}`,
    method: 'delete'
  })
}
