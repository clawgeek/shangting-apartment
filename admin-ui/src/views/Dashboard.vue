<template>
  <div>
    <div class="cards">
      <div class="card blue">
        <div class="label">公寓总数</div>
        <div class="value">{{ stats.apartment }}</div>
        <div class="sub">已发布 {{ stats.apartmentRelease }} 套</div>
      </div>
      <div class="card purple">
        <div class="label">房间总数</div>
        <div class="value">{{ stats.room }}</div>
        <div class="sub">已发布 {{ stats.roomRelease }} 间</div>
      </div>
      <div class="card orange">
        <div class="label">待处理预约</div>
        <div class="value">{{ stats.appointment }}</div>
        <div class="sub">共 {{ stats.appointmentTotal }} 条预约</div>
      </div>
      <div class="card green">
        <div class="label">在租租约</div>
        <div class="value">{{ stats.agreement }}</div>
        <div class="sub">共 {{ stats.agreementTotal }} 份租约</div>
      </div>
    </div>

    <el-card class="recent" shadow="never">
      <template #header>
        <div class="card-header">
          <span>最新看房预约</span>
          <el-link type="primary" @click="$router.push('/appointment')">全部预约</el-link>
        </div>
      </template>
      <el-table :data="appointments" size="small">
        <el-table-column prop="name" label="客户" width="110" />
        <el-table-column prop="phone" label="手机号" width="140" />
        <el-table-column label="预约公寓">
          <template #default="{ row }">{{ row.apartmentInfo?.name || '-' }}</template>
        </el-table-column>
        <el-table-column prop="appointmentTime" label="预约时间" width="180" />
        <el-table-column label="状态" width="100">
          <template #default="{ row }">
            <el-tag :type="statusType(row.appointmentStatus)" size="small">{{ statusText(row.appointmentStatus) }}</el-tag>
          </template>
        </el-table-column>
      </el-table>
    </el-card>
  </div>
</template>

<script setup>
import { onMounted, reactive, ref } from 'vue'
import { apartmentPage, roomPage, appointmentPage, agreementPage } from '../api'

const stats = reactive({ apartment: 0, apartmentRelease: 0, room: 0, roomRelease: 0, appointment: 0, appointmentTotal: 0, agreement: 0, agreementTotal: 0 })
const appointments = ref([])

const statusText = (s) => ['待处理', '已确认', '已取消', '已完成'][s] || '未知'
const statusType = (s) => ['warning', 'success', 'info', 'success'][s] || 'info'

onMounted(async () => {
  const [ap, room, appt, agr, apptPending, agrSigned] = await Promise.all([
    apartmentPage({ pageNum: 1, pageSize: 100 }),
    roomPage({ pageNum: 1, pageSize: 100 }),
    appointmentPage({ pageNum: 1, pageSize: 5 }),
    agreementPage({ pageNum: 1, pageSize: 100 }),
    appointmentPage({ pageNum: 1, pageSize: 100, status: 0 }),
    agreementPage({ pageNum: 1, pageSize: 100, status: 1 })
  ])
  stats.apartment = ap.total
  stats.apartmentRelease = ap.records.filter((item) => item.isRelease === 1).length
  stats.room = room.total
  stats.roomRelease = room.records.filter((item) => item.isRelease === 1).length
  stats.appointmentTotal = appt.total
  stats.appointment = apptPending.total
  stats.agreementTotal = agr.total
  stats.agreement = agrSigned.total
  appointments.value = appt.records
})
</script>

<style scoped>
.cards { display: grid; grid-template-columns: repeat(4, 1fr); gap: 16px; }
.card { border-radius: 14px; padding: 20px; color: #fff; }
.card.blue { background: linear-gradient(135deg, #3b82f6, #2563eb); }
.card.purple { background: linear-gradient(135deg, #8b5cf6, #6d28d9); }
.card.orange { background: linear-gradient(135deg, #fb923c, #ea580c); }
.card.green { background: linear-gradient(135deg, #34d399, #059669); }
.label { font-size: 13px; opacity: .9; }
.value { font-size: 32px; font-weight: 700; margin: 6px 0; }
.sub { font-size: 12px; opacity: .85; }
.recent { margin-top: 18px; border-radius: 14px; }
.card-header { display: flex; justify-content: space-between; align-items: center; }
</style>
