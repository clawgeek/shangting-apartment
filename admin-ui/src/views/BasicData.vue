<template>
  <el-card shadow="never">
    <el-tabs v-model="tab">
      <el-tab-pane label="房间属性" name="attr">
        <div class="two-col">
          <div class="col">
            <div class="col-head">
              <span>属性名</span>
              <el-button link type="primary" @click="openKeyDialog('attr')">新增</el-button>
            </div>
            <el-table :data="attrKeys" size="small" highlight-current-row @current-change="selectAttrKey">
              <el-table-column prop="name" label="名称" />
              <el-table-column width="90">
                <template #default="{ row }">
                  <el-button link type="primary" @click.stop="editKey('attr', row)">改</el-button>
                  <el-button link type="danger" @click.stop="removeKey('attr', row)">删</el-button>
                </template>
              </el-table-column>
            </el-table>
          </div>
          <div class="col">
            <div class="col-head">
              <span>属性值{{ currentAttrKey ? ' · ' + currentAttrKey.name : '' }}</span>
              <el-button link type="primary" :disabled="!currentAttrKey" @click="openValueDialog('attr')">新增</el-button>
            </div>
            <el-table :data="attrValues" size="small">
              <el-table-column prop="name" label="值" />
              <el-table-column width="90">
                <template #default="{ row }">
                  <el-button link type="primary" @click="editValue('attr', row)">改</el-button>
                  <el-button link type="danger" @click="removeValue('attr', row)">删</el-button>
                </template>
              </el-table-column>
            </el-table>
          </div>
        </div>
      </el-tab-pane>

      <el-tab-pane label="杂费" name="fee">
        <div class="two-col">
          <div class="col">
            <div class="col-head">
              <span>杂费名</span>
              <el-button link type="primary" @click="openKeyDialog('fee')">新增</el-button>
            </div>
            <el-table :data="feeKeys" size="small" highlight-current-row @current-change="selectFeeKey">
              <el-table-column prop="name" label="名称" />
              <el-table-column width="90">
                <template #default="{ row }">
                  <el-button link type="primary" @click.stop="editKey('fee', row)">改</el-button>
                  <el-button link type="danger" @click.stop="removeKey('fee', row)">删</el-button>
                </template>
              </el-table-column>
            </el-table>
          </div>
          <div class="col">
            <div class="col-head">
              <span>杂费值{{ currentFeeKey ? ' · ' + currentFeeKey.name : '' }}</span>
              <el-button link type="primary" :disabled="!currentFeeKey" @click="openValueDialog('fee')">新增</el-button>
            </div>
            <el-table :data="feeValues" size="small">
              <el-table-column prop="name" label="名称" />
              <el-table-column label="金额" width="100">
                <template #default="{ row }">￥{{ row.amount }} / {{ row.unit }}</template>
              </el-table-column>
              <el-table-column width="90">
                <template #default="{ row }">
                  <el-button link type="primary" @click="editValue('fee', row)">改</el-button>
                  <el-button link type="danger" @click="removeValue('fee', row)">删</el-button>
                </template>
              </el-table-column>
            </el-table>
          </div>
        </div>
      </el-tab-pane>

      <el-tab-pane label="标签" name="label">
        <div class="col-head"><span>公寓 / 房间标签</span><el-button link type="primary" @click="openSimple('label')">新增</el-button></div>
        <el-table :data="labels" size="small">
          <el-table-column label="类型" width="100"><template #default="{ row }">{{ row.type === 1 ? '房间' : '公寓' }}</template></el-table-column>
          <el-table-column prop="name" label="标签名称" />
          <el-table-column width="100">
            <template #default="{ row }">
              <el-button link type="primary" @click="editSimple('label', row)">改</el-button>
              <el-button link type="danger" @click="removeSimple('label', row)">删</el-button>
            </template>
          </el-table-column>
        </el-table>
      </el-tab-pane>

      <el-tab-pane label="配套" name="facility">
        <div class="col-head"><span>公寓 / 房间配套</span><el-button link type="primary" @click="openSimple('facility')">新增</el-button></div>
        <el-table :data="facilities" size="small">
          <el-table-column label="类型" width="100"><template #default="{ row }">{{ row.type === 1 ? '房间' : '公寓' }}</template></el-table-column>
          <el-table-column prop="name" label="配套名称" />
          <el-table-column width="100">
            <template #default="{ row }">
              <el-button link type="primary" @click="editSimple('facility', row)">改</el-button>
              <el-button link type="danger" @click="removeSimple('facility', row)">删</el-button>
            </template>
          </el-table-column>
        </el-table>
      </el-tab-pane>

      <el-tab-pane label="支付方式" name="payment">
        <div class="col-head"><span>支付方式</span><el-button link type="primary" @click="openSimple('payment')">新增</el-button></div>
        <el-table :data="payments" size="small">
          <el-table-column prop="name" label="名称" />
          <el-table-column prop="payInAdvance" label="每次支付租期数" width="160" />
          <el-table-column prop="additionalInfo" label="说明" />
          <el-table-column width="100">
            <template #default="{ row }">
              <el-button link type="primary" @click="editSimple('payment', row)">改</el-button>
              <el-button link type="danger" @click="removeSimple('payment', row)">删</el-button>
            </template>
          </el-table-column>
        </el-table>
      </el-tab-pane>

      <el-tab-pane label="租期" name="term">
        <div class="col-head"><span>可选租期</span><el-button link type="primary" @click="openSimple('term')">新增</el-button></div>
        <el-table :data="terms" size="small">
          <el-table-column label="租期" width="160"><template #default="{ row }">{{ row.monthCount }} {{ row.unit }}</template></el-table-column>
          <el-table-column width="100">
            <template #default="{ row }">
              <el-button link type="primary" @click="editSimple('term', row)">改</el-button>
              <el-button link type="danger" @click="removeSimple('term', row)">删</el-button>
            </template>
          </el-table-column>
        </el-table>
      </el-tab-pane>
    </el-tabs>
  </el-card>

  <el-dialog v-model="dialogVisible" :title="dialogTitle" width="420px">
    <el-form :model="dialogForm" label-width="90px">
      <el-form-item label="名称"><el-input v-model="dialogForm.name" /></el-form-item>
      <template v-if="dialogKind === 'label' || dialogKind === 'facility'">
        <el-form-item label="类型">
          <el-radio-group v-model="dialogForm.type">
            <el-radio :value="0">公寓</el-radio>
            <el-radio :value="1">房间</el-radio>
          </el-radio-group>
        </el-form-item>
      </template>
      <template v-if="dialogKind === 'feeValue'">
        <el-form-item label="金额"><el-input-number v-model="dialogForm.amount" :min="0" /></el-form-item>
        <el-form-item label="单位"><el-input v-model="dialogForm.unit" placeholder="月 / 季 / 年" /></el-form-item>
      </template>
      <template v-if="dialogKind === 'payment'">
        <el-form-item label="支付租期数"><el-input-number v-model="dialogForm.payInAdvance" :min="1" /></el-form-item>
        <el-form-item label="说明"><el-input v-model="dialogForm.additionalInfo" /></el-form-item>
      </template>
      <template v-if="dialogKind === 'term'">
        <el-form-item label="租期数量"><el-input-number v-model="dialogForm.monthCount" :min="1" /></el-form-item>
        <el-form-item label="单位"><el-input v-model="dialogForm.unit" /></el-form-item>
      </template>
    </el-form>
    <template #footer>
      <el-button @click="dialogVisible = false">取消</el-button>
      <el-button type="primary" @click="submitDialog">保存</el-button>
    </template>
  </el-dialog>
</template>

<script setup>
import { onMounted, reactive, ref } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import {
  attrKeyList, attrKeySave, attrKeyDelete, attrValueList, attrValueSave, attrValueDelete,
  feeKeyList, feeKeySave, feeKeyDelete, feeValueList, feeValueSave, feeValueDelete,
  labelList, labelSave, labelDelete, facilityList, facilitySave, facilityDelete,
  paymentList, paymentSave, paymentDelete, termList, termSave, termDelete
} from '../api'

const tab = ref('attr')
const attrKeys = ref([])
const attrValues = ref([])
const currentAttrKey = ref(null)
const feeKeys = ref([])
const feeValues = ref([])
const currentFeeKey = ref(null)
const labels = ref([])
const facilities = ref([])
const payments = ref([])
const terms = ref([])

const dialogVisible = ref(false)
const dialogKind = ref('')
const dialogForm = reactive({})
const dialogTitle = ref('')

const loadAttrKeys = async () => { attrKeys.value = await attrKeyList() }
const loadFeeKeys = async () => { feeKeys.value = await feeKeyList() }
const loadLabels = async () => { labels.value = [...await labelList(0), ...await labelList(1)] }
const loadFacilities = async () => { facilities.value = [...await facilityList(0), ...await facilityList(1)] }
const loadPayments = async () => { payments.value = await paymentList() }
const loadTerms = async () => { terms.value = await termList() }

const selectAttrKey = async (row) => {
  currentAttrKey.value = row
  attrValues.value = row ? await attrValueList(row.id) : []
}
const selectFeeKey = async (row) => {
  currentFeeKey.value = row
  feeValues.value = row ? await feeValueList(row.id) : []
}

const resetDialog = (kind, row, extra = {}) => {
  dialogKind.value = kind
  Object.keys(dialogForm).forEach((k) => delete dialogForm[k])
  Object.assign(dialogForm, row ? JSON.parse(JSON.stringify(row)) : {}, extra)
  dialogTitle.value = { attrKey: '属性名', attrValue: '属性值', feeKey: '杂费名', feeValue: '杂费值', label: '标签', facility: '配套', payment: '支付方式', term: '租期' }[kind]
  dialogVisible.value = true
}

const openKeyDialog = (type) => resetDialog(type === 'attr' ? 'attrKey' : 'feeKey')
const editKey = (type, row) => resetDialog(type === 'attr' ? 'attrKey' : 'feeKey', row)
const openValueDialog = (type) => {
  if (type === 'attr') resetDialog('attrValue', null, { attrKeyId: currentAttrKey.value?.id })
  else resetDialog('feeValue', null, { feeKeyId: currentFeeKey.value?.id, unit: '月' })
}
const editValue = (type, row) => resetDialog(type === 'attr' ? 'attrValue' : 'feeValue', row)
const openSimple = (kind) => resetDialog(kind, null, kind === 'term' ? { unit: '月' } : {})
const editSimple = (kind, row) => resetDialog(kind, row)

const submitDialog = async () => {
  const kind = dialogKind.value
  const data = { ...dialogForm }
  const handlers = {
    attrKey: async () => { await attrKeySave(data); await loadAttrKeys() },
    feeKey: async () => { await feeKeySave(data); await loadFeeKeys() },
    attrValue: async () => { await attrValueSave(data); if (currentAttrKey.value) attrValues.value = await attrValueList(currentAttrKey.value.id) },
    feeValue: async () => { await feeValueSave(data); if (currentFeeKey.value) feeValues.value = await feeValueList(currentFeeKey.value.id) },
    label: async () => { await labelSave(data); await loadLabels() },
    facility: async () => { await facilitySave(data); await loadFacilities() },
    payment: async () => { await paymentSave(data); await loadPayments() },
    term: async () => { await termSave(data); await loadTerms() }
  }
  await handlers[kind]()
  ElMessage.success('保存成功')
  dialogVisible.value = false
}

const removeKey = async (type, row) => {
  await ElMessageBox.confirm('删除后其下属性值/杂费值也会被删除，是否继续？', '提示', { type: 'warning' })
  if (type === 'attr') { await attrKeyDelete(row.id); await loadAttrKeys(); if (currentAttrKey.value?.id === row.id) { currentAttrKey.value = null; attrValues.value = [] } }
  else { await feeKeyDelete(row.id); await loadFeeKeys(); if (currentFeeKey.value?.id === row.id) { currentFeeKey.value = null; feeValues.value = [] } }
  ElMessage.success('删除成功')
}

const removeValue = async (type, row) => {
  if (type === 'attr') { await attrValueDelete(row.id); attrValues.value = await attrValueList(currentAttrKey.value.id) }
  else { await feeValueDelete(row.id); feeValues.value = await feeValueList(currentFeeKey.value.id) }
  ElMessage.success('删除成功')
}

const removeSimple = async (kind, row) => {
  await ElMessageBox.confirm('确定删除吗？', '提示', { type: 'warning' })
  const handlers = { label: labelDelete, facility: facilityDelete, payment: paymentDelete, term: termDelete }
  await handlers[kind](row.id)
  const reload = { label: loadLabels, facility: loadFacilities, payment: loadPayments, term: loadTerms }
  await reload[kind]()
  ElMessage.success('删除成功')
}

onMounted(async () => {
  await Promise.all([loadAttrKeys(), loadFeeKeys(), loadLabels(), loadFacilities(), loadPayments(), loadTerms()])
})
</script>

<style scoped>
.two-col { display: grid; grid-template-columns: 1fr 1fr; gap: 20px; }
.col { border: 1px solid #eef1f6; border-radius: 10px; padding: 12px; }
.col-head { display: flex; justify-content: space-between; align-items: center; margin-bottom: 8px; color: #1f2a37; font-weight: 600; }
</style>
