import { requestJson } from './request'

export function getDatabaseStatusApi() {
  return requestJson('/api/db/status')
}
