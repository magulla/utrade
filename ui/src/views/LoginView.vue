<script setup>
import { computed, reactive } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { useStore } from 'vuex'

const store = useStore()
const router = useRouter()
const route = useRoute()

const form = reactive({
  email: '',
  password: '',
})

const error = computed(() => store.getters['auth/authError'])
const status = computed(() => store.getters['auth/authStatus'])

async function handleSubmit() {
  await store.dispatch('auth/login', form)
  await router.push(route.query.redirect || '/')
}
</script>

<template>
  <section class="panel narrow">
    <p class="label">Login</p>
    <h2>Access your trading workspace</h2>
    <p class="intro">Use the account created through the register flow to unlock protected screens.</p>

    <form class="auth-form" @submit.prevent="handleSubmit">
      <label>
        <span>Email</span>
        <input v-model="form.email" type="email" autocomplete="email" required />
      </label>

      <label>
        <span>Password</span>
        <input v-model="form.password" type="password" autocomplete="current-password" required />
      </label>

      <p v-if="error" class="error-message">{{ error }}</p>

      <button type="submit" :disabled="status === 'loading'">
        {{ status === 'loading' ? 'Signing in...' : 'Login' }}
      </button>
    </form>
  </section>
</template>

<style scoped>
.panel {
  padding: 2rem;
  border-radius: 24px;
  background: rgba(255, 255, 255, 0.78);
  box-shadow: 0 18px 60px rgba(15, 23, 36, 0.08);
}

.narrow {
  max-width: 40rem;
}

.label {
  margin: 0 0 0.75rem;
  text-transform: uppercase;
  letter-spacing: 0.12em;
  font-size: 0.75rem;
  color: #0f766e;
}

h2 {
  margin: 0 0 1rem;
}

.intro {
  margin: 0 0 1.5rem;
  color: #334155;
}

.auth-form {
  display: grid;
  gap: 1rem;
}

label {
  display: grid;
  gap: 0.5rem;
  color: #0f172a;
  font-weight: 600;
}

input {
  padding: 0.9rem 1rem;
  border: 1px solid #cbd5e1;
  border-radius: 14px;
  background: #fff;
  font: inherit;
}

button {
  width: fit-content;
  padding: 0.9rem 1.4rem;
  border: 0;
  border-radius: 999px;
  background: #0f766e;
  color: #fff;
  font: inherit;
  font-weight: 700;
  cursor: pointer;
}

button:disabled {
  opacity: 0.7;
  cursor: progress;
}

.error-message {
  margin: 0;
  color: #b91c1c;
}
</style>