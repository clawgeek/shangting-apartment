<template>
  <el-card shadow="never">
    <div class="toolbar">
      <el-input v-model="query.name" placeholder="客户姓名" clearable style="width: 200px" @keyup.enter="load" />
      <el-select v-model="query.status" placeholder="预约状态" clearable style="width: 160px">
        <el-option v-for="(t, i) in statusText" :key="i" :label="t" :value="i" />
      </el-select>
      <el-button type="primary" @click="load">查询</el-button>
    </div>

    <el-table :data="list" v-loading="loading">
      <el-table-column prop="name" label="客户" width="110" />
      <el-table-column prop="phone" label="手机号" width="140" />
      <el-table-column label="预约公寓" min-width="180">
        <template #default="{ row }">{{ row.apartmentInfo?.name || '-' }}</template>
      </el-table-column>
      <el-table-column prop="appointmentTime" label="预约时间" width="180" />
      <el-table-column prop="additionalInfo" label="备注" min-width="160" show-overflow-tooltip />
      <el-table-column label="状态" width="110">
        <template #default="{ row }">
          <el-tag :type="tagType(row.appointmentStatus)" size="small">{{ statusText[row.appointmentStatus] }}</el-tag>
        </template>
      </el-table-column>
      <el-table-column label="操作" width="200">
        <template #default="{ row }">
          <el-button link type="primary" :disabled="row.appointmentStatus !== 0" @click="change(row, 1)">确认</el-button>
          <el-button link type="success" :disabled="row.appointmentStatus !== 1" @click="change(row, 3)">完成</el-button>
          <el-button link type="danger" :disabled="[2, 3].includes(row.appointmentStatus)" @click="change(row, 2)">取消</el-button>
        </template>
      </el-table-column>
    </el-table>

    <el-pagination class="pager" layout="total, prev, pager, next" :total="total" :page-size="query.pageSize"
                   :current-page="query.pageNum" @current-change="(p) => { query.pageNum = p; load() }" />
  </el-card>
</template>

<script setup>
import { onMounted, reactive, ref } from 'vue'
import { ElMessage } from 'element-plus'
import { appointmentPage, appointmentStatus } from '../api'

const statusText = ['待处理', '已确认', '已取消', '已完成']
const list = ref([])
const total = ref(0)
const loading = ref(false)
const query = reactive({ pageNum: 1, pageSize: 10, name: '', status: null })

const tagType = (s) => ['warning', 'success', 'info', 'success'][s] || 'info'

const load = async () => {
  loading.value = true
  try {
    const data = await appointmentPage(query)
    list.value = data.records
    total.value = data.total
  } finally {
    loading.value = false
  }
}

const change = async (row, status) => {
  await appointmentStatus(row.id, status)
  row.appointmentStatus = status
  ElMessage.success('操作成功')
}

onMounted(load)
</script>

<style scoped>
.toolbar { display: flex; gap: 10px; margin-bottom: 16px; }
.pager { margin-top: 16px; justify-content: flex-end; }
</style>
