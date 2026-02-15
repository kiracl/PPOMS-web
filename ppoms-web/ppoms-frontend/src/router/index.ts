import { createRouter, createWebHistory, RouteRecordRaw } from 'vue-router'

const routes: Array<RouteRecordRaw> = [
  {
    path: '/login',
    name: 'Login',
    component: () => import('@/views/login/index.vue'),
    meta: { hidden: true }
  },
  {
    path: '/',
    component: () => import('@/layout/index.vue'),
    redirect: '/dashboard',
    children: [
      {
        path: 'dashboard',
        name: 'Dashboard',
        component: () => import('@/views/dashboard/index.vue'),
        meta: { title: 'Dashboard', icon: 'dashboard' }
      }
    ]
  },
  {
    path: '/system',
    component: () => import('@/layout/index.vue'),
    redirect: '/system/user',
    meta: { title: 'System', icon: 'setting' },
    children: [
      {
        path: 'user',
        name: 'User',
        component: () => import('@/views/system/user/index.vue'),
        meta: { title: 'User Management', icon: 'user' }
      },
      {
        path: 'role',
        name: 'Role',
        component: () => import('@/views/system/role/index.vue'),
        meta: { title: 'Role Management', icon: 'lock' }
      },
      {
        path: 'menu',
        name: 'Menu',
        component: () => import('@/views/system/menu/index.vue'),
        meta: { title: 'Menu Management', icon: 'menu' }
      },
      {
        path: 'dept',
        name: 'Dept',
        component: () => import('@/views/system/dept/index.vue'),
        meta: { title: 'Department Management', icon: 'share' }
      },
      {
        path: 'dict',
        name: 'Dict',
        component: () => import('@/views/system/dict/index.vue'),
        meta: { title: 'Dict Management', icon: 'list' }
      },
      {
        path: 'ai-config',
        name: 'AiConfig',
        component: () => import('@/views/system/ai-config/index.vue'),
        meta: { title: 'AI Config', icon: 'cpu' }
      },
      {
        path: 'knowledge',
        name: 'Knowledge',
        component: () => import('@/layout/ParentView.vue'),
        meta: { title: 'Knowledge Base', icon: 'folder' },
        children: [
          {
            path: 'index',
            name: 'KnowledgeList',
            component: () => import('@/views/system/knowledge/index.vue'),
            meta: { title: 'Knowledge Base', icon: 'folder' }
          }
        ]
      },
      {
        path: 'dict-data/index/:dictType',
        name: 'DictData',
        component: () => import('@/views/system/dict/data.vue'),
        meta: { title: 'Dict Data', activeMenu: '/system/dict', hidden: true }
      }
    ]
  },
  {
    path: '/business',
    component: () => import('@/layout/index.vue'),
    redirect: '/business/supplier',
    meta: { title: 'Business', icon: 'money' },
    children: [
      {
        path: 'supplier',
        name: 'Supplier',
        component: () => import('@/views/business/supplier/index.vue'),
        meta: { title: 'Supplier Management', icon: 'user' }
      },
      {
        path: 'purchase-plan',
        name: 'PurchasePlan',
        component: () => import('@/views/business/purchase-plan/index.vue'),
        meta: { title: 'Monthly Plan', icon: 'calendar' }
      },
      {
        path: 'purchase-plan/edit/:id?',
        name: 'PurchasePlanEdit',
        component: () => import('@/views/business/purchase-plan/edit.vue'),
        meta: { title: 'Edit Plan', activeMenu: '/business/purchase-plan', hidden: true }
      },
      {
        path: 'order',
        name: 'Order',
        component: () => import('@/views/business/order/index.vue'),
        meta: { title: 'Purchase Order', icon: 'shopping-cart' }
      },
      {
        path: 'order/detail/:number',
        name: 'OrderDetail',
        component: () => import('@/views/business/order/detail.vue'),
        meta: { title: 'Order Detail', activeMenu: '/business/order', hidden: true }
      },
      {
        path: 'order/print/:number',
        name: 'OrderPrint',
        component: () => import('@/views/business/order/print.vue'),
        meta: { title: 'Order Print', activeMenu: '/business/order', hidden: true }
      },
      {
        path: 'inbound',
        name: 'Inbound',
        component: () => import('@/views/business/inbound/index.vue'),
        meta: { title: 'Inbound', icon: 'box' }
      },
      {
        path: 'invoice',
        name: 'Invoice',
        component: () => import('@/views/business/invoice/index.vue'),
        meta: { title: 'Invoice', icon: 'tickets' }
      },
      {
        path: 'reconciliation',
        name: 'Reconciliation',
        component: () => import('@/views/business/reconciliation/index.vue'),
        meta: { title: 'Reconciliation', icon: 'money' }
      }
    ]
  }
]

const router = createRouter({
  history: createWebHistory(),
  routes
})

export default router
