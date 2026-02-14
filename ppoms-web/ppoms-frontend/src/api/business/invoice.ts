import request from '@/utils/request'

export function getInvoicePage(params: any) {
  return request({
    url: '/business/invoices/page',
    method: 'get',
    params
  })
}

export function getInvoice(id: number) {
  return request({
    url: `/business/invoices/${id}`,
    method: 'get'
  })
}

export function addInvoice(data: any) {
  return request({
    url: '/business/invoices',
    method: 'post',
    data
  })
}

export function deleteInvoice(id: number) {
  return request({
    url: `/business/invoices/${id}`,
    method: 'delete'
  })
}
