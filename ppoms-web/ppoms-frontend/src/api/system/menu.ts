import request from '@/utils/request'

export function getMenuTree() {
  return request({
    url: '/system/menus/tree',
    method: 'get'
  })
}

export function addMenu(data: any) {
  return request({
    url: '/system/menus',
    method: 'post',
    data
  })
}

export function updateMenu(data: any) {
  return request({
    url: '/system/menus',
    method: 'put',
    data
  })
}

export function deleteMenu(id: number) {
  return request({
    url: `/system/menus/${id}`,
    method: 'delete'
  })
}
