<template>
  <div class="login-page">
    <div class="panel">
      <div class="intro">
        <div class="badge">SHANGTING APARTMENT</div>
        <h1>尚庭公寓</h1>
        <p>公寓租赁平台 · 后台管理系统</p>
        <ul>
          <li>公寓 / 房间 / 属性一体化管理</li>
          <li>看房预约与租约全流程跟进</li>
          <li>Spring Boot 3 + MyBatis-Plus + Vue3</li>
        </ul>
      </div>
      <div class="form-box">
        <h2>管理员登录</h2>
        <p class="tip">默认账号 admin / 123456</p>
        <el-form :model="form" @submit.prevent="submit">
          <el-form-item>
            <el-input v-model="form.username" size="large" placeholder="用户名" prefix-icon="User" />
          </el-form-item>
          <el-form-item>
            <el-input v-model="form.password" size="large" type="password" placeholder="密码" prefix-icon="Lock" show-password @keyup.enter="submit" />
          </el-form-item>
          <el-button type="primary" size="large" class="submit" :loading="loading" @click="submit">登 录</el-button>
        </el-form>
      </div>
    </div>
  </div>
</template>

<script setup>
import { reactive, ref } from 'vue'
import { useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'
import { login } from '../api'

const router = useRouter()
const loading = ref(false)
const form = reactive({ username: 'admin', password: '123456' })

const submit = async () => {
  if (!form.username || !form.password) {
    ElMessage.warning('请输入用户名和密码')
    return
  }
  loading.value = true
  try {
    const data = await login(form)
    localStorage.setItem('lease_token', data.token)
    ElMessage.success('登录成功')
    router.push('/dashboard')
  } finally {
    loading.value = false
  }
}
</script>

<style scoped>
.login-page { height: 100vh; display: flex; align-items: center; justify-content: center; background: radial-gradient(circle at 20% 20%, #1b3a6b, #0b1524 60%); }
.panel { display: flex; width: 860px; min-height: 440px; border-radius: 20px; overflow: hidden; box-shadow: 0 30px 80px rgba(0, 0, 0, .45); }
.intro { flex: 1; padding: 48px; color: #fff; background: linear-gradient(150deg, #2563eb, #7c3aed); }
.badge { font-size: 12px; letter-spacing: 2px; opacity: .8; }
.intro h1 { font-size: 40px; margin: 14px 0 8px; letter-spacing: 4px; }
.intro p { opacity: .85; margin-bottom: 28px; }
.intro li { line-height: 32px; opacity: .9; font-size: 14px; }
.form-box { width: 380px; background: #fff; padding: 52px 40px; }
.form-box h2 { margin: 0 0 6px; color: #1f2a37; }
.tip { color: #94a3b8; font-size: 12px; margin-bottom: 26px; }
.submit { width: 100%; margin-top: 8px; }
</style>
