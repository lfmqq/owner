import { computed, ref } from 'vue'
import { getCurrentUserApi, loginApi, logoutApi } from '../api/auth'
import { getDatabaseStatusApi } from '../api/database'
import { setAuthToken } from '../api/request'

const tokenKey = 'owner-auth-token'

export function useAuth() {
  const token = ref(localStorage.getItem(tokenKey) || '')
  const user = ref(null)
  const dbStatus = ref(null)
  const loading = ref(false)
  const checkingSession = ref(false)
  const error = ref('')

  setAuthToken(token.value)

  const signedIn = computed(() => Boolean(user.value && token.value))
  const displayName = computed(() => user.value?.nickname || user.value?.username || 'Owner')

  async function refreshDbStatus() {
    dbStatus.value = await getDatabaseStatusApi()
  }

  function clearSession() {
    token.value = ''
    user.value = null
    dbStatus.value = null
    setAuthToken('')
    localStorage.removeItem(tokenKey)
  }

  async function login(credentials) {
    loading.value = true
    error.value = ''

    try {
      const data = await loginApi(credentials)
      token.value = data.token
      user.value = data.user
      setAuthToken(data.token)
      localStorage.setItem(tokenKey, data.token)
      await refreshDbStatus()
      return true
    } catch (err) {
      error.value = err instanceof Error ? err.message : '登录失败'
      return false
    } finally {
      loading.value = false
    }
  }

  async function restoreSession() {
    if (!token.value) {
      return false
    }

    checkingSession.value = true

    try {
      setAuthToken(token.value)
      user.value = await getCurrentUserApi()
      await refreshDbStatus()
      return true
    } catch {
      clearSession()
      return false
    } finally {
      checkingSession.value = false
    }
  }

  async function logout() {
    try {
      await logoutApi()
    } finally {
      clearSession()
    }
  }

  return {
    token,
    user,
    dbStatus,
    loading,
    checkingSession,
    error,
    signedIn,
    displayName,
    login,
    logout,
    restoreSession
  }
}
