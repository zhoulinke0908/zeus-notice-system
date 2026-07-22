<template>
  <el-dialog
    :model-value="visible"
    title="通知详情"
    width="680px"
    @close="handleClose"
  >
    <div v-loading="detailLoading">
      <!-- 标题与标签 -->
      <div class="detail-title">{{ detail.noticeTitle }}</div>
      <div class="detail-meta">
        <div class="meta-item">类型：<b>
          <el-tag v-if="detail.noticeType === '1'" effect="light" size="small" style="background: #DBEAFE; color: #1D4ED8; border-color: #DBEAFE;">通知</el-tag>
          <el-tag v-else effect="light" size="small" style="background: #FEF3C7; color: #B45309; border-color: #FEF3C7;">公告</el-tag>
        </b></div>
        <div class="meta-item">优先级：<b>
          <el-tag v-if="detail.priority === '0'" effect="light" size="small" style="background: #F1F5F9; color: #64748B; border-color: #F1F5F9;">普通</el-tag>
          <el-tag v-else-if="detail.priority === '1'" effect="light" size="small" style="background: #FEF3C7; color: #B45309; border-color: #FEF3C7;">重要</el-tag>
          <el-tag v-else-if="detail.priority === '2'" effect="light" size="small" style="background: #FEE2E2; color: #DC2626; border-color: #FEE2E2;">紧急</el-tag>
        </b></div>
        <div class="meta-item">状态：<b>
          <span v-if="detail.status === '1'" style="color: #10B981">正常</span>
          <span v-else style="color: #94A3B8">关闭</span>
        </b></div>
        <div class="meta-item">创建人：<b>{{ detail.createBy }}</b></div>
        <div class="meta-item">创建时间：<b>{{ detail.createTime }}</b></div>
        <div class="meta-item">接收对象：<b>{{ targetLabel(detail.targetType) }}</b></div>
      </div>

      <!-- 富文本正文 -->
      <div class="detail-content" v-html="detail.content"></div>

      <!-- 阅读情况 -->
      <div class="read-section">
        <div class="read-section-title">阅读情况</div>
        <el-tabs v-model="readTab" @tab-change="handleTabChange">
          <el-tab-pane name="read">
            <template #label>
              已读 <span class="tab-count">{{ readList.length }}</span>
            </template>
          </el-tab-pane>
          <el-tab-pane name="unread">
            <template #label>
              未读 <span class="tab-count">{{ unreadList.length }}</span>
            </template>
          </el-tab-pane>
        </el-tabs>

        <!-- 已读名单 -->
        <div v-if="readTab === 'read'" class="read-list">
          <div v-if="!readList.length" class="empty-hint">暂无已读人员</div>
          <div v-for="user in readList" :key="user.userId" class="read-user read">
            <div class="ru-avatar">{{ user.userName?.charAt(0) || '?' }}</div>
            <div class="ru-info">
              <div class="ru-name">{{ user.userName }}</div>
              <div class="ru-dept">{{ user.deptName }}</div>
            </div>
            <div class="ru-time">{{ user.readTime }}</div>
          </div>
        </div>

        <!-- 未读名单 -->
        <div v-if="readTab === 'unread'" class="read-list">
          <div v-if="!unreadList.length" class="empty-hint">暂无未读人员</div>
          <div v-for="user in unreadList" :key="user.userId" class="read-user">
            <div class="ru-avatar unread-avatar">{{ user.userName?.charAt(0) || '?' }}</div>
            <div class="ru-info">
              <div class="ru-name">{{ user.userName }}</div>
              <div class="ru-dept">{{ user.deptName }}</div>
            </div>
            <span class="ru-status">未读</span>
          </div>
        </div>
      </div>
    </div>

    <template #footer>
      <el-button @click="handleClose">关 闭</el-button>
    </template>
  </el-dialog>
</template>

<script setup>
import { ref, watch } from 'vue'
import { getNotice, getReaders, getUnread } from '../../../api/notice'

const props = defineProps({
  visible: Boolean,
  noticeId: [Number, String, undefined]
})

const emit = defineEmits(['update:visible'])

const detailLoading = ref(false)
const detail = ref({})
const readList = ref([])
const unreadList = ref([])
const readTab = ref('read')

const targetMap = { '0': '全体用户', '1': 'VIP用户', '2': '新注册用户' }
function targetLabel(type) {
  return targetMap[type] || '全体用户'
}

// 打开时加载
watch(() => props.visible, async (val) => {
  if (!val) return
  readTab.value = 'read'
  detailLoading.value = true
  try {
    const data = await getNotice(props.noticeId)
    detail.value = data || {}
    // 同时加载已读和未读名单
    const readers = await getReaders(props.noticeId).catch(() => [])
    const unread = await getUnread(props.noticeId).catch(() => [])
    readList.value = readers || []
    unreadList.value = unread || []
  } catch (e) {
    // request.js 已报错
  }
  detailLoading.value = false
})

function handleTabChange() {
  // 已读/未读名单在打开时已同时加载，无需再请求
}

function handleClose() {
  emit('update:visible', false)
}
</script>

<style scoped>
.detail-title {
  font-size: 18px;
  font-weight: 600;
  margin-bottom: 6px;
}

.detail-meta {
  display: flex;
  flex-wrap: wrap;
  gap: 10px 24px;
  padding: 14px 16px;
  background: #F8FAFC;
  border-radius: 8px;
  margin-bottom: 18px;
}

.meta-item {
  font-size: 13px;
  color: #64748B;
}

.meta-item b {
  color: #1E293B;
  font-weight: 600;
  margin-left: 4px;
}

.detail-content {
  font-size: 14px;
  line-height: 1.85;
  color: #1E293B;
  min-height: 120px;
}

.detail-content p {
  margin-bottom: 10px;
}

.detail-content ul,
.detail-content ol {
  padding-left: 22px;
  margin-bottom: 10px;
}

.read-section {
  margin-top: 24px;
  border-top: 1px solid #E2E8F0;
  padding-top: 18px;
}

.read-section-title {
  font-size: 15px;
  font-weight: 600;
  margin-bottom: 14px;
}

.tab-count {
  font-size: 12px;
  background: #F2F3F5;
  color: #64748B;
  padding: 1px 7px;
  border-radius: 10px;
  margin-left: 4px;
}

.read-list {
  display: flex;
  flex-direction: column;
  gap: 10px;
}

.read-user {
  display: flex;
  align-items: center;
  gap: 12px;
  padding: 10px 12px;
  background: #F8FAFC;
  border-radius: 8px;
}

.ru-avatar {
  width: 36px;
  height: 36px;
  border-radius: 50%;
  background: #4364E8;
  color: #fff;
  display: flex;
  align-items: center;
  justify-content: center;
  font-size: 13px;
  font-weight: 600;
  flex-shrink: 0;
}

.unread-avatar {
  background: #94A3B8;
}

.ru-info {
  flex: 1;
}

.ru-name {
  font-size: 14px;
  font-weight: 500;
  color: #1E293B;
}

.ru-dept {
  font-size: 12px;
  color: #64748B;
  margin-top: 1px;
}

.ru-time {
  font-size: 12px;
  color: #64748B;
}

.ru-status {
  font-size: 12px;
  color: #64748B;
  background: #F2F3F5;
  padding: 2px 8px;
  border-radius: 10px;
}

.read-user.read .ru-status {
  color: #10B981;
  background: #F0FDF4;
}

.empty-hint {
  text-align: center;
  padding: 18px 0;
  font-size: 13px;
  color: #94A3B8;
}
</style>
