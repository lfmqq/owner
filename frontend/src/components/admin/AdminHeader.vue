<script setup>
import { Fold, FullScreen, Refresh, SwitchButton } from '@element-plus/icons-vue'

defineProps({
  displayName: {
    type: String,
    required: true
  }
})

const emit = defineEmits(['logout', 'refresh'])
</script>

<template>
  <header class="admin-header">
    <div class="header-left">
      <el-button text class="icon-action">
        <el-icon><Fold /></el-icon>
      </el-button>
      <el-breadcrumb separator="/">
        <el-breadcrumb-item>首页</el-breadcrumb-item>
        <el-breadcrumb-item>分析页</el-breadcrumb-item>
      </el-breadcrumb>
    </div>

    <div class="header-actions">
      <el-button text class="icon-action">
        <el-icon><FullScreen /></el-icon>
      </el-button>
      <el-button text class="icon-action" @click="emit('refresh')">
        <el-icon><Refresh /></el-icon>
      </el-button>
      <el-avatar :size="30" class="admin-avatar">
        {{ displayName.slice(0, 1).toUpperCase() }}
      </el-avatar>
      <span class="admin-name">{{ displayName }}</span>
      <el-button text class="logout-link" @click="emit('logout')">
        <el-icon><SwitchButton /></el-icon>
        退出
      </el-button>
    </div>
  </header>
</template>

<style scoped>
.admin-header {
  display: flex;
  align-items: center;
  justify-content: space-between;
  gap: 16px;
  padding: 0 18px;
  border-bottom: 1px solid #dfe4ed;
  background: #ffffff;
}

.header-left,
.header-actions {
  display: flex;
  align-items: center;
  gap: 10px;
}

.icon-action.el-button {
  width: 32px;
  height: 32px;
  padding: 0;
  color: #303744;
}

.admin-avatar {
  background: linear-gradient(135deg, #92d8ff, #ffb3d5);
  color: #24324a;
  font-weight: 900;
}

.admin-name {
  color: #4f5b6d;
  font-size: 14px;
  font-weight: 700;
}

.logout-link.el-button {
  color: #667085;
}

@media (max-width: 700px) {
  .admin-header {
    min-height: 56px;
    align-items: flex-start;
    flex-direction: column;
    padding: 10px 12px;
  }

  .header-actions {
    width: 100%;
    justify-content: flex-start;
    flex-wrap: wrap;
  }
}
</style>
