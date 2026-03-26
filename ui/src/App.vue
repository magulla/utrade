<script setup>
import { computed } from 'vue'
import { useStore } from 'vuex'

const store = useStore()

const isAuthenticated = computed(() => store.getters['auth/isAuthenticated'])
const currentUserEmail = computed(() => store.getters['auth/currentUserEmail'])

function logout() {
  store.dispatch('auth/logout')
}
</script>

<template>
  <div class="app-shell">
    <aside class="sidebar">
      <div>
        <p class="eyebrow">utrade</p>
        <h1>Trading Workspace</h1>
        <p class="status" v-if="isAuthenticated">Signed in as {{ currentUserEmail }}</p>
        <p class="status" v-else>Authentication required for portfolio access</p>
      </div>

      <nav class="nav-links">
        <RouterLink to="/">Main</RouterLink>
        <RouterLink to="/portfolio">Portfolio</RouterLink>
        <RouterLink to="/positions">Positions</RouterLink>
        <RouterLink to="/settings">User Settings</RouterLink>
        <RouterLink v-if="!isAuthenticated" to="/login">Login</RouterLink>
        <RouterLink v-if="!isAuthenticated" to="/register">Register</RouterLink>
        <button v-if="isAuthenticated" class="logout-button" type="button" @click="logout">
          Logout
        </button>
      </nav>
    </aside>

    <main class="content">
      <RouterView />
    </main>
  </div>
</template>

<style scoped>
.app-shell {
  display: grid;
  grid-template-columns: 280px 1fr;
  min-height: 100vh;
}

.sidebar {
  display: flex;
  flex-direction: column;
  justify-content: space-between;
  padding: 2rem;
  background: linear-gradient(180deg, #11233b 0%, #0f1724 100%);
  color: #f4f7fb;
}

.eyebrow {
  margin: 0 0 0.5rem;
  text-transform: uppercase;
  letter-spacing: 0.14em;
  font-size: 0.75rem;
  color: #7dd3fc;
}

h1 {
  margin: 0;
  font-size: 2rem;
  line-height: 1.1;
}

.status {
  margin: 1rem 0 0;
  color: #cbd5e1;
  line-height: 1.5;
}

.nav-links {
  display: grid;
  gap: 0.75rem;
}

.nav-links a {
  color: #d6e4f0;
  text-decoration: none;
  font-weight: 600;
}

.logout-button {
  width: fit-content;
  padding: 0;
  border: 0;
  background: transparent;
  color: #fda4af;
  font: inherit;
  font-weight: 600;
  cursor: pointer;
}

.nav-links a.router-link-active {
  color: #7dd3fc;
}

.content {
  padding: 2rem;
  background: radial-gradient(circle at top, #f5fbff 0%, #edf3f7 45%, #e6edf3 100%);
}

@media (max-width: 960px) {
  .app-shell {
    grid-template-columns: 1fr;
  }

  .sidebar {
    gap: 2rem;
  }

  .content {
    padding: 1.25rem;
  }
}
</style>
