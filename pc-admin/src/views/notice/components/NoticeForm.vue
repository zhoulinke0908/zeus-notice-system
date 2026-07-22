<template>
  <el-dialog
    :model-value="visible"
    :title="isEdit ? '编辑通知' : '新增通知'"
    width="680px"
    :close-on-click-modal="false"
    @close="handleClose"
  >
    <el-form ref="formRef" :model="form" :rules="rules" label-width="80px">
      <el-form-item label="通知标题" prop="noticeTitle">
        <el-input v-model="form.noticeTitle" placeholder="请输入通知标题（最多50字）" maxlength="50" />
      </el-form-item>

      <div class="form-row">
        <el-form-item label="通知类型" prop="noticeType" class="form-row-item">
          <el-select v-model="form.noticeType" style="width: 100%">
            <el-option label="通知" value="1" />
            <el-option label="公告" value="2" />
          </el-select>
        </el-form-item>

        <el-form-item label="优先级" prop="priority" class="form-row-item">
          <el-select v-model="form.priority" style="width: 100%">
            <el-option label="普通" value="0" />
            <el-option label="重要" value="1" />
            <el-option label="紧急" value="2" />
          </el-select>
        </el-form-item>
      </div>

      <div class="form-row">
        <el-form-item label="接收对象" class="form-row-item">
          <el-select v-model="form.targetType" style="width: 100%">
            <el-option label="全体用户" value="0" />
            <el-option label="VIP用户" value="1" />
            <el-option label="新注册用户" value="2" />
          </el-select>
        </el-form-item>

        <el-form-item label="发布状态" class="form-row-item">
          <el-radio-group v-model="form.status">
            <el-radio value="1">正常</el-radio>
            <el-radio value="0">关闭</el-radio>
          </el-radio-group>
        </el-form-item>
      </div>

      <el-form-item label="通知内容" prop="content">
        <div class="editor">
          <div class="editor-toolbar">
            <button @click="execCmd('bold')" title="加粗"><b>B</b></button>
            <button @click="execCmd('italic')" title="斜体"><i>I</i></button>
            <button @click="execCmd('underline')" title="下划线"><u>U</u></button>
            <span class="toolbar-sep"></span>
            <button @click="execCmd('insertUnorderedList')" title="无序列表">ul</button>
            <button @click="execCmd('insertOrderedList')" title="有序列表">ol</button>
            <span class="toolbar-sep"></span>
            <button @click="execCmd('justifyLeft')" title="左对齐">L</button>
            <button @click="execCmd('justifyCenter')" title="居中">C</button>
            <span class="toolbar-sep"></span>
            <button @click="execCmd('removeFormat')" title="清除格式">X</button>
          </div>
          <div
            ref="editorRef"
            class="editor-area"
            contenteditable="true"
            :data-ph="'请输入通知内容，支持富文本格式...'"
            @input="handleEditorInput"
          ></div>
        </div>
      </el-form-item>
    </el-form>

    <template #footer>
      <el-button @click="handleClose">取 消</el-button>
      <el-button type="primary" :loading="submitLoading" @click="handleSubmit">确 定</el-button>
    </template>
  </el-dialog>
</template>

<script setup>
import { ref, reactive, computed, watch, nextTick } from 'vue'
import { ElMessage } from 'element-plus'
import { addNotice, updateNotice, getNotice } from '../../../api/notice'

const props = defineProps({
  visible: Boolean,
  noticeId: [Number, String, undefined]
})

const emit = defineEmits(['update:visible', 'refresh'])

const formRef = ref()
const editorRef = ref()
const submitLoading = ref(false)

const isEdit = computed(() => !!props.noticeId)

const form = reactive({
  noticeTitle: '',
  noticeType: '1',
  priority: '0',
  targetType: '0',
  status: '1',
  content: ''
})

const rules = {
  noticeTitle: [{ required: true, message: '请输入通知标题', trigger: 'blur' }],
  noticeType: [{ required: true, message: '请选择通知类型', trigger: 'change' }],
  priority: [{ required: true, message: '请选择优先级', trigger: 'change' }],
  content: [{ required: true, message: '请输入通知内容', trigger: 'blur' }]
}

// 编辑时加载详情
watch(() => props.visible, async (val) => {
  if (!val) return
  // 重置表单
  form.noticeTitle = ''
  form.noticeType = '1'
  form.priority = '0'
  form.targetType = '0'
  form.status = '1'
  form.content = ''

  if (isEdit.value) {
    try {
      const data = await getNotice(props.noticeId)
      form.noticeTitle = data.noticeTitle || ''
      form.noticeType = data.noticeType || '1'
      form.priority = data.priority || '0'
      form.targetType = data.targetType || '0'
      form.status = data.status || '1'
      form.content = data.content || ''
    } catch (e) {
      // request.js 已报错
    }
  }

  await nextTick()
  if (editorRef.value) {
    editorRef.value.innerHTML = form.content
  }
  formRef.value?.clearValidate()
})

// 编辑器输入同步
function handleEditorInput() {
  form.content = editorRef.value?.innerHTML || ''
}

// 富文本命令
function execCmd(cmd) {
  document.execCommand(cmd, false, null)
  editorRef.value?.focus()
  handleEditorInput()
}

// 提交
async function handleSubmit() {
  // 同步编辑器内容
  handleEditorInput()

  const valid = await formRef.value?.validate().catch(() => false)
  if (!valid) return

  submitLoading.value = true
  try {
    if (isEdit.value) {
      await updateNotice({
        noticeId: props.noticeId,
        ...form
      })
      ElMessage.success('修改成功')
    } else {
      await addNotice(form)
      ElMessage.success('新增成功')
    }
    emit('refresh')
    handleClose()
  } catch (e) {
    // request.js 已报错
  }
  submitLoading.value = false
}

// 关闭
function handleClose() {
  emit('update:visible', false)
}
</script>

<style scoped>
.form-row {
  display: flex;
  gap: 16px;
}

.form-row-item {
  flex: 1;
}

.editor {
  border: 1px solid #E2E8F0;
  border-radius: 6px;
  overflow: hidden;
  transition: 0.15s;
}

.editor:focus-within {
  border-color: #4364E8;
  box-shadow: 0 0 0 3px #EEF2FE;
}

.editor-toolbar {
  display: flex;
  align-items: center;
  gap: 2px;
  padding: 6px 8px;
  border-bottom: 1px solid #E2E8F0;
  background: #F8FAFC;
  flex-wrap: wrap;
}

.editor-toolbar button {
  width: 30px;
  height: 30px;
  border-radius: 5px;
  font-size: 14px;
  color: #64748B;
  background: transparent;
  border: none;
  cursor: pointer;
  transition: 0.12s;
  display: flex;
  align-items: center;
  justify-content: center;
}

.editor-toolbar button:hover {
  background: #E2E8F0;
  color: #1E293B;
}

.toolbar-sep {
  width: 1px;
  height: 18px;
  background: #E2E8F0;
  margin: 0 4px;
}

.editor-area {
  min-height: 160px;
  max-height: 280px;
  overflow: auto;
  padding: 12px 14px;
  font-size: 14px;
  line-height: 1.7;
  color: #1E293B;
  outline: none;
}

.editor-area:empty:before {
  content: attr(data-ph);
  color: #94A3B8;
}

.editor-area ul,
.editor-area ol {
  padding-left: 22px;
}

.editor-area b,
.editor-area strong {
  font-weight: 700;
}
</style>
