import request from '@/utils/request'

export function getSupplierPage(params: any) {
  return request({
    url: '/business/suppliers/page',
    method: 'get',
    params
  })
}

export function getSupplierList() {
  return request({
    url: '/business/suppliers/list',
    method: 'get'
  })
}

export function addSupplier(data: any) {
  return request({
    url: '/business/suppliers',
    method: 'post',
    data
  })
}

export function updateSupplier(data: any) {
  return request({
    url: '/business/suppliers',
    method: 'put',
    data
  })
}

export function deleteSupplier(id: number) {
  return request({
    url: `/business/suppliers/${id}`,
    method: 'delete'
  })
}
