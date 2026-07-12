<script setup>
import { onMounted, ref, watch } from 'vue'
import IntroSplash from './components/intro/IntroSplash.vue'
import { useAuth } from './composables/useAuth'
import DashboardView from './views/DashboardView.vue'
import LoginView from './views/LoginView.vue'

const auth = useAuth()
const showIntro = ref(!auth.token.value)

function enterLogin() {
  showIntro.value = false
}

async function logout() {
  await auth.logout()
  showIntro.value = true
}

watch(auth.signedIn, (signedIn) => {
  if (signedIn) {
    showIntro.value = false
  }
})

onMounted(async () => {
  if (auth.token.value) {
    const restored = await auth.restoreSession()
    showIntro.value = !restored
  }
})
</script>

<template>
  <IntroSplash v-if="showIntro && !auth.signedIn.value" @enter="enterLogin" />
  <LoginView
    v-else-if="!auth.signedIn.value"
    :loading="auth.loading.value"
    :checking-session="auth.checkingSession.value"
    :error="auth.error.value"
    @login="auth.login"
  />
  <DashboardView
    v-else
    :display-name="auth.displayName.value"
    :db-status="auth.dbStatus.value"
    @logout="logout"
  />
</template>
