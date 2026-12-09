<template>
  <el-container class="layout">
    <el-aside width="220px" class="aside">
      <div class="brand">
        <span class="logo">尚庭</span>
        <div>
          <div class="brand-name">尚庭公寓</div>
          <div class="brand-sub">租赁管理后台</div>
        </div>
      </div>
      <el-menu :default-active="$route.path" router background-color="#101828" text-color="#c9d3e0" active-text-color="#ffffff">
        <el-menu-item index="/dashboard"><el-icon><DataBoard /></el-icon><span>概览</span></el-menu-item>
        <el-menu-item index="/apartment"><el-icon><OfficeBuilding /></el-icon><span>公寓管理</span></el-menu-item>
        <el-menu-item index="/room"><el-icon><House /></el-icon><span>房间管理</span></el-menu-item>
        <el-menu-item index="/appointment"><el-icon><Calendar /></el-icon><span>看房预约</span></el-menu-item>
        <el-menu-item index="/agreement"><el-icon><Document /></el-icon><span>租约管理</span></el-menu-item>
        <el-menu-item index="/basic"><el-icon><Setting /></el-icon><span>基础数据</span></el-menu-item>
        <el-menu-item index="/user"><el-icon><User /></el-icon><span>员工管理</span></el-menu-item>
      </el-menu>
    </el-aside>
    <el-container>
      <el-header class="header">
        <div class="page-title">{{ $route.meta.title }}</div>
        <el-dropdown @command="handleCommand">
          <span class="user">
            <el-avatar :size="30" class="avatar">{{ (user.name || user.username || 'A').slice(0, 1) }}</el-avatar>
            {{ user.name || user.username }}
          </span>
          <template #dropdown>
            <el-dropdown-menu>
              <el-dropdown-item command="logout">退出登录</el-dropdown-item>
            </el-dropdown-menu>
          </template>
        </el-dropdown>
      </el-header>
      <el-main class="main">
        <router-view />
      </el-main>
    </el-container>
  </el-container>
</template>

<script setup>
import { onMounted, reactive } from 'vue'
import { useRouter } from 'vue-router'
import { getInfo, logout as logoutApi } from '../api'

const router = useRouter()
const user = reactive({ name: '', username: '' })

onMounted(async () => {
  try {
    const data = await getInfo()
    Object.assign(user, data || {})
  } catch (e) {
    /* ignore */
  }
})

const handleCommand = async (command) => {
  if (command === 'logout') {
    await logoutApi().catch(() => {})
    localStorage.removeItem('lease_token')
    router.push('/login')
  }
}
</script>

<style scoped>
.layout { height: 100vh; }
.aside { background: #101828; }
.brand { display: flex; align-items: center; gap: 10px; padding: 20px 18px; color: #fff; }
.logo { width: 38px; height: 38px; border-radius: 10px; background: linear-gradient(135deg, #4f8cff, #7c5cff); display: flex; align-items: center; justify-content: center; font-weight: 700; font-size: 14px; }
.brand-name { font-size: 16px; font-weight: 600; }
.brand-sub { font-size: 12px; color: #8fa1b8; }
.header { display: flex; align-items: center; justify-content: space-between; background: #fff; border-bottom: 1px solid #eef1f6; }
.page-title { font-size: 17px; font-weight: 600; color: #1f2a37; }
.user { display: flex; align-items: center; gap: 8px; cursor: pointer; color: #334155; }
.avatar { background: #4f8cff; }
.main { background: #f4f6fb; padding: 20px; }
</style>
