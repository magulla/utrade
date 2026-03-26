import { login, register } from '../../services/auth-api'

const STORAGE_KEY = 'utrade.auth'

function readPersistedAuth() {
  const storedValue = window.localStorage.getItem(STORAGE_KEY)

  if (!storedValue) {
    return {
      token: null,
      userId: null,
      email: null,
    }
  }

  try {
    return JSON.parse(storedValue)
  } catch {
    window.localStorage.removeItem(STORAGE_KEY)
    return {
      token: null,
      userId: null,
      email: null,
    }
  }
}

function persistAuthState(state) {
  window.localStorage.setItem(STORAGE_KEY, JSON.stringify({
    token: state.token,
    userId: state.userId,
    email: state.email,
  }))
}

export default {
  namespaced: true,
  state() {
    const persistedAuth = readPersistedAuth()

    return {
      token: persistedAuth.token,
      userId: persistedAuth.userId,
      email: persistedAuth.email,
      status: 'idle',
      error: null,
    }
  },
  getters: {
    isAuthenticated: (state) => Boolean(state.token),
    currentUserEmail: (state) => state.email,
    authStatus: (state) => state.status,
    authError: (state) => state.error,
  },
  mutations: {
    authStarted(state) {
      state.status = 'loading'
      state.error = null
    },
    authSucceeded(state, payload) {
      state.status = 'authenticated'
      state.token = payload.token
      state.userId = payload.userId
      state.email = payload.email
      state.error = null
      persistAuthState(state)
    },
    authFailed(state, message) {
      state.status = 'error'
      state.error = message
    },
    authCleared(state) {
      state.status = 'idle'
      state.token = null
      state.userId = null
      state.email = null
      state.error = null
      window.localStorage.removeItem(STORAGE_KEY)
    },
  },
  actions: {
    async login({ commit }, credentials) {
      commit('authStarted')

      try {
        const response = await login(credentials)
        commit('authSucceeded', response)
        return response
      } catch (error) {
        commit('authFailed', error.message)
        throw error
      }
    },
    async register({ commit }, payload) {
      commit('authStarted')

      try {
        const response = await register(payload)
        commit('authSucceeded', response)
        return response
      } catch (error) {
        commit('authFailed', error.message)
        throw error
      }
    },
    logout({ commit }) {
      commit('authCleared')
    },
  },
}