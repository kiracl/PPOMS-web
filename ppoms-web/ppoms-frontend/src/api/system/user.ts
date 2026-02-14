import request from '@/utils/request'

export function getUserPage(params: any) {
  return request({
    url: '/system/users/page',
    method: 'get',
    params
  })
}

export function getUser(id: number) {
  return request({
    url: `/system/users/${id}`,
    method: 'get'
  })
}

export function addUser(data: any) {
  return request({
    url: '/system/users',
    method: 'post',
    data
  })
}

export function updateUser(data: any) {
  return request({
    url: '/system/users',
    method: 'put',
    data
  })
}

export function deleteUser(id: number) {
  return request({
    url: `/system/users/${id}`,
    method: 'delete'
  })
}

export function resetUserPwd(data: any) {
  return request({
    url: '/system/users/reset-pwd',
    method: 'put',
    data
  })
}
