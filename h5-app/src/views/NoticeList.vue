<template>
  <div class="notice-list-page">
    <!-- 导航栏 -->
    <div class="h5-nav">
      <div class="back" @click="goBack">
        <svg viewBox="0 0 24 24" width="18" height="18" fill="#fff">
          <path d="M15.41 7.41L14 6l-6 6 6 6 1.41-1.41L10.83 12z"/>
        </svg>
      </div>
      <div class="title">系统消息</div>
      <div class="nav-r" @click="handleMarkAllRead">全部已读</div>
    </div>

    <!-- Tab 切换 -->
    <div class="h5-tabs">
      <div class="h5-tab" :class="{ active: filter === 'all' }" @click="switchTab('all')">全部</div>
      <div class="h5-tab" :class="{ active: filter === 'unread' }" @click="switchTab('unread')">
        未读<span v-if="unreadCount > 0" class="num">{{ unreadCount > 99 ? '99+' : unreadCount }}</span>
      </div>
    </div>

    <!-- 下拉刷新 + 上拉加载 -->
    <van-pull-refresh v-model="refreshing" @refresh="onRefresh" class="list-wrapper">
      <van-list
        v-model:loading="loading"
        :finished="finished"
        finished-text="没有更多了"
        @load="onLoad"
        class="notice-feed"
      >
        <div v-if="list.length === 0 && !loading" class="nfeed-empty">
          <div class="ei">📭</div>
          <div class="et">{{ filter === 'unread' ? '暂无未读消息' : '暂无系统消息' }}</div>
        </div>
        <div
          v-for="item in list"
          :key="item.noticeId"
          class="ncard"
          :class="{ unread: !item.read, urgent: item.priority === '2', important: item.priority === '1' }"
          @click="goDetail(item.noticeId)"
        >
          <div class="nc-top">
            <span class="nc-type" :class="item.noticeType === '1' ? 'notice' : 'announce'">
              {{ item.noticeType === '1' ? '🔔 通知' : '📢 公告' }}
            </span>
            <span v-if="item.priority !== '0'" class="nc-pri" :class="priorityClass(item.priority)">
              {{ priorityText(item.priority) }}
            </span>
            <span class="nc-time">{{ formatTime(item.createTime) }}</span>
          </div>
          <div class="nc-title">
            <span v-if="!item.read" class="dot"></span>
            {{ item.noticeTitle }}
          </div>
          <div class="nc-desc">{{ stripHtml(item.content) }}</div>
          <div class="nc-foot">
            <span class="nc-from">来源：{{ item.createBy }}</span>
            <span class="nc-go">查看详情 ›</span>
          </div>
        </div>
      </van-list>
    </van-pull-refresh>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import { showToast, showConfirmDialog } from 'vant'
import { getNoticeList, getUnreadCount, markAllRead } from '../api/notice'

const router = useRouter()

const filter = ref('all')
const list = ref([])
const loading = ref(false)
const refreshing = ref(false)
const finished = ref(false)
const pageNum = ref(1)
const unreadCount = ref(0)

const goBack = () => {
  router.push('/my')
}

const goDetail = (id) => {
  router.push(`/notice/${id}`)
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

const formatTime = (time) => {
  if (!time) return ''
  return time.slice(5, 16)
}

const stripHtml = (html) => {
  if (!html) return ''
  const div = document.createElement('div')
  div.innerHTML = html
  const text = div.textContent || ''
  return text.length > 80 ? text.slice(0, 80) + '...' : text
}

const switchTab = (f) => {
  filter.value = f
  pageNum.value = 1
  list.value = []
  finished.value = false
  loading.value = true
  fetchList()
}

const fetchList = async () => {
  try {
    const res = await getNoticeList(filter.value, pageNum.value, 10)
    const rows = res.rows || []
    if (pageNum.value === 1) {
      list.value = rows
    } else {
      list.value = [...list.value, ...rows]
    }
    if (rows.length < 10 || list.value.length >= res.total) {
      finished.value = true
    } else {
      pageNum.value++
    }
  } catch (e) {
    finished.value = true
  } finally {
    loading.value = false
    refreshing.value = false
  }
}

const onLoad = () => {
  fetchList()
}

const onRefresh = () => {
  pageNum.value = 1
  finished.value = false
  fetchList()
  fetchUnreadCount()
}

const fetchUnreadCount = async () => {
  try {
    unreadCount.value = await getUnreadCount()
  } catch (e) {}
}

const handleMarkAllRead = async () => {
  try {
    await showConfirmDialog({ title: '提示', message: '确定将所有消息标记为已读？' })
    await markAllRead()
    showToast('已全部标记为已读')
    pageNum.value = 1
    list.value = []
    finished.value = false
    loading.value = true
    fetchList()
    fetchUnreadCount()
  } catch (e) {
    // 用户取消或请求失败
  }
}

onMounted(() => {
  fetchUnreadCount()
})
</script>

<style scoped>
.notice-list-page {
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
.h5-nav .nav-r {
  margin-left: auto;
  font-size: 13px;
  color: #F07C4F;
  font-weight: 500;
  cursor: pointer;
}

.h5-tabs {
  display: flex;
  background: #fff;
  border-bottom: 1px solid #F2F3F5;
  position: sticky;
  top: 0;
  z-index: 10;
}
.h5-tab {
  flex: 1;
  text-align: center;
  padding: 13px 0;
  font-size: 14px;
  color: #999;
  position: relative;
  cursor: pointer;
  font-weight: 500;
}
.h5-tab.active { color: #F07C4F; font-weight: 600; }
.h5-tab.active:after {
  content: "";
  position: absolute;
  bottom: 0;
  left: 50%;
  transform: translateX(-50%);
  width: 28px;
  height: 3px;
  border-radius: 2px;
  background: #F07C4F;
}
.h5-tab .num {
  display: inline-block;
  min-width: 16px;
  height: 16px;
  padding: 0 4px;
  border-radius: 8px;
  background: #EF4444;
  color: #fff;
  font-size: 10px;
  margin-left: 3px;
  line-height: 16px;
  vertical-align: 1px;
}

.list-wrapper {
  flex: 1;
  overflow-y: auto;
}

.notice-feed {
  padding: 12px 14px 20px;
}

.nfeed-empty {
  text-align: center;
  padding: 80px 20px;
  color: #999;
}
.nfeed-empty .ei { font-size: 48px; margin-bottom: 14px; opacity: .4; }
.nfeed-empty .et { font-size: 14px; }

.ncard {
  background: #fff;
  border-radius: 14px;
  padding: 15px;
  margin-bottom: 12px;
  cursor: pointer;
  transition: transform .15s;
  position: relative;
  overflow: hidden;
  box-shadow: 0 2px 10px rgba(0,0,0,.04);
}
.ncard:active { transform: scale(.99); }

.ncard.unread::before {
  content: "";
  position: absolute;
  left: 0;
  top: 12px;
  bottom: 12px;
  width: 3px;
  border-radius: 0 2px 2px 0;
  background: #F07C4F;
}
.ncard.urgent::before { background: #EF4444; }
.ncard.important::before { background: #F59E0B; }

.nc-top { display: flex; align-items: center; gap: 8px; margin-bottom: 8px; }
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
.nc-time { margin-left: auto; font-size: 11px; color: #999; }

.nc-title {
  font-size: 15px;
  font-weight: 600;
  color: #333;
  margin-bottom: 6px;
  display: flex;
  align-items: center;
  gap: 6px;
}
.nc-title .dot {
  width: 7px;
  height: 7px;
  border-radius: 50%;
  background: #EF4444;
  flex-shrink: 0;
}

.nc-desc {
  font-size: 13px;
  color: #666;
  line-height: 1.6;
  display: -webkit-box;
  -webkit-line-clamp: 2;
  -webkit-box-orient: vertical;
  overflow: hidden;
}

.nc-foot { display: flex; align-items: center; justify-content: space-between; margin-top: 10px; }
.nc-from { font-size: 11px; color: #999; }
.nc-go { font-size: 12px; color: #F07C4F; font-weight: 500; }
</style>
