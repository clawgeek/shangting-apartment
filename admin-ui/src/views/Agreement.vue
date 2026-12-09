<template>
  <el-card shadow="never">
    <div class="toolbar">
      <el-input v-model="query.phone" placeholder="承租人手机号" clearable style="width: 200px" @keyup.enter="load" />
      <el-select v-model="query.status" placeholder="租约状态" clearable style="width: 150px">
        <el-option v-for="(t, i) in statusText" :key="i" :label="t" :value="i" />
      </el-select>
      <el-button type="primary" @click="load">查询</el-button>
      <div class="spacer" />
      <el-button type="primary" plain @click="openCreate">新增租约</el-button>
    </div>

    <el-table :data="list" v-loading="loading">
      <el-table-column prop="name" label="承租人" width="110" />
      <el-table-column prop="phone" label="手机号" width="135" />
      <el-table-column label="公寓 / 房间" min-width="210">
        <template #default="{ row }">{{ row.apartmentInfo?.name || '-' }} · {{ row.roomInfo?.roomNumber || '-' }}</template>
      </el-table-column>
      <el-table-column label="租期" width="200">
        <template #default="{ row }">{{ row.leaseStartDate }} ~ {{ row.leaseEndDate }}</template>
      </el-table-column>
      <el-table-column label="租金" width="110">
        <template #default="{ row }">￥{{ row.rent }}</template>
      </el-table-column>
      <el-table-column label="状态" width="100">
        <template #default="{ row }">
          <el-tag :type="tagType(row.status)" size="small">{{ statusText[row.status] }}</el-tag>
        </template>
      </el-table-column>
      <el-table-column label="操作" width="230">
        <template #default="{ row }">
          <el-button link type="primary" @click="detail(row)">详情</el-button>
          <el-button link type="success" :disabled="row.status !== 0" @click="change(row, 1)">签约</el-button>
          <el-button link type="warning" :disabled="row.status !== 1" @click="change(row, 2)">退租</el-button>
          <el-button link type="danger" @click="remove(row)">删除</el-button>
        </template>
      </el-table-column>
    </el-table>

    <el-pagination class="pager" layout="total, prev, pager, next" :total="total" :page-size="query.pageSize"
                   :current-page="query.pageNum" @current-change="(p) => { query.pageNum = p; load() }" />
  </el-card>

  <el-dialog v-model="formVisible" title="新增租约" width="640px" destroy-on-close>
    <el-form :model="form" label-width="100px">
      <el-form-item label="公寓" required>
        <el-select v-model="form.apartmentId" filterable style="width: 100%" @change="onApartmentChange">
          <el-option v-for="a in apartments" :key="a.id" :label="a.name" :value="a.id" />
        </el-select>
      </el-form-item>
      <el-form-item label="房间" required>
        <el-select v-model="form.roomId" style="width: 100%">
          <el-option v-for="r in rooms" :key="r.id" :label="`${r.roomNumber} · ￥${r.rent}`" :value="r.id" />
        </el-select>
      </el-form-item>
      <el-form-item label="承租人姓名" required><el-input v-model="form.name" /></el-form-item>
      <el-form-item label="手机号" required><el-input v-model="form.phone" /></el-form-item>
      <el-form-item label="身份证号"><el-input v-model="form.identificationNumber" /></el-form-item>
      <el-form-item label="租期开始"><el-date-picker v-model="form.leaseStartDate" type="date" value-format="YYYY-MM-DD" style="width: 100%" /></el-form-item>
      <el-form-item label="租期结束"><el-date-picker v-model="form.leaseEndDate" type="date" value-format="YYYY-MM-DD" style="width: 100%" /></el-form-item>
      <el-form-item label="租期">
        <el-select v-model="form.leaseTermId" style="width: 100%">
          <el-option v-for="t in terms" :key="t.id" :label="`${t.monthCount}${t.unit}`" :value="t.id" />
        </el-select>
      </el-form-item>
      <el-form-item label="支付方式">
        <el-select v-model="form.paymentTypeId" style="width: 100%">
          <el-option v-for="p in payments" :key="p.id" :label="p.name" :value="p.id" />
        </el-select>
      </el-form-item>
      <el-form-item label="租金"><el-input-number v-model="form.rent" :min="0" :step="100" style="width: 200px" /></el-form-item>
      <el-form-item label="押金"><el-input-number v-model="form.deposit" :min="0" :step="100" style="width: 200px" /></el-form-item>
      <el-form-item label="备注"><el-input v-model="form.additionalInfo" type="textarea" :rows="2" /></el-form-item>
    </el-form>
    <template #footer>
      <el-button @click="formVisible = false">取消</el-button>
      <el-button type="primary" :loading="saving" @click="save">保存</el-button>
    </template>
  </el-dialog>

  <el-dialog v-model="detailVisible" title="租约详情" width="620px">
    <el-descriptions :column="2" border v-if="current">
      <el-descriptions-item label="承租人">{{ current.name }}</el-descriptions-item>
      <el-descriptions-item label="手机号">{{ current.phone }}</el-descriptions-item>
      <el-descriptions-item label="身份证">{{ current.identificationNumber }}</el-descriptions-item>
      <el-descriptions-item label="状态">{{ statusText[current.status] }}</el-descriptions-item>
      <el-descriptions-item label="公寓">{{ current.apartmentInfo?.name }}</el-descriptions-item>
      <el-descriptions-item label="房间">{{ current.roomInfo?.roomNumber }}</el-descriptions-item>
      <el-descriptions-item label="租期">{{ current.leaseStartDate }} ~ {{ current.leaseEndDate }}</el-descriptions-item>
      <el-descriptions-item label="租期类型">{{ current.leaseTerm?.monthCount }}{{ current.leaseTerm?.unit }}</el-descriptions-item>
      <el-descriptions-item label="支付方式">{{ current.paymentType?.name }}</el-descriptions-item>
      <el-descriptions-item label="租金">￥{{ current.rent }}</el-descriptions-item>
      <el-descriptions-item label="押金">￥{{ current.deposit }}</el-descriptions-item>
      <el-descriptions-item label="来源">{{ current.sourceType === 1 ? '续约' : '新签' }}</el-descriptions-item>
    </el-descriptions>
    <p class="note">{{ current?.additionalInfo || '无备注' }}</p>
  </el-dialog>
</template>

<script setup>
import { onMounted, reactive, ref } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import {
  agreementPage, agreementDetail, agreementSave, agreementStatus, agreementDelete,
  apartmentPage, roomListByApartment, paymentList, termList
} from '../api'

const statusText = ['待签约', '已签约', '已退租', '已到期']
const list = ref([])
const total = ref(0)
const loading = ref(false)
const saving = ref(false)
const formVisible = ref(false)
const detailVisible = ref(false)
const current = ref(null)
const apartments = ref([])
const rooms = ref([])
const payments = ref([])
const terms = ref([])
const query = reactive({ pageNum: 1, pageSize: 10, phone: '', status: null })

const emptyForm = () => ({
  id: null, apartmentId: null, roomId: null, name: '', phone: '', identificationNumber: '',
  leaseStartDate: '', leaseEndDate: '', leaseTermId: null, paymentTypeId: null, rent: 2000, deposit: 2000, additionalInfo: ''
})
const form = reactive(emptyForm())

const tagType = (s) => ['warning', 'success', 'info', 'danger'][s] || 'info'

const load = async () => {
  loading.value = true
  try {
    const data = await agreementPage(query)
    list.value = data.records
    total.value = data.total
  } finally {
    loading.value = false
  }
}

const openCreate = async () => {
  Object.assign(form, emptyForm())
  rooms.value = []
  formVisible.value = true
}

const onApartmentChange = async (apartmentId) => {
  form.roomId = null
  rooms.value = await roomListByApartment(apartmentId)
  const room = rooms.value.find((r) => r.id === form.roomId)
  if (room) form.rent = room.rent
}

const save = async () => {
  if (!form.apartmentId || !form.roomId || !form.name || !form.phone) {
    ElMessage.warning('请完整填写公寓、房间与承租人信息')
    return
  }
  saving.value = true
  try {
    await agreementSave(form)
    ElMessage.success('保存成功')
    formVisible.value = false
    load()
  } finally {
    saving.value = false
  }
}

const change = async (row, status) => {
  await agreementStatus(row.id, status)
  row.status = status
  ElMessage.success('操作成功')
}

const detail = async (row) => {
  current.value = await agreementDetail(row.id)
  detailVisible.value = true
}

const remove = async (row) => {
  await ElMessageBox.confirm('确定删除该租约吗？', '提示', { type: 'warning' })
  await agreementDelete(row.id)
  ElMessage.success('删除成功')
  load()
}

onMounted(async () => {
  const [apt, p, t] = await Promise.all([apartmentPage({ pageNum: 1, pageSize: 100 }), paymentList(), termList()])
  apartments.value = apt.records
  payments.value = p
  terms.value = t
  load()
})
</script>

<style scoped>
.toolbar { display: flex; gap: 10px; margin-bottom: 16px; }
.spacer { flex: 1; }
.pager { margin-top: 16px; justify-content: flex-end; }
.note { color: #64748b; font-size: 13px; margin-top: 12px; }
</style>
