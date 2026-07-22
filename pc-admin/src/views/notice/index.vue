<template>
  <div class="admin-layout">
    <!-- 侧边栏 -->
    <aside class="sidebar">
      <div class="menu-group">系统管理</div>
      <div class="menu-item"><span class="icon">👤</span> 用户管理</div>
      <div class="menu-item"><span class="icon">🎭</span> 角色管理</div>
      <div class="menu-item"><span class="icon">📋</span> 菜单管理</div>
      <div class="menu-item"><span class="icon">🔑</span> 部门管理</div>
      <div class="menu-item"><span class="icon">🗼</span> 岗位管理</div>
      <div class="menu-item active"><span class="icon">📢</span> 通知公告</div>
      <div class="menu-group">系统监控</div>
      <div class="menu-item"><span class="icon">📊</span> 在线用户</div>
      <div class="menu-item"><span class="icon">⏱️</span> 定时任务</div>
      <div class="menu-item"><span class="icon">🗄️</span> 缓存监控</div>
    </aside>

    <!-- 主内容区 -->
    <div class="main-area">
      <header class="top-header">
        <div class="breadcrumb">系统管理 <span class="sep">/</span> <b>通知公告</b></div>
        <div class="right-info">
          <span>admin</span>
          <div class="user-avatar">A</div>
        </div>
      </header>

      <div class="content-area">
        <!-- 搜索栏 -->
        <div class="search-card">
          <el-form :model="queryParams" :inline="true" @submit.prevent>
            <el-form-item label="通知标题">
              <el-input v-model="queryParams.title" placeholder="请输入通知标题" clearable style="width: 200px" @keyup.enter="handleSearch" />
            </el-form-item>
            <el-form-item label="通知类型">
              <el-select v-model="queryParams.noticeType" placeholder="全部" clearable style="width: 160px">
                <el-option label="通知" value="1" />
                <el-option label="公告" value="2" />
              </el-select>
            </el-form-item>
            <el-form-item label="发布状态">
              <el-select v-model="queryParams.status" placeholder="全部" clearable style="width: 160px">
                <el-option label="正常" value="1" />
                <el-option label="关闭" value="0" />
              </el-select>
            </el-form-item>
            <el-form-item>
              <el-button type="primary" @click="handleSearch">搜索</el-button>
              <el-button @click="handleReset">重置</el-button>
            </el-form-item>
          </el-form>
        </div>

        <!-- 表格区 -->
        <div class="table-card">
          <div class="table-toolbar">
            <div class="toolbar-left">
              <el-button type="primary" @click="handleAdd">新增通知</el-button>
              <el-button type="danger" plain :disabled="!selectedIds.length" @click="handleBatchDelete">批量删除</el-button>
            </div>
            <div style="font-size: 13px; color: #64748B;">共 <b style="color: #1E293B">{{ total }}</b> 条</div>
          </div>

          <el-table v-loading="loading" :data="noticeList" @selection-change="handleSelectionChange" stripe>
            <el-table-column type="selection" width="46" />
            <el-table-column label="序号" type="index" width="60" :index="indexMethod" />
            <el-table-column label="通知标题" prop="noticeTitle" min-width="200" show-overflow-tooltip>
              <template #default="{ row }">
                <span style="font-weight: 500">{{ row.noticeTitle }}</span>
              </template>
            </el-table-column>
            <el-table-column label="类型" width="90" align="center">
              <template #default="{ row }">
                <el-tag v-if="row.noticeType === '1'" type="" effect="light" style="background: #DBEAFE; color: #1D4ED8; border-color: #DBEAFE;">
                  通知
                </el-tag>
                <el-tag v-else effect="light" style="background: #FEF3C7; color: #B45309; border-color: #FEF3C7;">
                  公告
                </el-tag>
              </template>
            </el-table-column>
            <el-table-column label="优先级" width="90" align="center">
              <template #default="{ row }">
                <el-tag v-if="row.priority === '0'" effect="light" style="background: #F1F5F9; color: #64748B; border-color: #F1F5F9;">普通</el-tag>
                <el-tag v-else-if="row.priority === '1'" effect="light" style="background: #FEF3C7; color: #B45309; border-color: #FEF3C7;">重要</el-tag>
                <el-tag v-else-if="row.priority === '2'" effect="light" style="background: #FEE2E2; color: #DC2626; border-color: #FEE2E2;">紧急</el-tag>
              </template>
            </el-table-column>
            <el-table-column label="发布状态" width="100" align="center">
              <template #default="{ row }">
                <el-switch
                  v-model="row.statusBool"
                  :active-value="true"
                  :inactive-value="false"
                  active-color="#10B981"
                  inactive-color="#94A3B8"
                  @change="handleStatusChange(row)"
                />
              </template>
            </el-table-column>
            <el-table-column label="创建人" prop="createBy" width="100" />
            <el-table-column label="创建时间" prop="createTime" width="160" />
            <el-table-column label="操作" width="180" align="center">
              <template #default="{ row }">
                <div class="row-actions">
                  <el-button link type="primary" size="small" @click="handleView(row)">查看</el-button>
                  <el-button link type="primary" size="small" @click="handleEdit(row)">修改</el-button>
                  <el-button link type="danger" size="small" @click="handleDelete(row)">删除</el-button>
                </div>
              </template>
            </el-table-column>
          </el-table>

          <div class="pagination-wrap">
            <el-pagination
              v-model:current-page="queryParams.pageNum"
              v-model:page-size="queryParams.pageSize"
              :page-sizes="[10, 20, 50]"
              :total="total"
              layout="total, sizes, prev, pager, next, jumper"
              @size-change="getList"
              @current-change="getList"
            />
          </div>
        </div>

        <!-- 新增/编辑弹窗 -->
        <NoticeForm
          v-model:visible="formVisible"
          :notice-id="formNoticeId"
          @refresh="getList"
        />

        <!-- 详情弹窗 -->
        <NoticeDetail
          v-model:visible="detailVisible"
          :notice-id="detailNoticeId"
        />
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, reactive } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import { listNotice, delNotice, changeStatus } from '../../api/notice'
import NoticeForm from './components/NoticeForm.vue'
import NoticeDetail from './components/NoticeDetail.vue'

const loading = ref(false)
const noticeList = ref([])
const total = ref(0)
const selectedIds = ref([])

const queryParams = reactive({
  pageNum: 1,
  pageSize: 10,
  title: '',
  noticeType: '',
  status: ''
})

const formVisible = ref(false)
const formNoticeId = ref(undefined)
const detailVisible = ref(false)
const detailNoticeId = ref(undefined)

// 序号计算（考虑分页）
function indexMethod(index) {
  return (queryParams.pageNum - 1) * queryParams.pageSize + index + 1
}

// 获取列表
async function getList() {
  loading.value = true
  try {
    const data = await listNotice(queryParams)
    noticeList.value = (data.rows || []).map(item => ({
      ...item,
      statusBool: item.status === '1'
    }))
    total.value = data.total || 0
  } catch (e) {
    // request.js 已报错
  }
  loading.value = false
}

// 搜索
function handleSearch() {
  queryParams.pageNum = 1
  getList()
}

// 重置
function handleReset() {
  queryParams.title = ''
  queryParams.noticeType = ''
  queryParams.status = ''
  queryParams.pageNum = 1
  getList()
}

// 选择行
function handleSelectionChange(selection) {
  selectedIds.value = selection.map(item => item.noticeId)
}

// 切换状态
async function handleStatusChange(row) {
  const newStatus = row.statusBool ? '1' : '0'
  try {
    await changeStatus(row.noticeId, newStatus)
    row.status = newStatus
    ElMessage.success(row.statusBool ? '已发布' : '已关闭')
  } catch (e) {
    row.statusBool = row.status === '1' // 回退
  }
}

// 新增
function handleAdd() {
  formNoticeId.value = undefined
  formVisible.value = true
}

// 编辑
function handleEdit(row) {
  formNoticeId.value = row.noticeId
  formVisible.value = true
}

// 查看
function handleView(row) {
  detailNoticeId.value = row.noticeId
  detailVisible.value = true
}

// 单条删除
async function handleDelete(row) {
  try {
    await ElMessageBox.confirm(`确定删除「${row.noticeTitle}」吗？删除后不可恢复。`, '提示', {
      confirmButtonText: '确定删除',
      cancelButtonText: '取消',
      type: 'warning'
    })
    await delNotice(row.noticeId)
    ElMessage.success('删除成功')
    getList()
  } catch (e) {
    // 用户取消或删除失败
  }
}

// 批量删除
async function handleBatchDelete() {
  try {
    await ElMessageBox.confirm(`确定删除选中的 ${selectedIds.value.length} 条通知吗？删除后不可恢复。`, '提示', {
      confirmButtonText: '确定删除',
      cancelButtonText: '取消',
      type: 'warning'
    })
    await delNotice(selectedIds.value.join(','))
    ElMessage.success('删除成功')
    getList()
  } catch (e) {
    // 用户取消或删除失败
  }
}

// 初始化加载
getList()
</script>

<style scoped>
.search-card {
  background: #fff;
  border-radius: 8px;
  padding: 18px 20px 6px;
  box-shadow: 0 1px 3px rgba(15,23,42,.08), 0 1px 2px rgba(15,23,42,.04);
  margin-bottom: 16px;
}

.table-card {
  background: #fff;
  border-radius: 8px;
  box-shadow: 0 1px 3px rgba(15,23,42,.08), 0 1px 2px rgba(15,23,42,.04);
  overflow: hidden;
}

.table-toolbar {
  display: flex;
  align-items: center;
  justify-content: space-between;
  padding: 14px 20px;
  border-bottom: 1px solid #E2E8F0;
}

.toolbar-left {
  display: flex;
  gap: 8px;
}

.pagination-wrap {
  display: flex;
  justify-content: flex-end;
  padding: 14px 20px;
}

.row-actions {
  display: flex;
  gap: 4px;
}
</style>
