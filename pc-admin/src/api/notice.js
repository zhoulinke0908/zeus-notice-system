import request from '../utils/request'

// 通知列表（分页）
export function listNotice(params) {
  return request({ url: '/system/notice/list', method: 'get', params })
}

// 通知详情
export function getNotice(noticeId) {
  return request({ url: `/system/notice/${noticeId}`, method: 'get' })
}

// 新增通知
export function addNotice(data) {
  return request({ url: '/system/notice', method: 'post', data })
}

// 修改通知
export function updateNotice(data) {
  return request({ url: '/system/notice', method: 'put', data })
}

// 删除通知
export function delNotice(noticeIds) {
  return request({ url: `/system/notice/${noticeIds}`, method: 'delete' })
}

// 切换发布状态
export function changeStatus(noticeId, status) {
  return request({ url: `/system/notice/status/${noticeId}/${status}`, method: 'put' })
}

// 已读名单
export function getReaders(noticeId) {
  return request({ url: `/system/notice/readers/${noticeId}`, method: 'get' })
}

// 未读名单
export function getUnread(noticeId) {
  return request({ url: `/system/notice/unread/${noticeId}`, method: 'get' })
}
