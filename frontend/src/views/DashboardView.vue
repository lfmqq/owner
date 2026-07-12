<script setup>
import { computed, ref } from 'vue'
import AdminHeader from '../components/admin/AdminHeader.vue'
import AdminSidebar from '../components/admin/AdminSidebar.vue'
import AnalysisCharts from '../components/admin/AnalysisCharts.vue'
import MetricCards from '../components/admin/MetricCards.vue'
import { menuGroups } from '../data/adminMenu'
import { createStatCards } from '../data/dashboardStats'

const props = defineProps({
  displayName: {
    type: String,
    required: true
  },
  dbStatus: {
    type: Object,
    default: null
  }
})

const emit = defineEmits(['logout'])
const chartsRef = ref(null)
const statCards = computed(() => createStatCards(props.dbStatus))

function refreshCharts() {
  chartsRef.value?.renderCharts()
}
</script>

<template>
  <main class="admin-shell">
    <AdminSidebar :menu-groups="menuGroups" />

    <section class="admin-main">
      <AdminHeader :display-name="displayName" @logout="emit('logout')" @refresh="refreshCharts" />

      <div class="admin-tabs">
        <el-tag type="primary" effect="dark">分析页</el-tag>
        <el-tag effect="plain">工作台</el-tag>
      </div>

      <section class="admin-content">
        <MetricCards :cards="statCards" />
        <AnalysisCharts ref="chartsRef" />
      </section>
    </section>
  </main>
</template>

<style scoped>
.admin-shell {
  min-height: 100vh;
  display: grid;
  grid-template-columns: 204px minmax(0, 1fr);
  background: #f5f7fa;
}

.admin-main {
  min-width: 0;
  min-height: 100vh;
  display: grid;
  grid-template-rows: 52px 42px 1fr;
}

.admin-tabs {
  display: flex;
  align-items: center;
  gap: 8px;
  padding: 0 18px;
  border-bottom: 1px solid #dfe4ed;
  background: #ffffff;
}

.admin-content {
  min-width: 0;
  overflow: auto;
  padding: 20px;
}

@media (max-width: 900px) {
  .admin-shell {
    grid-template-columns: 72px minmax(0, 1fr);
  }
}

@media (max-width: 700px) {
  .admin-shell {
    display: block;
  }

  .admin-content {
    padding: 12px;
  }
}
</style>
