import http from './http'

export const login = (data) => http.post('/admin/login', data)
export const getInfo = () => http.get('/admin/info')
export const logout = () => http.post('/admin/logout')

export const apartmentPage = (params) => http.get('/admin/apartment/page', { params })
export const apartmentDetail = (id) => http.get(`/admin/apartment/detail/${id}`)
export const apartmentSave = (data) => http.post('/admin/apartment/saveOrUpdate', data)
export const apartmentDelete = (id) => http.delete(`/admin/apartment/${id}`)
export const apartmentRelease = (id, status) => http.put(`/admin/apartment/release/${id}/${status}`)

export const roomPage = (params) => http.get('/admin/room/page', { params })
export const roomDetail = (id) => http.get(`/admin/room/detail/${id}`)
export const roomSave = (data) => http.post('/admin/room/saveOrUpdate', data)
export const roomDelete = (id) => http.delete(`/admin/room/${id}`)
export const roomRelease = (id, status) => http.put(`/admin/room/release/${id}/${status}`)
export const roomListByApartment = (apartmentId) => http.get(`/admin/room/list/${apartmentId}`)

export const appointmentPage = (params) => http.get('/admin/appointment/page', { params })
export const appointmentStatus = (id, status) => http.put(`/admin/appointment/status/${id}/${status}`)

export const agreementPage = (params) => http.get('/admin/agreement/page', { params })
export const agreementDetail = (id) => http.get(`/admin/agreement/detail/${id}`)
export const agreementSave = (data) => http.post('/admin/agreement/saveOrUpdate', data)
export const agreementStatus = (id, status) => http.put(`/admin/agreement/status/${id}/${status}`)
export const agreementDelete = (id) => http.delete(`/admin/agreement/${id}`)

export const labelList = (type) => http.get('/admin/label/list', { params: { type } })
export const labelSave = (data) => http.post('/admin/label/saveOrUpdate', data)
export const labelDelete = (id) => http.delete(`/admin/label/${id}`)

export const facilityList = (type) => http.get('/admin/facility/list', { params: { type } })
export const facilitySave = (data) => http.post('/admin/facility/saveOrUpdate', data)
export const facilityDelete = (id) => http.delete(`/admin/facility/${id}`)

export const attrKeyList = () => http.get('/admin/attr/key/list')
export const attrKeySave = (data) => http.post('/admin/attr/key/saveOrUpdate', data)
export const attrKeyDelete = (id) => http.delete(`/admin/attr/key/${id}`)
export const attrValueList = (keyId) => http.get('/admin/attr/value/list', { params: { keyId } })
export const attrValueSave = (data) => http.post('/admin/attr/value/saveOrUpdate', data)
export const attrValueDelete = (id) => http.delete(`/admin/attr/value/${id}`)

export const feeKeyList = () => http.get('/admin/fee/key/list')
export const feeKeySave = (data) => http.post('/admin/fee/key/saveOrUpdate', data)
export const feeKeyDelete = (id) => http.delete(`/admin/fee/key/${id}`)
export const feeValueList = (keyId) => http.get('/admin/fee/value/list', { params: { keyId } })
export const feeValueSave = (data) => http.post('/admin/fee/value/saveOrUpdate', data)
export const feeValueDelete = (id) => http.delete(`/admin/fee/value/${id}`)

export const paymentList = () => http.get('/admin/payment/list')
export const paymentSave = (data) => http.post('/admin/payment/saveOrUpdate', data)
export const paymentDelete = (id) => http.delete(`/admin/payment/${id}`)

export const termList = () => http.get('/admin/term/list')
export const termSave = (data) => http.post('/admin/term/saveOrUpdate', data)
export const termDelete = (id) => http.delete(`/admin/term/${id}`)

export const userPage = (params) => http.get('/admin/system/user/page', { params })
export const userSave = (data) => http.post('/admin/system/user/saveOrUpdate', data)
export const userDelete = (id) => http.delete(`/admin/system/user/${id}`)
export const userStatus = (id, status) => http.put(`/admin/system/user/status/${id}/${status}`)
export const postList = () => http.get('/admin/system/post/list')

export const provinces = () => http.get('/admin/region/provinces')
export const cities = (provinceId) => http.get('/admin/region/cities', { params: { provinceId } })
export const districts = (cityId) => http.get('/admin/region/districts', { params: { cityId } })

export const uploadFile = (file) => {
  const form = new FormData()
  form.append('file', file)
  return http.post('/admin/file/upload', form, { headers: { 'Content-Type': 'multipart/form-data' } })
}
