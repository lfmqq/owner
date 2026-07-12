<script setup>
import LoginForm from '../components/login/LoginForm.vue'
import LoginPoster from '../components/login/LoginPoster.vue'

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
</script>

<template>
  <main class="login-shell">
    <LoginPoster />
    <LoginForm
      :loading="loading"
      :checking-session="checkingSession"
      :error="error"
      @login="emit('login', $event)"
    />
  </main>
</template>

<style scoped>
.login-shell {
  min-height: 100vh;
  display: grid;
  grid-template-columns: minmax(320px, 0.95fr) minmax(360px, 1.05fr);
  overflow: hidden;
  background:
    linear-gradient(135deg, rgb(255 217 232 / 82%) 0 30%, transparent 30% 100%),
    linear-gradient(45deg, transparent 0 66%, rgb(174 232 255 / 70%) 66% 100%),
    #fff7fb;
}

@media (max-width: 900px) {
  .login-shell {
    grid-template-columns: 1fr;
  }
}
</style>
