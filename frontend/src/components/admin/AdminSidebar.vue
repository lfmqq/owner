<script setup>
defineProps({
  menuGroups: {
    type: Array,
    required: true
  }
})
</script>

<template>
  <aside class="admin-sidebar">
    <div class="admin-brand">
      <div class="brand-mark">V</div>
      <strong>OwnerAdmin</strong>
    </div>

    <nav class="admin-menu" aria-label="后台菜单">
      <div v-for="group in menuGroups" :key="group.title" class="menu-group">
        <div class="menu-title" :class="{ active: group.children?.some((item) => item.active) }">
          <el-icon><component :is="group.icon" /></el-icon>
          <span>{{ group.title }}</span>
        </div>
        <div v-if="group.children" class="submenu">
          <button
            v-for="item in group.children"
            :key="item.title"
            class="submenu-item"
            :class="{ active: item.active }"
            type="button"
          >
            {{ item.title }}
          </button>
        </div>
      </div>
    </nav>
  </aside>
</template>

<style scoped>
.admin-sidebar {
  min-height: 100vh;
  overflow: hidden;
  background: #001529;
  color: #d7e3f4;
}

.admin-brand {
  height: 64px;
  display: flex;
  align-items: center;
  gap: 12px;
  padding: 0 18px;
  color: #ffffff;
  font-size: 18px;
  font-weight: 800;
}

.brand-mark {
  width: 36px;
  height: 36px;
  display: grid;
  place-items: center;
  border-radius: 8px;
  background: linear-gradient(135deg, #21d4fd 0%, #b721ff 52%, #ff3f9a 100%);
  color: #ffffff;
  font-weight: 900;
}

.admin-menu {
  padding: 12px 0 24px;
}

.menu-title,
.submenu-item {
  width: 100%;
  min-height: 48px;
  display: flex;
  align-items: center;
  gap: 12px;
  padding: 0 24px;
  border: 0;
  background: transparent;
  color: #d7e3f4;
  font-size: 14px;
  font-weight: 700;
  text-align: left;
}

.menu-title.active {
  color: #ffffff;
}

.submenu {
  background: #000f1f;
}

.submenu-item {
  min-height: 50px;
  padding-left: 44px;
  color: #b5c4d8;
}

.submenu-item.active {
  background: #409eff;
  color: #ffffff;
}

@media (max-width: 900px) {
  .admin-brand strong,
  .menu-title span,
  .submenu {
    display: none;
  }

  .admin-brand {
    justify-content: center;
    padding: 0;
  }

  .menu-title {
    justify-content: center;
    padding: 0;
  }
}

@media (max-width: 700px) {
  .admin-sidebar {
    min-height: auto;
  }

  .admin-brand {
    height: 56px;
    justify-content: flex-start;
    padding: 0 16px;
  }

  .admin-brand strong {
    display: inline;
  }

  .admin-menu {
    display: none;
  }
}
</style>
