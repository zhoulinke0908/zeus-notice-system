# 宙斯平台 系统通知模块 接口契约

> 前后端共同基准。后端按此实现，PC前端/H5前端按此调用。

## 统一响应格式

```json
{ "code": 200, "msg": "操作成功", "data": {} }
```
- `code=200` 成功，其他失败
- 分页响应 data: `{ rows: [], total: 0 }`

## 字段字典

| 字段 | 说明 | 取值 |
|------|------|------|
| noticeType | 通知类型 | `1`=通知, `2`=公告 |
| priority | 优先级 | `0`=普通, `1`=重要, `2`=紧急 |
| targetType | 接收对象 | `0`=全体, `1`=VIP, `2`=新用户 |
| status | 发布状态 | `0`=关闭, `1`=正常 |

---

## 一、PC 后台 API（前缀 `/system/notice`）

### 1. 通知列表（分页）
`GET /system/notice/list`
- 参数: `title`(模糊), `noticeType`, `status`, `pageNum`(默认1), `pageSize`(默认10)
- 响应 data: `{ rows: [Notice], total: number }`

### 2. 通知详情
`GET /system/notice/{noticeId}`
- 响应 data: `Notice`

### 3. 新增通知
`POST /system/notice`
- body: `{ noticeTitle, noticeType, priority, targetType, status, content }`
- 响应 data: null

### 4. 修改通知
`PUT /system/notice`
- body: `{ noticeId, noticeTitle, noticeType, priority, targetType, status, content }`

### 5. 删除通知
`DELETE /system/notice/{noticeIds}`
- 路径参数: 逗号分隔的ID

### 6. 切换发布状态
`PUT /system/notice/status/{noticeId}/{status}`

### 7. 已读名单
`GET /system/notice/readers/{noticeId}`
- 响应 data: `[{ userId, userName, deptName, readTime }]`

### 8. 未读名单
`GET /system/notice/unread/{noticeId}`
- 响应 data: `[{ userId, userName, deptName }]`

---

## 二、H5 端 API（前缀 `/app/notice`）

### 1. 通知列表
`GET /app/notice/list`
- 参数: `filter`(`all`=全部 / `unread`=未读), `pageNum`, `pageSize`
- 响应 data: `{ rows: [Notice], total: number }`
- Notice 额外字段: `read`(boolean 当前用户是否已读)

### 2. 通知详情（自动标记已读）
`GET /app/notice/{noticeId}`
- 响应 data: `Notice`（含 read=true）

### 3. 未读数量
`GET /app/notice/unread/count`
- 响应 data: `number`

### 4. 标记已读
`PUT /app/notice/read/{noticeId}`

### 5. 全部已读
`PUT /app/notice/read-all`

---

## Notice 对象结构

```json
{
  "noticeId": 1,
  "noticeTitle": "系统升级维护通知",
  "noticeType": "1",
  "priority": "2",
  "targetType": "0",
  "status": "1",
  "content": "<p>富文本HTML</p>",
  "createBy": "admin",
  "createTime": "2026-07-20 10:30:00",
  "read": false
}
```
