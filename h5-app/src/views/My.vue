<template>
  <div class="my-page">
    <!-- 头部卡片 -->
    <div class="my-header">
      <div class="mh-brand">融查查科技</div>
      <div class="mh-user">
        <div class="mh-avatar">周</div>
        <div class="mh-info">
          <div class="mh-name">周林科</div>
          <div class="mh-phone">136 **** 0342</div>
          <div class="mh-dept">业务部</div>
        </div>
        <div class="mh-bell" @click="goNotice">
          <svg viewBox="0 0 24 24" width="20" height="20" fill="#fff"><path d="M12 22c1.1 0 2-.9 2-2h-4c0 1.1.9 2 2 2zm6-6v-5c0-3.07-1.63-5.64-4.5-6.32V4c0-.83-.67-1.5-1.5-1.5s-1.5.67-1.5 1.5v.68C7.64 5.36 6 7.92 6 11v5l-2 2v1h16v-1l-2-2z"/></svg>
          <span v-if="unreadCount > 0" class="mh-badge">{{ unreadCount > 99 ? '99+' : unreadCount }}</span>
        </div>
      </div>
      <div class="mh-roles">
        <span>业务经理</span><span>按揭专员</span><span>财务人员</span><span>按揭总监</span><span>方案审批员</span><span>管理员</span>
      </div>
      <div class="mh-stats">
        <div><b>¥0</b><span>累计佣金</span></div>
        <div><b>0</b><span>邀约客户</span></div>
        <div><b>0</b><span>团队成员</span></div>
      </div>
    </div>

    <!-- 业务功能组 -->
    <div class="h5-card">
      <div class="h5-list-item" style="--icon-color:#F59E0B;--icon-bg:#FFF7ED">
        <div class="hli-icon">💵</div>
        <div class="hli-text">我的佣金</div>
        <span class="hli-arrow">
          <svg viewBox="0 0 24 24" width="16" height="16" fill="#C8C9CC"><path d="M9 5l7 7-7 7" stroke="#C8C9CC" stroke-width="2" fill="none"/></svg>
        </span>
      </div>
      <div class="h5-list-item" style="--icon-color:#3B82F6;--icon-bg:#EFF6FF">
        <div class="hli-icon">🤝</div>
        <div class="hli-text">我的邀约</div>
        <span class="hli-arrow">
          <svg viewBox="0 0 24 24" width="16" height="16" fill="#C8C9CC"><path d="M9 5l7 7-7 7" stroke="#C8C9CC" stroke-width="2" fill="none"/></svg>
        </span>
      </div>
      <div class="h5-list-item" style="--icon-color:#8B5CF6;--icon-bg:#F5F3FF">
        <div class="hli-icon">👥</div>
        <div class="hli-text">我的团队</div>
        <span class="hli-arrow">
          <svg viewBox="0 0 24 24" width="16" height="16" fill="#C8C9CC"><path d="M9 5l7 7-7 7" stroke="#C8C9CC" stroke-width="2" fill="none"/></svg>
        </span>
      </div>
    </div>

    <!-- 系统功能组 -->
    <div class="h5-card">
      <div class="h5-list-item" style="--icon-color:#9CA3AF;--icon-bg:#F3F4F6">
        <div class="hli-icon">ℹ️</div>
        <div class="hli-text">关于我们</div>
        <span class="hli-extra">v1.2.0</span>
        <span class="hli-arrow">
          <svg viewBox="0 0 24 24" width="16" height="16" fill="#C8C9CC"><path d="M9 5l7 7-7 7" stroke="#C8C9CC" stroke-width="2" fill="none"/></svg>
        </span>
      </div>
      <div class="h5-list-item" style="--icon-color:#F59E0B;--icon-bg:#FFF7ED">
        <div class="hli-icon">⚙️</div>
        <div class="hli-text">设置</div>
        <span class="hli-arrow">
          <svg viewBox="0 0 24 24" width="16" height="16" fill="#C8C9CC"><path d="M9 5l7 7-7 7" stroke="#C8C9CC" stroke-width="2" fill="none"/></svg>
        </span>
      </div>
      <div class="h5-list-item" style="--icon-color:#10B981;--icon-bg:#ECFDF5">
        <div class="hli-icon">📞</div>
        <div class="hli-text">联系我们</div>
        <span class="hli-arrow">
          <svg viewBox="0 0 24 24" width="16" height="16" fill="#C8C9CC"><path d="M9 5l7 7-7 7" stroke="#C8C9CC" stroke-width="2" fill="none"/></svg>
        </span>
      </div>
      <div class="h5-list-item" style="--icon-color:#EF4444;--icon-bg:#FEE2E2" @click="goNotice">
        <div class="hli-icon">💬</div>
        <div class="hli-text">系统消息</div>
        <span v-if="unreadCount > 0" class="hli-badge">{{ unreadCount > 99 ? '99+' : unreadCount }}</span>
        <span class="hli-arrow">
          <svg viewBox="0 0 24 24" width="16" height="16" fill="#C8C9CC"><path d="M9 5l7 7-7 7" stroke="#C8C9CC" stroke-width="2" fill="none"/></svg>
        </span>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import { getUnreadCount } from '../api/notice'

const router = useRouter()
const unreadCount = ref(0)

const goNotice = () => {
  router.push('/notice/list')
}

const fetchUnreadCount = async () => {
  try {
    const count = await getUnreadCount()
    unreadCount.value = count
  } catch (e) {
    // 静默处理
  }
}

onMounted(() => {
  fetchUnreadCount()
})
</script>

<style scoped>
.my-page {
  min-height: 100vh;
  background: var(--h5-bg);
  padding-bottom: 70px;
}

.my-header {
  position: relative;
  background: linear-gradient(135deg, #F89A6F 0%, #F07C4F 100%);
  padding: 12px 16px 22px;
  border-radius: 0 0 24px 24px;
  color: #fff;
  overflow: hidden;
}
.my-header::after {
  content: "";
  position: absolute;
  right: -30px;
  top: -30px;
  width: 140px;
  height: 140px;
  border-radius: 50%;
  background: rgba(255,255,255,.08);
}
.my-header::before {
  content: "";
  position: absolute;
  left: -40px;
  bottom: -50px;
  width: 120px;
  height: 120px;
  border-radius: 50%;
  background: rgba(255,255,255,.06);
}

.mh-brand {
  position: relative;
  z-index: 2;
  font-size: 17px;
  font-weight: 700;
  letter-spacing: .5px;
  margin-bottom: 18px;
  display: flex;
  align-items: center;
  gap: 8px;
}
.mh-brand::before {
  content: "";
  width: 22px;
  height: 22px;
  border-radius: 6px;
  background: #fff;
  flex-shrink: 0;
}

.mh-user {
  position: relative;
  z-index: 2;
  display: flex;
  align-items: center;
  gap: 12px;
  margin-bottom: 14px;
}
.mh-avatar {
  width: 58px;
  height: 58px;
  border-radius: 14px;
  background: #fff;
  display: flex;
  align-items: center;
  justify-content: center;
  font-size: 24px;
  color: #F07C4F;
  font-weight: 700;
  box-shadow: 0 4px 12px rgba(0,0,0,.12);
}
.mh-info { flex: 1; }
.mh-name { font-size: 18px; font-weight: 700; margin-bottom: 3px; }
.mh-phone { font-size: 13px; opacity: .9; margin-bottom: 2px; }
.mh-dept { font-size: 12px; opacity: .8; }

.mh-bell {
  width: 40px;
  height: 40px;
  border-radius: 50%;
  background: rgba(255,255,255,.18);
  display: flex;
  align-items: center;
  justify-content: center;
  position: relative;
  backdrop-filter: blur(4px);
  cursor: pointer;
}
.mh-badge {
  position: absolute;
  top: -2px;
  right: -2px;
  min-width: 18px;
  height: 18px;
  padding: 0 5px;
  border-radius: 9px;
  background: #FF4D4F;
  color: #fff;
  font-size: 11px;
  font-weight: 700;
  display: flex;
  align-items: center;
  justify-content: center;
  border: 2px solid #F07C4F;
}

.mh-roles {
  position: relative;
  z-index: 2;
  display: flex;
  flex-wrap: wrap;
  gap: 8px;
  margin-bottom: 18px;
}
.mh-roles span {
  padding: 4px 10px;
  border-radius: 20px;
  background: rgba(255,255,255,.22);
  font-size: 11px;
  font-weight: 500;
  color: #fff;
}

.mh-stats {
  position: relative;
  z-index: 2;
  display: flex;
  justify-content: space-around;
  text-align: center;
}
.mh-stats > div { display: flex; flex-direction: column; gap: 4px; }
.mh-stats b { font-size: 20px; font-weight: 700; }
.mh-stats span { font-size: 11px; opacity: .85; }

.h5-card {
  background: #fff;
  border-radius: 14px;
  margin: 12px 14px 0;
  padding: 0 16px;
  box-shadow: 0 2px 10px rgba(0,0,0,.04);
}

.h5-list-item {
  display: flex;
  align-items: center;
  gap: 12px;
  padding: 15px 0;
  border-bottom: 1px solid #F2F3F5;
  cursor: pointer;
  transition: opacity .12s;
}
.h5-list-item:last-child { border-bottom: none; }
.h5-list-item:active { opacity: .75; }

.hli-icon {
  width: 34px;
  height: 34px;
  border-radius: 10px;
  display: flex;
  align-items: center;
  justify-content: center;
  font-size: 18px;
  flex-shrink: 0;
  background: var(--icon-bg, #F1F5F9);
  color: var(--icon-color, #64748B);
}
.hli-text { flex: 1; font-size: 15px; color: #333; font-weight: 500; }
.hli-arrow {
  color: #C8C9CC;
  font-size: 18px;
  margin-left: 4px;
  display: flex;
  align-items: center;
}
.hli-badge {
  min-width: 20px;
  height: 20px;
  padding: 0 6px;
  border-radius: 10px;
  background: #EF4444;
  color: #fff;
  font-size: 12px;
  font-weight: 700;
  display: flex;
  align-items: center;
  justify-content: center;
  margin-right: 4px;
}
.hli-extra { font-size: 13px; color: #999; margin-right: 4px; }
</style>
