<template>
  <el-card shadow="never">
    <div class="toolbar">
      <el-input v-model="query.name" placeholder="姓名" clearable style="width: 180px" @keyup.enter="load" />
      <el-select v-model="query.status" placeholder="账号状态" clearable style="width: 140px">
        <el-option label="正常" :value="1" />
        <el-option label="禁用" :value="0" />
      </el-select>
      <el-button type="primary" @click="load">查询</el-button>
      <div class="spacer" />
      <el-button type="primary" plain @click="openCreate">新增员工</el-button>
    </div>

    <el-table :data="list" v-loading="loading">
      <el-table-column prop="username" label="用户名" width="140" />
      <el-table-column prop="name" label="姓名" width="120" />
      <el-table-column prop="phone" label="手机号" width="140" />
      <el-table-column label="类型" width="100">
        <template #default="{ row }">{{ row.type === 1 ? '员工' : '管理员' }}</template>
      </el-table-column>
      <el-table-column label="岗位" width="130">
        <template #default="{ row }">{{ postName(row.postId) }}</template>
      </el-table-column>
      <el-table-column label="状态" width="110">
        <template #default="{ row }">
          <el-tag :type="row.status === 1 ? 'success' : 'danger'" size="small">{{ row.status === 1 ? '正常' : '禁用' }}</el-tag>
        </template>
      </el-table-column>
      <el-table-column label="操作" width="200">
        <template #default="{ row }">
          <el-button link type="primary" @click="openEdit(row)">编辑</el-button>
          <el-button link :type="row.status === 1 ? 'warning' : 'success'" @click="toggle(row)">{{ row.status === 1 ? '禁用' : '启用' }}</el-button>
          <el-button link type="danger" @click="remove(row)">删除</el-button>
        </template>
      </el-table-column>
    </el-table>

    <el-pagination class="pager" layout="total, prev, pager, next" :total="total" :page-size="query.pageSize"
                   :current-page="query.pageNum" @current-change="(p) => { query.pageNum = p; load() }" />
  </el-card>

  <el-dialog v-model="dialogVisible" :title="form.id ? '编辑员工' : '新增员工'" width="480px">
    <el-form :model="form" label-width="90px">
      <el-form-item label="用户名" required><el-input v-model="form.username" :disabled="!!form.id" /></el-form-item>
      <el-form-item :label="form.id ? '重置密码' : '初始密码'">
        <el-input v-model="form.password" placeholder="留空则默认 123456" show-password />
      </el-form-item>
      <el-form-item label="姓名"><el-input v-model="form.name" /></el-form-item>
      <el-form-item label="手机号"><el-input v-model="form.phone" /></el-form-item>
      <el-form-item label="类型">
        <el-radio-group v-model="form.type">
          <el-radio :value="0">管理员</el-radio>
          <el-radio :value="1">员工</el-radio>
        </el-radio-group>
      </el-form-item>
      <el-form-item label="岗位">
        <el-select v-model="form.postId" clearable style="width: 100%">
          <el-option v-for="p in posts" :key="p.id" :label="p.name" :value="p.id" />
        </el-select>
      </el-form-item>
    </el-form>
    <template #footer>
      <el-button @click="dialogVisible = false">取消</el-button>
      <el-button type="primary" @click="save">保存</el-button>
    </template>
  </el-dialog>
</template>

<script setup>
import { onMounted, reactive, ref } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import { userPage, userSave, userDelete, userStatus, postList } from '../api'

const list = ref([])
const total = ref(0)
const loading = ref(false)
const posts = ref([])
const dialogVisible = ref(false)
const query = reactive({ pageNum: 1, pageSize: 10, name: '', status: null })
const form = reactive({ id: null, username: '', password: '', name: '', phone: '', type: 1, postId: null, status: 1 })

const postName = (id) => posts.value.find((p) => p.id === id)?.name || '-'

const load = async () => {
  loading.value = true
  try {
    const data = await userPage(query)
    list.value = data.records
    total.value = data.total
  } finally {
    loading.value = false
  }
}

const openCreate = () => {
  Object.assign(form, { id: null, username: '', password: '', name: '', phone: '', type: 1, postId: null, status: 1 })
  dialogVisible.value = true
}

const openEdit = (row) => {
  Object.assign(form, { ...row, password: '' })
  dialogVisible.value = true
}

const save = async () => {
  if (!form.username) {
    ElMessage.warning('请填写用户名')
    return
  }
  await userSave(form)
  ElMessage.success('保存成功')
  dialogVisible.value = false
  load()
}

const toggle = async (row) => {
  const next = row.status === 1 ? 0 : 1
  await userStatus(row.id, next)
  row.status = next
  ElMessage.success('操作成功')
}

const remove = async (row) => {
  await ElMessageBox.confirm(`确定删除员工「${row.username}」吗？`, '提示', { type: 'warning' })
  await userDelete(row.id)
  ElMessage.success('删除成功')
  load()
}

onMounted(async () => {
  posts.value = await postList()
  load()
})
</script>

<style scoped>
.toolbar { display: flex; gap: 10px; margin-bottom: 16px; }
.spacer { flex: 1; }
.pager { margin-top: 16px; justify-content: flex-end; }
</style>
