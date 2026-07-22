<template>
  <router-view />
  <TabBar v-if="showTabBar" />
</template>

<script setup>
import { computed } from 'vue'
import { useRoute } from 'vue-router'
import TabBar from './components/TabBar.vue'

const route = useRoute()
const showTabBar = computed(() => route.meta.showTabBar !== false)
</script>

<style>
:root {
  --h5-primary: #F07C4F;
  --h5-primary-d: #E56A3E;
  --h5-primary-l: #FFF2ED;
  --h5-bg: #F5F6FA;
  --h5-card: #FFFFFF;
  --notice-blue: #4364E8;
  --announce-orange: #F59E0B;
  --unread-red: #EF4444;
  --text: #1E293B;
  --text-2: #64748B;
  --text-3: #94A3B8;
  --border: #F2F3F5;
}
</style>
