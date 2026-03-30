<template>
  <div class="common-layout">
    <el-container>
      <el-aside width="210px" class="admin-aside">
        <div class="logo">
          <el-icon><Management /></el-icon>
          <span>银饰后台管理</span>
        </div>
        
        <el-menu
          router
          :default-active="$route.path"
          background-color="#304156"
          text-color="#bfcbd9"
          active-text-color="#409EFF"
          class="admin-menu"
        >
          <el-menu-item index="/admin/dashboard">
            <el-icon><Odometer /></el-icon>
            <span>数据看板</span>
          </el-menu-item>
          
          <el-menu-item index="/admin/product">
            <el-icon><Goods /></el-icon>
            <span>商品管理</span>
          </el-menu-item>
          
          <el-menu-item index="/admin/banner">
            <el-icon><Picture /></el-icon>
            <span>轮播图管理</span>
          </el-menu-item>
          
          <el-menu-item index="/admin/order">
            <el-icon><List /></el-icon>
            <span>订单管理</span>
          </el-menu-item>
        </el-menu>
      </el-aside>
      
      <el-container>
        <el-header class="admin-header">
          <div class="header-left">
            <span>欢迎进入管理系统</span>
          </div>
          <div class="header-right">
            <el-tooltip content="前往前台首页" placement="bottom">
              <el-button circle size="small" @click="$router.push('/')" style="margin-right: 15px;">
                <el-icon><HomeFilled /></el-icon>
              </el-button>
            </el-tooltip>

            <el-avatar :size="30" src="https://cube.elemecdn.com/0/88/03b0d39583f48206768a7534e55bcpng.png" />
            <span class="admin-name">管理员 Admin</span>
            <el-button type="danger" link size="small" @click="logout" style="margin-left: 15px;">退出</el-button>
          </div>
        </el-header>
        
        <el-main>
          <router-view v-slot="{ Component }">
            <transition name="fade" mode="out-in">
              <component :is="Component" />
            </transition>
          </router-view>
        </el-main>
      </el-container>
    </el-container>
  </div>
</template>

<script setup>
import { useRouter } from 'vue-router'
// ✅ 修改点：在这里引入了 Picture 图标
import { Odometer, Goods, List, Management, HomeFilled, Picture } from '@element-plus/icons-vue'

const router = useRouter()

const logout = () => {
  localStorage.removeItem('user')
  router.push('/login')
}
</script>

<style scoped>
.admin-aside {
  background-color: #304156;
  min-height: 100vh;
  transition: width 0.3s;
}
.logo {
  height: 60px;
  display: flex;
  align-items: center;
  justify-content: center;
  gap: 10px;
  color: #fff;
  font-weight: bold;
  font-size: 16px;
  background-color: #2b3a4d;
}
.admin-menu {
  border: none;
}
.admin-header {
  background-color: #fff;
  border-bottom: 1px solid #e6e6e6;
  display: flex;
  align-items: center;
  justify-content: space-between;
  padding: 0 20px;
  box-shadow: 0 1px 4px rgba(0,21,41,0.08);
}
.header-right {
  display: flex;
  align-items: center;
}
.admin-name {
  margin-left: 10px;
  font-size: 14px;
  color: #333;
  font-weight: 500;
}
.el-main {
  background-color: #f0f2f5;
  padding: 20px;
}
/* 简单的淡入淡出动画 */
.fade-enter-active,
.fade-leave-active {
  transition: opacity 0.3s ease;
}
.fade-enter-from,
.fade-leave-to {
  opacity: 0;
}
</style>