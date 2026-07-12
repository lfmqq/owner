<script setup>
import { reactive } from 'vue'

defineProps({
  loading: {
    type: Boolean,
    default: false
  },
  checkingSession: {
    type: Boolean,
    default: false
  },
  error: {
    type: String,
    default: ''
  }
})

const emit = defineEmits(['login'])
const form = reactive({
  username: 'admin',
  password: 'admin123'
})

function submit() {
  emit('login', { ...form })
}
</script>

<template>
  <section class="auth-panel">
    <form class="login-card" @submit.prevent="submit">
      <p class="eyebrow">Owner System</p>
      <h1>欢迎回来</h1>

      <label>
        <span>账号</span>
        <input v-model.trim="form.username" autocomplete="username" name="username" placeholder="admin" />
      </label>

      <label>
        <span>密码</span>
        <input v-model="form.password" autocomplete="current-password" name="password" placeholder="admin123" type="password" />
      </label>

      <p v-if="error" class="error">{{ error }}</p>
      <p v-else-if="checkingSession" class="hint">正在恢复登录状态...</p>

      <button class="login-submit" type="submit" :disabled="loading">
        {{ loading ? '登录中...' : '登录' }}
      </button>
    </form>
  </section>
</template>

<style scoped>
.auth-panel {
  min-height: 100vh;
  display: grid;
  align-content: center;
  padding: 44px clamp(22px, 6vw, 76px);
}

.login-card {
  width: min(560px, 100%);
  padding: 34px;
  border: 3px solid #1c2140;
  border-radius: 8px;
  background: rgb(255 255 255 / 88%);
  box-shadow: 14px 14px 0 #1c2140;
  backdrop-filter: blur(14px);
}

.eyebrow {
  margin: 0 0 12px;
  color: #ef4b7f;
  font-size: 13px;
  font-weight: 900;
  letter-spacing: 0;
  text-transform: uppercase;
}

.login-card h1 {
  margin: 0;
  color: #1c2140;
  font-size: clamp(34px, 7vw, 58px);
  line-height: 1.04;
  letter-spacing: 0;
}

label {
  display: grid;
  gap: 8px;
  margin-top: 22px;
  color: #313757;
  font-weight: 800;
}

input {
  width: 100%;
  min-height: 50px;
  padding: 0 14px;
  border: 2px solid #1c2140;
  border-radius: 8px;
  outline: none;
  background: #fffdf8;
  color: #1c2140;
  box-shadow: 5px 5px 0 #ffe079;
}

input:focus {
  border-color: #ef4b7f;
  box-shadow: 5px 5px 0 #8ce5ff;
}

.error,
.hint {
  min-height: 22px;
  margin: 16px 0 0;
  font-size: 14px;
  font-weight: 800;
}

.error {
  color: #c52446;
}

.hint {
  color: #53617a;
}

.login-submit {
  min-height: 48px;
  margin-top: 22px;
  padding: 0 22px;
  border: 2px solid #1c2140;
  border-radius: 8px;
  background: #ff75a0;
  color: #1c2140;
  font-weight: 900;
  box-shadow: 6px 6px 0 #1c2140;
}

.login-submit:disabled {
  cursor: wait;
  opacity: 0.68;
}

@media (max-width: 900px) {
  .auth-panel {
    min-height: auto;
    justify-self: center;
    padding: 34px 18px 48px;
  }
}

@media (max-width: 700px) {
  .login-card {
    padding: 26px 20px;
    box-shadow: 9px 9px 0 #1c2140;
  }
}
</style>
