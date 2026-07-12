import { markRaw } from 'vue'
import { Box, Document, Guide, House, Monitor, Setting, Tools } from '@element-plus/icons-vue'

export const menuGroups = [
  {
    title: '首页',
    icon: markRaw(House),
    children: [
      { title: '分析页', active: true },
      { title: '工作台' }
    ]
  },
  { title: '文档', icon: markRaw(Document) },
  { title: '引导', icon: markRaw(Guide) },
  { title: '组件', icon: markRaw(Box) },
  { title: '功能', icon: markRaw(Tools) },
  { title: '系统监控', icon: markRaw(Monitor) },
  { title: '权限管理', icon: markRaw(Setting) }
]
