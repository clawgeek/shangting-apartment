<template>
  <el-card shadow="never">
    <div class="toolbar">
      <el-input v-model="query.roomNumber" placeholder="房间号" clearable style="width: 180px" @keyup.enter="load" />
      <el-select v-model="query.apartmentId" placeholder="所属公寓" clearable filterable style="width: 220px">
        <el-option v-for="a in apartments" :key="a.id" :label="a.name" :value="a.id" />
      </el-select>
      <el-select v-model="query.isRelease" placeholder="发布状态" clearable style="width: 130px">
        <el-option label="已发布" :value="1" />
        <el-option label="未发布" :value="0" />
      </el-select>
      <el-button type="primary" @click="load">查询</el-button>
      <div class="spacer" />
      <el-button type="primary" plain @click="openCreate">新增房间</el-button>
    </div>

    <el-table :data="list" v-loading="loading">
      <el-table-column prop="roomNumber" label="房间号" width="140" />
      <el-table-column label="所属公寓" min-width="200">
        <template #default="{ row }">{{ apartmentName(row.apartmentId) }}</template>
      </el-table-column>
      <el-table-column label="租金" width="140">
        <template #default="{ row }">￥{{ row.rent }} / 月</template>
      </el-table-column>
      <el-table-column label="发布" width="120">
        <template #default="{ row }">
          <el-switch v-model="row.isRelease" :active-value="1" :inactive-value="0" @change="(v) => changeRelease(row, v)" />
        </template>
      </el-table-column>
      <el-table-column label="操作" width="160">
        <template #default="{ row }">
          <el-button link type="primary" @click="openEdit(row)">编辑</el-button>
          <el-button link type="danger" @click="remove(row)">删除</el-button>
        </template>
      </el-table-column>
    </el-table>

    <el-pagination class="pager" layout="total, prev, pager, next" :total="total" :page-size="query.pageSize"
                   :current-page="query.pageNum" @current-change="onPageChange" />
  </el-card>

  <el-dialog v-model="dialogVisible" :title="form.id ? '编辑房间' : '新增房间'" width="760px" destroy-on-close>
    <el-form :model="form" label-width="96px">
      <el-form-item label="房间号" required><el-input v-model="form.roomNumber" placeholder="例如：A-101" /></el-form-item>
      <el-form-item label="所属公寓" required>
        <el-select v-model="form.apartmentId" filterable placeholder="选择公寓" style="width: 100%">
          <el-option v-for="a in apartments" :key="a.id" :label="a.name" :value="a.id" />
        </el-select>
      </el-form-item>
      <el-form-item label="租金（元/月）" required>
        <el-input-number v-model="form.rent" :min="0" :step="100" controls-position="right" style="width: 200px" />
      </el-form-item>
      <el-form-item label="是否发布"><el-switch v-model="form.isRelease" :active-value="1" :inactive-value="0" /></el-form-item>
      <el-form-item label="房间图片">
        <div class="images">
          <div class="img-item" v-for="(g, i) in form.graphVoList" :key="i">
            <img :src="g.url" />
            <span class="del" @click="form.graphVoList.splice(i, 1)">×</span>
          </div>
          <el-upload :show-file-list="false" :http-request="uploadImage" accept="image/*">
            <div class="img-add">+</div>
          </el-upload>
        </div>
      </el-form-item>
      <el-form-item v-for="key in attrKeys" :key="key.id" :label="key.name">
        <el-checkbox-group v-model="attrSelected[key.id]">
          <el-checkbox v-for="v in attrValues[key.id] || []" :key="v.id" :label="v.id">{{ v.name }}</el-checkbox>
        </el-checkbox-group>
      </el-form-item>
      <el-form-item label="房间配套">
        <el-checkbox-group v-model="form.facilityIds">
          <el-checkbox v-for="f in facilities" :key="f.id" :label="f.id">{{ f.name }}</el-checkbox>
        </el-checkbox-group>
      </el-form-item>
      <el-form-item label="房间标签">
        <el-checkbox-group v-model="form.labelIds">
          <el-checkbox v-for="l in labels" :key="l.id" :label="l.id">{{ l.name }}</el-checkbox>
        </el-checkbox-group>
      </el-form-item>
      <el-form-item label="支付方式">
        <el-checkbox-group v-model="form.paymentTypeIds">
          <el-checkbox v-for="p in payments" :key="p.id" :label="p.id">{{ p.name }}</el-checkbox>
        </el-checkbox-group>
      </el-form-item>
      <el-form-item label="可选租期">
        <el-checkbox-group v-model="form.leaseTermIds">
          <el-checkbox v-for="t in terms" :key="t.id" :label="t.id">{{ t.monthCount }}{{ t.unit }}</el-checkbox>
        </el-checkbox-group>
      </el-form-item>
    </el-form>
    <template #footer>
      <el-button @click="dialogVisible = false">取消</el-button>
      <el-button type="primary" :loading="saving" @click="save">保存</el-button>
    </template>
  </el-dialog>
</template>

<script setup>
import { onMounted, reactive, ref } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import {
  roomPage, roomDetail, roomSave, roomDelete, roomRelease, apartmentPage,
  facilityList, labelList, paymentList, termList, attrKeyList, attrValueList, uploadFile
} from '../../api'

const list = ref([])
const total = ref(0)
const loading = ref(false)
const saving = ref(false)
const dialogVisible = ref(false)
const apartments = ref([])
const facilities = ref([])
const labels = ref([])
const payments = ref([])
const terms = ref([])
const attrKeys = ref([])
const attrValues = reactive({})
const attrSelected = reactive({})

const query = reactive({ pageNum: 1, pageSize: 10, roomNumber: '', apartmentId: null, isRelease: null })

const emptyForm = () => ({
  id: null, roomNumber: '', rent: 2000, apartmentId: null, isRelease: 0,
  graphVoList: [], facilityIds: [], labelIds: [], paymentTypeIds: [], leaseTermIds: []
})
const form = reactive(emptyForm())

const apartmentName = (id) => apartments.value.find((a) => a.id === id)?.name || '-'

const load = async () => {
  loading.value = true
  try {
    const data = await roomPage(query)
    list.value = data.records
    total.value = data.total
  } finally {
    loading.value = false
  }
}

const onPageChange = (page) => {
  query.pageNum = page
  load()
}

const loadMeta = async () => {
  const [apt, f, l, p, t, keys] = await Promise.all([
    apartmentPage({ pageNum: 1, pageSize: 100 }), facilityList(1), labelList(1), paymentList(), termList(), attrKeyList()
  ])
  apartments.value = apt.records
  facilities.value = f
  labels.value = l
  payments.value = p
  terms.value = t
  attrKeys.value = keys
  await Promise.all(keys.map(async (k) => {
    attrValues[k.id] = await attrValueList(k.id)
  }))
}

const openCreate = () => {
  Object.assign(form, emptyForm())
  Object.keys(attrSelected).forEach((k) => delete attrSelected[k])
  attrKeys.value.forEach((k) => { attrSelected[k.id] = [] })
  dialogVisible.value = true
}

const openEdit = async (row) => {
  const detail = await roomDetail(row.id)
  Object.assign(form, emptyForm(), {
    ...detail,
    graphVoList: detail.graphVoList || [],
    facilityIds: (detail.facilityInfoList || []).map((i) => i.id),
    labelIds: (detail.labelInfoList || []).map((i) => i.id),
    paymentTypeIds: (detail.paymentTypeList || []).map((i) => i.id),
    leaseTermIds: (detail.leaseTermList || []).map((i) => i.id),
    isRelease: detail.isRelease ?? 0
  })
  attrKeys.value.forEach((k) => { attrSelected[k.id] = [] })
  ;(detail.attrValueVoList || []).forEach((v) => {
    if (!attrSelected[v.attrKeyId]) attrSelected[v.attrKeyId] = []
    attrSelected[v.attrKeyId].push(v.id)
  })
  dialogVisible.value = true
}

const uploadImage = async ({ file }) => {
  const url = await uploadFile(file)
  form.graphVoList.push({ name: file.name, url })
}

const save = async () => {
  if (!form.roomNumber || !form.apartmentId) {
    ElMessage.warning('请填写房间号并选择公寓')
    return
  }
  const attrValueIds = Object.values(attrSelected).flat()
  saving.value = true
  try {
    await roomSave({ ...form, attrValueIds })
    ElMessage.success('保存成功')
    dialogVisible.value = false
    load()
  } finally {
    saving.value = false
  }
}

const changeRelease = async (row, value) => {
  await roomRelease(row.id, value)
  ElMessage.success(value === 1 ? '已发布' : '已下架')
}

const remove = async (row) => {
  await ElMessageBox.confirm(`确定删除房间「${row.roomNumber}」吗？`, '提示', { type: 'warning' })
  await roomDelete(row.id)
  ElMessage.success('删除成功')
  load()
}

onMounted(async () => {
  await loadMeta()
  load()
})
</script>

<style scoped>
.toolbar { display: flex; gap: 10px; margin-bottom: 16px; }
.spacer { flex: 1; }
.pager { margin-top: 16px; justify-content: flex-end; }
.images { display: flex; flex-wrap: wrap; gap: 10px; }
.img-item { position: relative; width: 92px; height: 92px; border-radius: 8px; overflow: hidden; border: 1px solid #e5e9f2; }
.img-item img { width: 100%; height: 100%; object-fit: cover; }
.del { position: absolute; top: 2px; right: 6px; color: #fff; background: rgba(0, 0, 0, .5); width: 18px; height: 18px; border-radius: 50%; text-align: center; line-height: 17px; cursor: pointer; }
.img-add { width: 92px; height: 92px; border: 1px dashed #c9d3e0; border-radius: 8px; display: flex; align-items: center; justify-content: center; color: #94a3b8; font-size: 24px; cursor: pointer; }
</style>
