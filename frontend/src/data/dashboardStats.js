import { markRaw } from 'vue'
import { Bell, Connection, TrendCharts, UserFilled } from '@element-plus/icons-vue'

export function createStatCards(dbStatus) {
  return [
    {
      label: '今日访问量',
      value: '12,680',
      note: '+12.6% 较昨日',
      icon: markRaw(TrendCharts),
      tone: 'blue'
    },
    {
      label: '登录用户',
      value: '1,284',
      note: '活跃会话 326',
      icon: markRaw(UserFilled),
      tone: 'green'
    },
    {
      label: '数据库状态',
      value: dbStatus?.connected ? '已连接' : '未连接',
      note: dbStatus?.connected ? `${dbStatus.databaseName} / MySQL ${dbStatus.databaseVersion}` : '等待后端连接',
      icon: markRaw(Connection),
      tone: 'cyan'
    },
    {
      label: '待处理任务',
      value: '42',
      note: '高优先级 8',
      icon: markRaw(Bell),
      tone: 'orange'
    }
  ]
}
