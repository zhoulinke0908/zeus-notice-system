import request from '../utils/request'

// 通知列表
export function getNoticeList(filter = 'all', pageNum = 1, pageSize = 10) {
  return request.get('/app/notice/list', { params: { filter, pageNum, pageSize } })
}

// 通知详情（自动标记已读）
export function getNoticeDetail(noticeId) {
  return request.get(`/app/notice/${noticeId}`)
}

// 未读数量
export function getUnreadCount() {
  return request.get('/app/notice/unread/count')
}

// 标记已读
export function markNoticeRead(noticeId) {
  return request.put(`/app/notice/read/${noticeId}`)
}

// 全部已读
export function markAllRead() {
  return request.put('/app/notice/read-all')
}
