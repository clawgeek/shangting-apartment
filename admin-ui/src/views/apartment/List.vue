<template>
  <el-card shadow="never">
    <div class="toolbar">
      <el-input v-model="query.name" placeholder="公寓名称" clearable style="width: 220px" @keyup.enter="load" />
      <el-select v-model="query.isRelease" placeholder="发布状态" clearable style="width: 140px">
        <el-option label="已发布" :value="1" />
        <el-option label="未发布" :value="0" />
      </el-select>
      <el-button type="primary" @click="load">查询</el-button>
      <el-button @click="reset">重置</el-button>
      <div class="spacer" />
      <el-button type="primary" plain @click="openCreate">新增公寓</el-button>
    </div>

    <el-table :data="list" v-loading="loading" style="width: 100%">
      <el-table-column label="公寓" min-width="200">
        <template #default="{ row }">
          <div class="apt-name">
            <span class="dot">{{ row.name.slice(0, 1) }}</span>
            <div>
              <div class="name">{{ row.name }}</div>
              <div class="addr">{{ row.districtName }} · {{ row.addressDetail }}</div>
            </div>
          </div>
        </template>
      </el-table-column>
      <el-table-column prop="phone" label="前台电话" width="150" />
      <el-table-column label="发布" width="130">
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

  <el-dialog v-model="dialogVisible" :title="form.id ? '编辑公寓' : '新增公寓'" width="760px" destroy-on-close>
    <el-form :model="form" label-width="90px">
      <el-form-item label="公寓名称" required>
        <el-input v-model="form.name" placeholder="例如：星海云筑" />
      </el-form-item>
      <el-form-item label="所在地区">
        <div class="region-row">
          <el-select v-model="region.provinceId" placeholder="省份" style="width: 150px" @change="onProvinceChange">
            <el-option v-for="p in provinces" :key="p.id" :label="p.name" :value="p.id" />
          </el-select>
          <el-select v-model="region.cityId" placeholder="城市" style="width: 150px" @change="onCityChange">
            <el-option v-for="c in cityOptions" :key="c.id" :label="c.name" :value="c.id" />
          </el-select>
          <el-select v-model="region.districtId" placeholder="区域" style="width: 150px">
            <el-option v-for="d in districtOptions" :key="d.id" :label="d.name" :value="d.id" />
          </el-select>
        </div>
      </el-form-item>
      <el-form-item label="详细地址"><el-input v-model="form.addressDetail" /></el-form-item>
      <el-form-item label="前台电话"><el-input v-model="form.phone" /></el-form-item>
      <el-form-item label="经纬度">
        <div class="region-row">
          <el-input v-model="form.longitude" placeholder="经度" />
          <el-input v-model="form.latitude" placeholder="纬度" />
        </div>
      </el-form-item>
      <el-form-item label="公寓介绍"><el-input v-model="form.introduction" type="textarea" :rows="3" /></el-form-item>
      <el-form-item label="是否发布"><el-switch v-model="form.isRelease" :active-value="1" :inactive-value="0" /></el-form-item>
      <el-form-item label="公寓图片">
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
      <el-form-item label="公寓配套">
        <el-checkbox-group v-model="form.facilityIds">
          <el-checkbox v-for="f in facilities" :key="f.id" :label="f.id">{{ f.name }}</el-checkbox>
        </el-checkbox-group>
      </el-form-item>
      <el-form-item label="公寓标签">
        <el-checkbox-group v-model="form.labelIds">
          <el-checkbox v-for="l in labels" :key="l.id" :label="l.id">{{ l.name }}</el-checkbox>
        </el-checkbox-group>
      </el-form-item>
      <el-form-item label="杂费">
        <el-checkbox-group v-model="form.feeValueIds">
          <el-checkbox v-for="f in feeValues" :key="f.id" :label="f.id">{{ feeLabel(f) }}</el-checkbox>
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
  apartmentPage, apartmentDetail, apartmentSave, apartmentDelete, apartmentRelease,
  facilityList, labelList, feeValueList, feeKeyList, provinces as apiProvinces, cities as apiCities, districts as apiDistricts, uploadFile
} from '../../api'

const list = ref([])
const total = ref(0)
const loading = ref(false)
const saving = ref(false)
const dialogVisible = ref(false)
const query = reactive({ pageNum: 1, pageSize: 10, name: '', isRelease: null })

const provinces = ref([])
const cityOptions = ref([])
const districtOptions = ref([])
const region = reactive({ provinceId: null, cityId: null, districtId: null })
const facilities = ref([])
const labels = ref([])
const feeValues = ref([])
const feeKeys = ref([])

const emptyForm = () => ({
  id: null, name: '', introduction: '', provinceId: null, provinceName: '', cityId: null, cityName: '',
  districtId: null, districtName: '', addressDetail: '', longitude: '', latitude: '', phone: '',
  isRelease: 0, graphVoList: [], facilityIds: [], labelIds: [], feeValueIds: []
})
const form = reactive(emptyForm())

const feeLabel = (f) => `${feeKeyName(f.feeKeyId)} · ${f.name}`
const feeKeyName = (id) => feeKeys.value.find((k) => k.id === id)?.name || '杂费'

const load = async () => {
  loading.value = true
  try {
    const data = await apartmentPage(query)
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

const reset = () => {
  query.name = ''
  query.isRelease = null
  query.pageNum = 1
  load()
}

const loadMeta = async () => {
  const [p, f, l, fv, fk] = await Promise.all([
    apiProvinces(), facilityList(0), labelList(0), feeValueList(), feeKeyList()
  ])
  provinces.value = p
  facilities.value = f
  labels.value = l
  feeValues.value = fv
  feeKeys.value = fk
}

const onProvinceChange = async (provinceId) => {
  region.cityId = null
  region.districtId = null
  districtOptions.value = []
  cityOptions.value = await apiCities(provinceId)
}

const onCityChange = async (cityId) => {
  region.districtId = null
  districtOptions.value = await apiDistricts(cityId)
}

const openCreate = () => {
  Object.assign(form, emptyForm())
  Object.assign(region, { provinceId: null, cityId: null, districtId: null })
  cityOptions.value = []
  districtOptions.value = []
  dialogVisible.value = true
}

const openEdit = async (row) => {
  const detail = await apartmentDetail(row.id)
  Object.assign(form, emptyForm(), {
    ...detail,
    graphVoList: detail.graphVoList || [],
    facilityIds: (detail.facilityInfoList || []).map((i) => i.id),
    labelIds: (detail.labelInfoList || []).map((i) => i.id),
    feeValueIds: (detail.feeValueVoList || []).map((i) => i.id),
    isRelease: detail.isRelease ?? 0
  })
  Object.assign(region, { provinceId: detail.provinceId, cityId: detail.cityId, districtId: detail.districtId })
  cityOptions.value = detail.provinceId ? await apiCities(detail.provinceId) : []
  districtOptions.value = detail.cityId ? await apiDistricts(detail.cityId) : []
  dialogVisible.value = true
}

const uploadImage = async ({ file }) => {
  const url = await uploadFile(file)
  form.graphVoList.push({ name: file.name, url })
}

const save = async () => {
  if (!form.name) {
    ElMessage.warning('请填写公寓名称')
    return
  }
  const p = provinces.value.find((i) => i.id === region.provinceId)
  const c = cityOptions.value.find((i) => i.id === region.cityId)
  const d = districtOptions.value.find((i) => i.id === region.districtId)
  saving.value = true
  try {
    await apartmentSave({
      ...form,
      provinceId: p?.id || null, provinceName: p?.name || '',
      cityId: c?.id || null, cityName: c?.name || '',
      districtId: d?.id || null, districtName: d?.name || ''
    })
    ElMessage.success('保存成功')
    dialogVisible.value = false
    load()
  } finally {
    saving.value = false
  }
}

const changeRelease = async (row, value) => {
  await apartmentRelease(row.id, value)
  ElMessage.success(value === 1 ? '已发布' : '已下架')
}

const remove = async (row) => {
  await ElMessageBox.confirm(`确定删除公寓「${row.name}」吗？其下房间会一并删除。`, '提示', { type: 'warning' })
  await apartmentDelete(row.id)
  ElMessage.success('删除成功')
  load()
}

onMounted(async () => {
  await loadMeta()
  load()
})
</script>

<style scoped>
.toolbar { display: flex; gap: 10px; margin-bottom: 16px; align-items: center; }
.spacer { flex: 1; }
.apt-name { display: flex; align-items: center; gap: 10px; }
.dot { width: 36px; height: 36px; border-radius: 10px; background: #e8f0ff; color: #2563eb; display: flex; align-items: center; justify-content: center; font-weight: 600; }
.name { font-weight: 600; color: #1f2a37; }
.addr { font-size: 12px; color: #8a94a6; }
.pager { margin-top: 16px; justify-content: flex-end; }
.region-row { display: flex; gap: 10px; }
.images { display: flex; flex-wrap: wrap; gap: 10px; }
.img-item { position: relative; width: 92px; height: 92px; border-radius: 8px; overflow: hidden; border: 1px solid #e5e9f2; }
.img-item img { width: 100%; height: 100%; object-fit: cover; }
.del { position: absolute; top: 2px; right: 6px; color: #fff; background: rgba(0, 0, 0, .5); width: 18px; height: 18px; border-radius: 50%; text-align: center; line-height: 17px; cursor: pointer; }
.img-add { width: 92px; height: 92px; border: 1px dashed #c9d3e0; border-radius: 8px; display: flex; align-items: center; justify-content: center; color: #94a3b8; font-size: 24px; cursor: pointer; }
</style>
