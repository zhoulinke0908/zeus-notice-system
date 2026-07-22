import { createRouter, createWebHistory } from 'vue-router'

const routes = [
  {
    path: '/my',
    name: 'My',
    component: () => import('../views/My.vue'),
    meta: { showTabBar: true }
  },
  {
    path: '/notice/list',
    name: 'NoticeList',
    component: () => import('../views/NoticeList.vue'),
    meta: { showTabBar: false }
  },
  {
    path: '/notice/:id',
    name: 'NoticeDetail',
    component: () => import('../views/NoticeDetail.vue'),
    meta: { showTabBar: false }
  }
]

const router = createRouter({
  history: createWebHistory(),
  routes
})

export default router
