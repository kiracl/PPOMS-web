import request from '@/utils/request'

// Dict Type
export function getDictTypePage(params: any) {
  return request({
    url: '/system/dict/type/page',
    method: 'get',
    params
  })
}

export function getDictTypeList() {
  return request({
    url: '/system/dict/type/list',
    method: 'get'
  })
}

export function addDictType(data: any) {
  return request({
    url: '/system/dict/type',
    method: 'post',
    data
  })
}

export function updateDictType(data: any) {
  return request({
    url: '/system/dict/type',
    method: 'put',
    data
  })
}

export function deleteDictType(id: number) {
  return request({
    url: `/system/dict/type/${id}`,
    method: 'delete'
  })
}

// Dict Data
export function getDictDataPage(params: any) {
  return request({
    url: '/system/dict/data/page',
    method: 'get',
    params
  })
}

export function getDictDataByType(dictType: string) {
  return request({
    url: `/system/dict/data/type/${dictType}`,
    method: 'get'
  })
}

export function addDictData(data: any) {
  return request({
    url: '/system/dict/data',
    method: 'post',
    data
  })
}

export function updateDictData(data: any) {
  return request({
    url: '/system/dict/data',
    method: 'put',
    data
  })
}

export function deleteDictData(id: number) {
  return request({
    url: `/system/dict/data/${id}`,
    method: 'delete'
  })
}
