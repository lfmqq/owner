<script setup>
defineProps({
  cards: {
    type: Array,
    required: true
  }
})
</script>

<template>
  <div class="metric-grid">
    <article v-for="card in cards" :key="card.label" class="metric-card">
      <div class="metric-copy">
        <span>{{ card.label }}</span>
        <strong>{{ card.value }}</strong>
        <small>{{ card.note }}</small>
      </div>
      <div class="metric-icon" :class="card.tone">
        <el-icon><component :is="card.icon" /></el-icon>
      </div>
    </article>
  </div>
</template>

<style scoped>
.metric-grid {
  display: grid;
  grid-template-columns: repeat(4, minmax(0, 1fr));
  gap: 16px;
  margin-bottom: 20px;
}

.metric-card {
  min-height: 112px;
  display: flex;
  align-items: center;
  justify-content: space-between;
  gap: 16px;
  padding: 18px 20px;
  border: 1px solid #dfe4ed;
  border-radius: 4px;
  background: #ffffff;
}

.metric-copy {
  min-width: 0;
  display: grid;
  gap: 7px;
}

.metric-copy span {
  color: #667085;
  font-size: 13px;
  font-weight: 700;
}

.metric-copy strong {
  color: #303744;
  font-size: 25px;
  line-height: 1.15;
  overflow-wrap: anywhere;
}

.metric-copy small {
  color: #98a2b3;
  font-size: 12px;
  line-height: 1.35;
  overflow-wrap: anywhere;
}

.metric-icon {
  width: 48px;
  height: 48px;
  flex: 0 0 auto;
  display: grid;
  place-items: center;
  border-radius: 8px;
  font-size: 24px;
}

.metric-icon.blue {
  background: #edf4ff;
  color: #409eff;
}

.metric-icon.green {
  background: #edf9f0;
  color: #67c23a;
}

.metric-icon.cyan {
  background: #eafcff;
  color: #14b8c4;
}

.metric-icon.orange {
  background: #fff7e8;
  color: #e6a23c;
}

@media (max-width: 1180px) {
  .metric-grid {
    grid-template-columns: repeat(2, minmax(0, 1fr));
  }
}

@media (max-width: 700px) {
  .metric-grid {
    grid-template-columns: 1fr;
  }
}
</style>
