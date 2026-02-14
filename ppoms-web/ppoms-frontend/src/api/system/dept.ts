import request from '@/utils/request'

export function getDeptList() {
  return request({
    url: '/system/depts',
    method: 'get'
  })
}

export function addDept(data: any) {
  return request({
    url: '/system/depts',
    method: 'post',
    data
  })
}

export function updateDept(data: any) {
  return request({
    url: `/system/depts/${data.id}`,
    method: 'put',
    data
  })
}

export function deleteDept(id: number) {
  return request({
    url: `/system/depts/${id}`,
    method: 'delete'
  })
}
