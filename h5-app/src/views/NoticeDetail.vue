<template>
  <div class="notice-detail-page">
    <!-- 导航栏 -->
    <div class="h5-nav">
      <div class="back" @click="goBack">
        <svg viewBox="0 0 24 24" width="18" height="18" fill="#fff">
          <path d="M15.41 7.41L14 6l-6 6 6 6 1.41-1.41L10.83 12z"/>
        </svg>
      </div>
      <div class="title">通知详情</div>
    </div>

    <!-- 详情内容 -->
    <div v-if="detail" class="detail-content-area">
      <div class="detail-hero">
        <div class="dh-tags">
          <span class="nc-type" :class="detail.noticeType === '1' ? 'notice' : 'announce'">
            {{ detail.noticeType === '1' ? '🔔 通知' : '📢 公告' }}
          </span>
          <span v-if="detail.priority !== '0'" class="nc-pri" :class="priorityClass(detail.priority)">
            {{ priorityText(detail.priority) }}
          </span>
        </div>
        <h2>{{ detail.noticeTitle }}</h2>
        <div class="dh-meta">
          <span class="dm">来源<b>{{ detail.createBy }}</b></span>
          <span class="dm">接收对象<b>{{ targetTypeText(detail.targetType) }}</b></span>
          <span class="dm">发布时间<b>{{ detail.createTime }}</b></span>
        </div>
      </div>
      <div class="detail-body" v-html="detail.content"></div>
    </div>

    <!-- 加载状态 -->
    <div v-else class="loading-area">
      <van-loading size="36px" vertical>加载中...</van-loading>
    </div>

    <!-- 底部操作栏 -->
    <div class="detail-foot">
      <van-button class="foot-btn" plain @click="goBack">返回列表</van-button>
      <van-button class="foot-btn primary-btn" @click="handleMarkRead" :disabled="isRead">标记已读</van-button>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted, computed } from 'vue'
import { useRouter, useRoute } from 'vue-router'
import { showToast } from 'vant'
import { getNoticeDetail, markNoticeRead } from '../api/notice'

const router = useRouter()
const route = useRoute()
const noticeId = route.params.id

const detail = ref(null)
const isRead = computed(() => detail.value?.read === true)

const goBack = () => {
  router.push('/notice/list')
}

const priorityClass = (pri) => {
  if (pri === '2') return 'urgent'
  if (pri === '1') return 'important'
  return ''
}

const priorityText = (pri) => {
  if (pri === '2') return '紧急'
  if (pri === '1') return '重要'
  return '普通'
}

const targetTypeText = (type) => {
  if (type === '0') return '全体用户'
  if (type === '1') return 'VIP用户'
  if (type === '2') return '新注册用户'
  return '未知'
}

const fetchDetail = async () => {
  try {
    detail.value = await getNoticeDetail(noticeId)
  } catch (e) {
    showToast('获取详情失败')
  }
}

const handleMarkRead = async () => {
  if (isRead.value) {
    showToast('该消息已是已读状态')
    return
  }
  try {
    await markNoticeRead(noticeId)
    if (detail.value) detail.value.read = true
    showToast('已标记为已读')
  } catch (e) {
    showToast('操作失败')
  }
}

onMounted(() => {
  fetchDetail()
})
</script>

<style scoped>
.notice-detail-page {
  min-height: 100vh;
  background: var(--h5-bg);
  display: flex;
  flex-direction: column;
}

.h5-nav {
  height: 46px;
  background: #fff;
  display: flex;
  align-items: center;
  padding: 0 12px;
  flex-shrink: 0;
  box-shadow: 0 2px 6px rgba(0,0,0,.06);
  border-bottom: 1px solid #F2F3F5;
}
.h5-nav .back {
  width: 34px;
  height: 34px;
  display: flex;
  align-items: center;
  justify-content: center;
  background: #F07C4F;
  border-radius: 50%;
  box-shadow: 0 2px 6px rgba(240,124,79,.35);
  transition: transform .12s;
}
.h5-nav .back:active { transform: scale(.92); }
.h5-nav .back svg { display: block; }
.h5-nav .title {
  position: absolute;
  left: 50%;
  transform: translateX(-50%);
  font-size: 17px;
  font-weight: 600;
  color: #333;
}

.detail-content-area {
  flex: 1;
  overflow-y: auto;
}

.detail-hero {
  padding: 20px 18px 16px;
  background: #fff;
  border-bottom: 6px solid var(--h5-bg);
}
.dh-tags { display: flex; gap: 6px; margin-bottom: 12px; }
.dh-tags h2 { margin: 0; }

.nc-type {
  display: inline-flex;
  align-items: center;
  gap: 4px;
  padding: 2px 8px;
  border-radius: 5px;
  font-size: 11px;
  font-weight: 600;
}
.nc-type.notice { background: #FFF2ED; color: #E56A3E; }
.nc-type.announce { background: #FEF3C7; color: #B45309; }

.nc-pri { font-size: 11px; padding: 1px 6px; border-radius: 4px; font-weight: 600; }
.nc-pri.urgent { background: #FEE2E2; color: #DC2626; }
.nc-pri.important { background: #FEF3C7; color: #B45309; }

.detail-hero h2 {
  font-size: 19px;
  font-weight: 600;
  line-height: 1.4;
  color: #333;
}

.dh-meta {
  display: flex;
  flex-wrap: wrap;
  gap: 6px 16px;
  margin-top: 14px;
  font-size: 12px;
  color: #999;
}
.dh-meta .dm b { color: #666; font-weight: 500; margin-left: 3px; }

.detail-body {
  padding: 20px 18px 40px;
  background: #fff;
  font-size: 14px;
  line-height: 1.85;
  color: #333;
}
.detail-body p { margin-bottom: 14px; }
.detail-body ul, .detail-body ol { padding-left: 22px; margin-bottom: 14px; }
.detail-body li { margin-bottom: 6px; }
.detail-body b, .detail-body strong { font-weight: 600; }

.loading-area {
  flex: 1;
  display: flex;
  align-items: center;
  justify-content: center;
  padding-top: 100px;
}

.detail-foot {
  padding: 14px 18px;
  border-top: 1px solid #F2F3F5;
  display: flex;
  gap: 10px;
  background: #fff;
  flex-shrink: 0;
}
.foot-btn {
  flex: 1;
  height: 40px;
}
.primary-btn {
  background: #F07C4F;
  color: #fff;
  border-color: #F07C4F;
}
.primary-btn:disabled {
  opacity: .5;
}
</style>
