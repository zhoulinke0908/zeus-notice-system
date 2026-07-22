# 宙斯平台 · 系统通知模块

完整的系统通知前后端项目：PC 后台通知管理 + H5 移动端通知展示，两端数据联动。

## 技术栈

| 端 | 技术 |
|----|------|
| 后端 | Spring Boot 2.7 + MyBatis + MySQL 8.0 |
| PC 后台 | Vue 3 + Element Plus + Vite |
| H5 移动端 | Vue 3 + Vant 4 + Vite |

## 目录结构

```
zeus-notice-system/
├── API.md                  # 接口契约（前后端共同基准）
├── README.md
├── backend/                # Spring Boot 后端
│   ├── pom.xml
│   ├── sql/notice.sql      # 建表+测试数据
│   └── src/main/...
├── pc-admin/               # PC 后台前端
│   ├── package.json
│   ├── vite.config.js
│   └── src/...
└── h5-app/                 # H5 移动端前端
    ├── package.json
    ├── vite.config.js
    └── src/...
```

## 快速开始

### 1. 准备数据库

```bash
mysql -u root -p < backend/sql/notice.sql
```
> 默认数据库名 `rcc_notice`，可在 `application.yml` 修改。SQL 脚本含建表 + 8 名测试用户 + 6 条通知 + 阅读记录。

### 2. 启动后端

```bash
cd backend
mvn spring-boot:run
```
后端启动在 `http://localhost:8080`。

### 3. 启动 PC 后台

```bash
cd pc-admin
npm install
npm run dev
```
PC 后台启动在 `http://localhost:5173`，访问 `/notice` 查看通知管理。

### 4. 启动 H5 移动端

```bash
cd h5-app
npm install
npm run dev
```
H5 启动在 `http://localhost:5174`，访问 `/my` 查看我的页面，点击底部「系统消息」进入通知。

## 功能说明

### PC 后台（/notice）
- 通知列表：标题/类型/状态搜索、分页表格、发布状态开关
- 新增/编辑：标题、类型、优先级、接收对象、状态、富文本编辑器
- 通知详情：完整内容 + **已读名单 / 未读名单**（Tab 切换，头像/姓名/部门/阅读时间）
- 删除：单条/批量，二次确认

### H5 移动端
- 我的页：用户信息、功能入口、**系统消息**（带未读红点角标）
- 通知列表：全部/未读 Tab、下拉刷新、上拉加载、卡片式展示
- 通知详情：富文本正文、自动标记已读、手动标记已读
- 底部 TabBar 固定悬浮（首页/客户管理/拓客空间/产品管理/我的）

## 接口概览

详见 [API.md](./API.md)

**PC 后台** `/system/notice`
| 方法 | 路径 | 说明 |
|------|------|------|
| GET | /list | 分页列表 |
| GET | /{id} | 详情 |
| POST | / | 新增 |
| PUT | / | 修改 |
| DELETE | /{ids} | 删除 |
| PUT | /status/{id}/{status} | 切换状态 |
| GET | /readers/{id} | 已读名单 |
| GET | /unread/{id} | 未读名单 |

**H5 端** `/app/notice`
| 方法 | 路径 | 说明 |
|------|------|------|
| GET | /list | 列表(全部/未读) |
| GET | /{id} | 详情(自动已读) |
| GET | /unread/count | 未读数 |
| PUT | /read/{id} | 标记已读 |
| PUT | /read-all | 全部已读 |
