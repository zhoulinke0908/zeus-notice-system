<template>
  <div class="tabbar">
    <div class="tb" :class="{ active: currentTab === 'home' }">
      <span class="ti">🏠</span>
      <span>首页</span>
    </div>
    <div class="tb" :class="{ active: currentTab === 'customer' }">
      <span class="ti">👥</span>
      <span>客户管理</span>
    </div>
    <div class="tb" :class="{ active: currentTab === 'expand' }">
      <span class="ti">🚀</span>
      <span>拓客空间</span>
    </div>
    <div class="tb" :class="{ active: currentTab === 'product' }">
      <span class="ti">📦</span>
      <span>产品管理</span>
    </div>
    <div class="tb" :class="{ active: currentTab === 'my' }" @click="$router.push('/my')">
      <span class="ti">👤</span>
      <span>我的</span>
    </div>
  </div>
</template>

<script setup>
import { computed } from 'vue'
import { useRoute } from 'vue-router'

const route = useRoute()
const currentTab = computed(() => {
  if (route.path === '/my') return 'my'
  if (route.path.startsWith('/customer')) return 'customer'
  if (route.path.startsWith('/expand')) return 'expand'
  if (route.path.startsWith('/product')) return 'product'
  return 'home'
})
</script>

<style scoped>
.tabbar {
  position: fixed;
  bottom: 0;
  left: 0;
  right: 0;
  height: 62px;
  background: #fff;
  border-top: 1px solid #F2F3F5;
  display: flex;
  z-index: 50;
  padding-bottom: env(safe-area-inset-bottom);
}
.tb {
  flex: 1;
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
  gap: 3px;
  font-size: 10px;
  color: #999;
  cursor: pointer;
}
.tb.active { color: #F07C4F; }
.tb .ti {
  font-size: 21px;
  height: 24px;
  display: flex;
  align-items: center;
  justify-content: center;
}
.tb span:last-child { transform: scale(.92); }
</style>
