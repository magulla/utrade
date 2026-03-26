import { createStore } from 'vuex'
import auth from './modules/auth'

export default createStore({
  modules: {
    auth,
  },
  state() {
    return {
      appName: 'utrade',
      apiBaseUrl: '/api',
    }
  },
  getters: {
    applicationName: (state) => state.appName,
    apiBaseUrl: (state) => state.apiBaseUrl,
  },
})