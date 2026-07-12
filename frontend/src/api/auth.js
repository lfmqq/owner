import { requestJson } from './request'

export function loginApi(credentials) {
  return requestJson('/api/auth/login', {
    method: 'POST',
    body: JSON.stringify(credentials)
  })
}

export function getCurrentUserApi() {
  return requestJson('/api/auth/me')
}

export function logoutApi() {
  return requestJson('/api/auth/logout', {
    method: 'POST'
  })
}
