import { createRouter, createWebHistory } from 'vue-router'

const routes = [
  { path: '/login', component: () => import('../views/Login.vue') },
  {
    path: '/',
    component: () => import('../layout/Layout.vue'),
    redirect: '/dashboard',
    children: [
      { path: 'dashboard', component: () => import('../views/Dashboard.vue'), meta: { title: '概览' } },
      { path: 'apartment', component: () => import('../views/apartment/List.vue'), meta: { title: '公寓管理' } },
      { path: 'room', component: () => import('../views/room/List.vue'), meta: { title: '房间管理' } },
      { path: 'appointment', component: () => import('../views/Appointment.vue'), meta: { title: '看房预约' } },
      { path: 'agreement', component: () => import('../views/Agreement.vue'), meta: { title: '租约管理' } },
      { path: 'basic', component: () => import('../views/BasicData.vue'), meta: { title: '基础数据' } },
      { path: 'user', component: () => import('../views/User.vue'), meta: { title: '员工管理' } }
    ]
  }
]

const router = createRouter({ history: createWebHistory(), routes })

router.beforeEach((to) => {
  const token = localStorage.getItem('lease_token')
  if (!token && to.path !== '/login') return '/login'
  if (token && to.path === '/login') return '/dashboard'
  return true
})

export default router
