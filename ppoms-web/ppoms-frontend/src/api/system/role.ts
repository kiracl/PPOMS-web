import request from '@/utils/request'

export function getRolePage(params: any) {
  return request({
    url: '/system/roles/page',
    method: 'get',
    params
  })
}

export function getAllRoles() {
  return request({
    url: '/system/roles/list',
    method: 'get'
  })
}

export function addRole(data: any) {
  return request({
    url: '/system/roles',
    method: 'post',
    data
  })
}

export function updateRole(data: any) {
  return request({
    url: '/system/roles',
    method: 'put',
    data
  })
}

export function deleteRole(id: number) {
  return request({
    url: `/system/roles/${id}`,
    method: 'delete'
  })
}

export function getRoleMenuIds(roleId: number) {
  return request({
    url: `/system/roles/${roleId}/menus`,
    method: 'get'
  })
}

export function saveRoleMenus(roleId: number, menuIds: number[]) {
  return request({
    url: `/system/roles/${roleId}/menus`,
    method: 'post',
    data: menuIds
  })
}
