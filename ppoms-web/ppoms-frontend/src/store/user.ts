import { defineStore } from 'pinia'
import { getMenuTree } from '@/api/system/menu'
import { getInfo } from '@/api/auth'

export const useUserStore = defineStore('user', {
  state: () => ({
    token: localStorage.getItem('token') || '',
    name: '',
    avatar: '',
    roles: [],
    userInfo: {} as any,
    menus: [] as any[]
  }),
  actions: {
    setToken(token: string) {
      this.token = token
      localStorage.setItem('token', token)
    },
    async getInfo() {
      const res = await getInfo()
      // Backend returns { user: {...}, roles: [...], permissions: [...] }
      const data = res.data
      this.name = data.user.username
      this.avatar = data.user.avatar
      this.roles = data.roles
      this.userInfo = data.user
      return data
    },
    async getMenus() {
      const res = await getMenuTree()
      this.menus = res.data
      return res.data
    },
    logout() {
      this.token = ''
      this.roles = []
      this.menus = []
      localStorage.removeItem('token')
    }
  }
})
