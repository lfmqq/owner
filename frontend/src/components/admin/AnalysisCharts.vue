<script setup>
import * as echarts from 'echarts'
import { DataAnalysis, Menu as MenuIcon } from '@element-plus/icons-vue'
import { nextTick, onBeforeUnmount, onMounted, ref } from 'vue'
import { activeChartOption, salesChartOption, sourceChartOption } from '../../data/chartOptions'

const sourceChartRef = ref(null)
const activeChartRef = ref(null)
const salesChartRef = ref(null)
let charts = []

function disposeCharts() {
  charts.forEach((chart) => chart.dispose())
  charts = []
}

async function renderCharts() {
  await nextTick()
  disposeCharts()

  if (!sourceChartRef.value || !activeChartRef.value || !salesChartRef.value) {
    return
  }

  const sourceChart = echarts.init(sourceChartRef.value)
  const activeChart = echarts.init(activeChartRef.value)
  const salesChart = echarts.init(salesChartRef.value)

  sourceChart.setOption(sourceChartOption)
  activeChart.setOption(activeChartOption)
  salesChart.setOption(salesChartOption)
  charts = [sourceChart, activeChart, salesChart]
}

function resizeCharts() {
  charts.forEach((chart) => chart.resize())
}

onMounted(() => {
  renderCharts()
  window.addEventListener('resize', resizeCharts)
})

onBeforeUnmount(() => {
  window.removeEventListener('resize', resizeCharts)
  disposeCharts()
})

defineExpose({
  renderCharts
})
</script>

<template>
  <div class="chart-row">
    <article class="analysis-card source-card">
      <header>
        <h2>用户访问来源</h2>
        <el-tag size="small" type="info">实时</el-tag>
      </header>
      <div ref="sourceChartRef" class="chart chart-sm"></div>
    </article>

    <article class="analysis-card active-card">
      <header>
        <h2>每周用户活跃量</h2>
        <el-tag size="small" type="success">周报</el-tag>
      </header>
      <div ref="activeChartRef" class="chart chart-sm"></div>
    </article>
  </div>

  <article class="analysis-card full-card">
    <header>
      <h2>每月销售额</h2>
      <div class="card-tools">
        <el-button size="small" plain>
          <el-icon><DataAnalysis /></el-icon>
          导出
        </el-button>
        <el-button size="small" type="primary">
          <el-icon><MenuIcon /></el-icon>
          查看详情
        </el-button>
      </div>
    </header>
    <div ref="salesChartRef" class="chart chart-lg"></div>
  </article>
</template>

<style scoped>
.chart-row {
  display: grid;
  grid-template-columns: 0.74fr 1fr;
  gap: 20px;
  margin-bottom: 20px;
}

.analysis-card {
  min-width: 0;
  border: 1px solid #dfe4ed;
  border-radius: 4px;
  background: #ffffff;
}

.analysis-card header {
  min-height: 54px;
  display: flex;
  align-items: center;
  justify-content: space-between;
  gap: 16px;
  padding: 0 18px;
  border-bottom: 1px solid #edf0f5;
}

.analysis-card h2 {
  margin: 0;
  color: #303744;
  font-size: 16px;
  font-weight: 800;
}

.card-tools {
  display: flex;
  align-items: center;
  gap: 10px;
}

.chart {
  width: 100%;
}

.chart-sm {
  height: 304px;
}

.chart-lg {
  height: 360px;
}

@media (max-width: 1180px) {
  .chart-row {
    grid-template-columns: 1fr;
  }
}

@media (max-width: 700px) {
  .analysis-card header {
    align-items: flex-start;
    flex-direction: column;
    padding: 14px;
  }
}
</style>
