<template>
  <router-view />
</template>

<script setup>
</script>

<style>
/* 全局样式 - 参考原型配色 */
:root {
  --primary: #4364E8;
  --primary-dark: #3349C7;
  --primary-light: #EEF2FE;
  --notice-blue: #3B82F6;
  --announce-orange: #F59E0B;
  --status-on: #10B981;
  --status-off: #94A3B8;
  --danger: #EF4444;
  --bg: #F1F5F9;
  --card: #FFFFFF;
  --border: #E2E8F0;
  --text: #1E293B;
  --text-2: #64748B;
  --text-3: #94A3B8;
}

body {
  margin: 0;
  padding: 0;
  background: var(--bg);
  font-family: -apple-system, "PingFang SC", "Microsoft YaHei", sans-serif;
  color: var(--text);
  font-size: 14px;
  -webkit-font-smoothing: antialiased;
}

/* Element Plus 主题色覆盖 */
.el-button--primary {
  --el-button-bg-color: #4364E8;
  --el-button-border-color: #4364E8;
  --el-button-hover-bg-color: #3349C7;
  --el-button-hover-border-color: #3349C7;
  --el-button-active-bg-color: #2D42B0;
  --el-button-active-border-color: #2D42B0;
}

/* 若依风格布局 */
.admin-layout {
  display: flex;
  min-height: 100vh;
}

.sidebar {
  width: 220px;
  background: #1E293B;
  color: #CBD5E1;
  flex-shrink: 0;
  padding-top: 8px;
}

.sidebar .menu-group {
  padding: 14px 22px 6px;
  font-size: 11px;
  color: #64748B;
  letter-spacing: 1px;
}

.sidebar .menu-item {
  display: flex;
  align-items: center;
  gap: 10px;
  padding: 12px 22px;
  font-size: 14px;
  cursor: pointer;
  transition: 0.15s;
  border-left: 3px solid transparent;
}

.sidebar .menu-item:hover {
  background: #334155;
  color: #fff;
}

.sidebar .menu-item.active {
  background: #334155;
  color: #fff;
  border-left-color: var(--primary);
}

.sidebar .menu-item .icon {
  width: 18px;
  text-align: center;
  font-size: 15px;
  opacity: 0.85;
}

.main-area {
  flex: 1;
  display: flex;
  flex-direction: column;
  min-width: 0;
}

.top-header {
  height: 56px;
  background: #fff;
  display: flex;
  align-items: center;
  justify-content: space-between;
  padding: 0 24px;
  border-bottom: 1px solid var(--border);
}

.top-header .breadcrumb {
  font-size: 14px;
  color: var(--text-2);
}

.top-header .breadcrumb b {
  color: var(--text);
  font-weight: 600;
}

.top-header .breadcrumb .sep {
  margin: 0 8px;
  color: var(--text-3);
}

.top-header .right-info {
  display: flex;
  align-items: center;
  gap: 16px;
  color: var(--text-2);
  font-size: 13px;
}

.top-header .user-avatar {
  width: 32px;
  height: 32px;
  border-radius: 50%;
  background: linear-gradient(135deg, #4364E8, #7C3AED);
  color: #fff;
  display: flex;
  align-items: center;
  justify-content: center;
  font-size: 13px;
  font-weight: 600;
}

.content-area {
  flex: 1;
  padding: 20px 24px;
  overflow: auto;
}
</style>
