import { createRouter, createWebHistory } from 'vue-router'

import MainView from '../views/MainView.vue'
import PortfolioView from '../views/PortfolioView.vue'
import PositionsView from '../views/PositionsView.vue'
import SettingsView from '../views/SettingsView.vue'
import LoginView from '../views/LoginView.vue'
import RegisterView from '../views/RegisterView.vue'

const routes = [
  { path: '/', name: 'main', component: MainView, meta: { requiresAuth: true } },
  { path: '/portfolio', name: 'portfolio', component: PortfolioView, meta: { requiresAuth: true } },
  { path: '/positions', name: 'positions', component: PositionsView, meta: { requiresAuth: true } },
  { path: '/settings', name: 'settings', component: SettingsView, meta: { requiresAuth: true } },
  { path: '/login', name: 'login', component: LoginView, meta: { guestOnly: true } },
  { path: '/register', name: 'register', component: RegisterView, meta: { guestOnly: true } },
]

const router = createRouter({
  history: createWebHistory(),
  routes,
})

router.beforeEach((to) => {
  const authState = JSON.parse(window.localStorage.getItem('utrade.auth') || 'null')
  const isAuthenticated = Boolean(authState?.token)

  if (to.meta.requiresAuth && !isAuthenticated) {
    return { name: 'login', query: { redirect: to.fullPath } }
  }

  if (to.meta.guestOnly && isAuthenticated) {
    return { name: 'main' }
  }

  return true
})

export default router