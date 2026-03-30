<template>
  <div class="mall-container">
    <div class="nav-bar">
      <div class="nav-content">
        <div class="logo">
          <span class="logo-icon">🏯</span>
          <div class="logo-text">
            <span class="title">苗岭银韵博物馆</span>
            <span class="subtitle">MIAO SILVER MUSEUM</span>
          </div>
        </div>
        
        <div class="menu">
          <span class="active">首页</span>
        <span @click="$router.push('/collection')">藏品鉴赏</span>
          <span @click="$router.push('/master')">大师工坊</span>
          <span @click="$router.push('/research')">学术研究</span>
          <span @click="$router.push('/about')">关于我们</span>
        </div>

        <div class="user-actions">
          
          <div v-if="!currentUser" class="action-group">
            <span class="login-link" @click="$router.push('/login')">登录 / 注册</span>
          </div>

          <div v-else class="action-group">
            <div class="user-profile-trigger" @click="$router.push('/person')">
              <el-avatar 
                :size="32" 
                :src="currentUser.avatar || 'https://cube.elemecdn.com/3/7c/3ea6beec64369c2642b92c6726f1epng.png'" 
                style="margin-right: 8px; border: 1px solid #ddd;"
              />
              <span class="welcome-text">欢迎, {{ currentUser.nickname || currentUser.username }}</span>
            </div>
            
            <span v-if="currentUser.role === 'ADMIN'" class="admin-link" @click="$router.push('/admin/dashboard')">
              进入后台
            </span>

            <span class="nav-link" @click="$router.push('/order/list')">我的订单</span>
            <span class="separator">|</span>
            <span class="nav-link" @click="handleLogout">退出</span>

            <el-button color="#333" round size="small" style="color: white; margin-left: 15px;" @click="$router.push('/cart')">
               珍宝箱
            </el-button>
          </div>

        </div>
      </div>
    </div>

    <div class="red-culture-section">
      <div class="mandala-pattern left-pattern"></div>
      <div class="mandala-pattern right-pattern"></div>
      
      <div class="banner-wrapper">
        <el-carousel height="450px" :interval="5000" arrow="always">
          <el-carousel-item v-for="banner in bannerList" :key="banner.id">
            <div 
              class="banner-image" 
              @click="handleBannerClick(banner.linkUrl)" 
              :style="{ cursor: banner.linkUrl ? 'pointer' : 'default' }"
            >
              <div class="banner-text-box">
                <h2>{{ banner.title }}</h2>
                <div class="separator" v-if="banner.title"></div>
                <p>{{ banner.subTitle }}</p>
              </div>
              
              <div class="banner-overlay"></div>
              <img :src="banner.imageUrl" class="banner-bg-img" />
            </div>
          </el-carousel-item>
        </el-carousel>
      </div>

      <div class="product-section">
        <div class="section-header">
          <div class="totem">🌞</div>
          <h2 class="section-title">博物馆展厅</h2>
          <p class="section-subtitle">共分为前厅、历史厅、生产厅、生活厅、节日厅、服饰银饰厅等11个厅</p>
        </div>
        
        <div class="product-grid">
          <div v-for="product in productList" :key="product.id" class="museum-card">
            <div class="card-image-box">
              <img :src="product.mainImage" class="card-img" />
              <div class="hover-overlay">
                <el-button color="#8B0000" plain round @click="$router.push(`/product/detail?id=${product.id}`)">
                  查看详情
                </el-button>
              </div>
            </div>
            <div class="card-info">
              <h3 class="card-name">{{ product.name }}</h3>
              <div class="card-divider"></div>
              <div class="card-meta">
                <span>馆藏编号: 00{{ product.id }}</span>
                <span class="price">¥ {{ product.price }}</span>
              </div>
            </div>
          </div>
        </div>
      </div>
    </div>

    <div class="footer-blue-section">
      <div class="footer-pattern"></div>
      <div class="footer-content">
        <h3>苗珍鉴赏 · 传承千年</h3>
        <p>© 2025 苗族银饰文化数字化保护平台 | 黔ICP备88888888号</p>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import axios from 'axios'
import { useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'

const router = useRouter()
const productList = ref([])
const currentUser = ref(null)

// ✅ 新增：轮播图列表数据
const bannerList = ref([])

onMounted(() => {
  fetchHomeProducts()
  checkLoginStatus()
  fetchBanners() // ✅ 页面加载时获取轮播图
})

// ✅ 新增：获取轮播图接口
const fetchBanners = async () => {
  try {
    // status=1 代表只获取“启用”状态的轮播图
    const res = await axios.get('http://localhost:8080/sys/banner/list?status=1')
    if (res.data.code === 200) {
      bannerList.value = res.data.data
      
      // 如果后台没有配轮播图，为了不留白，可以给几个默认图(可选)
      if (bannerList.value.length === 0) {
        bannerList.value = [
          { id: 1, imageUrl: 'https://picsum.photos/1200/500?random=1', title: '暂无轮播图', subTitle: '请在后台添加' }
        ]
      }
    }
  } catch (error) {
    console.error('获取轮播图失败', error)
  }
}

// ✅ 新增：处理轮播图点击
const handleBannerClick = (link) => {
  if (!link) return
  
  if (link.startsWith('http')) {
    // 如果是外部链接 (如 http://baidu.com)，新窗口打开
    window.open(link, '_blank')
  } else {
    // 如果是内部路由 (如 /product/detail?id=1)，路由跳转
    router.push(link)
  }
}

const checkLoginStatus = () => {
  const userStr = localStorage.getItem('user')
  if (userStr) {
    currentUser.value = JSON.parse(userStr)
  } else {
    currentUser.value = null
  }
}

const handleLogout = () => {
  localStorage.removeItem('user')
  currentUser.value = null
  ElMessage.success('已退出登录')
  router.push('/login')
}

const fetchHomeProducts = async () => {
  try {
    // 注意：这里用的是之前修复好的 pms 接口
    const res = await axios.get('http://localhost:8080/pms/product/list')
    if (res.data.code === 200) {
      productList.value = res.data.data
    }
  } catch (error) {
    console.error(error)
  }
}
</script>

<style scoped>
.mall-container {
  font-family: "Noto Serif SC", "STSong", "Songti SC", serif;
}

.nav-bar {
  height: 80px;
  background-color: #fff;
  border-bottom: 4px solid #333;
  position: relative;
  z-index: 100;
}
.nav-content {
  width: 1200px;
  margin: 0 auto;
  height: 100%;
  display: flex;
  align-items: center;
  justify-content: space-between;
}
.logo { display: flex; align-items: center; gap: 12px; }
.logo-icon { font-size: 36px; color: #8B0000; }
.logo-text { display: flex; flex-direction: column; }
.logo-text .title { font-size: 22px; font-weight: bold; color: #000; letter-spacing: 2px; }
.logo-text .subtitle { font-size: 10px; color: #666; letter-spacing: 1px; text-transform: uppercase; }

.menu span { margin: 0 18px; font-size: 16px; color: #333; cursor: pointer; padding-bottom: 4px; transition: all 0.3s; }
.menu span:hover, .menu span.active { color: #8B0000; border-bottom: 2px solid #8B0000; font-weight: bold; }

.user-actions { font-size: 14px; color: #333; }
.action-group { display: flex; align-items: center; gap: 15px; }

.user-profile-trigger {
  display: flex;
  align-items: center;
  cursor: pointer;
  transition: opacity 0.3s;
  padding: 5px;
  border-radius: 4px;
}
.user-profile-trigger:hover {
  background-color: #f5f5f5;
}

.login-link { cursor: pointer; font-weight: bold; }
.login-link:hover { color: #8B0000; }
.welcome-text { color: #666; font-weight: 500; }

.nav-link { cursor: pointer; transition: color 0.3s; }
.nav-link:hover { color: #8B0000; text-decoration: underline; }
.admin-link { cursor: pointer; color: #fff; background: #333; padding: 2px 8px; border-radius: 4px; font-size: 12px; }
.separator { color: #ddd; }

/* 红色背景区 */
.red-culture-section {
  background-color: #8B0000; 
  padding-top: 50px;
  padding-bottom: 80px;
  position: relative;
  overflow: hidden;
  color: #fff;
}
.mandala-pattern {
  position: absolute;
  width: 800px;
  height: 800px;
  border-radius: 50%;
  border: 1px solid rgba(255, 255, 255, 0.1);
  background: radial-gradient(circle, transparent 20%, rgba(0,0,0,0.2) 21%, transparent 22%),
              radial-gradient(circle, transparent 40%, rgba(0,0,0,0.2) 41%, transparent 42%),
              radial-gradient(circle, transparent 60%, rgba(0,0,0,0.2) 61%, transparent 62%);
  z-index: 0;
  pointer-events: none;
}
.left-pattern { top: -200px; left: -300px; }
.right-pattern { bottom: -200px; right: -300px; }

.banner-wrapper {
  width: 1200px;
  margin: 0 auto;
  position: relative;
  z-index: 1;
  box-shadow: 0 20px 40px rgba(0,0,0,0.5);
}
.banner-image { height: 100%; position: relative; overflow: hidden; }
.banner-bg-img { width: 100%; height: 100%; object-fit: cover; transition: transform 6s; }
/* 鼠标放上去图片缓慢放大效果 */
.banner-image:hover .banner-bg-img { transform: scale(1.05); }

.banner-overlay {
  position: absolute; top: 0; left: 0; width: 100%; height: 100%;
  background: linear-gradient(to top, rgba(0,0,0,0.8), transparent);
  pointer-events: none; /* 让遮罩层不拦截点击事件 */
}
.banner-text-box {
  position: absolute; bottom: 50px; left: 50px; z-index: 2;
  text-shadow: 0 2px 4px rgba(0,0,0,0.8);
  pointer-events: none; /* 让文字不拦截点击事件 */
}
.banner-text-box h2 { font-size: 36px; margin: 0; font-weight: normal; }
.banner-text-box .separator { width: 60px; height: 3px; background-color: #fff; margin: 15px 0; }

.product-section { width: 1200px; margin: 60px auto 0; position: relative; z-index: 1; }
.section-header { text-align: center; margin-bottom: 50px; }
.totem { font-size: 40px; opacity: 0.8; margin-bottom: 10px; }
.section-title { font-size: 32px; margin: 0; color: #fff; letter-spacing: 3px; }
.section-subtitle { color: rgba(255,255,255,0.7); font-size: 14px; margin-top: 10px; }

.product-grid { display: grid; grid-template-columns: repeat(3, 1fr); gap: 30px; }
.museum-card {
  background-color: #222; border: 1px solid #444; transition: transform 0.3s; cursor: pointer;
}
.museum-card:hover { transform: translateY(-5px); border-color: #d4af37; }
.card-image-box {
  height: 250px; overflow: hidden; position: relative; border-bottom: 4px solid #8B0000;
}
.card-img { width: 100%; height: 100%; object-fit: cover; transition: transform 0.5s; }
.museum-card:hover .card-img { transform: scale(1.1); }
.hover-overlay {
  position: absolute; top: 0; left: 0; width: 100%; height: 100%;
  background: rgba(0,0,0,0.6); display: flex; justify-content: center; align-items: center;
  opacity: 0; transition: opacity 0.3s;
}
.museum-card:hover .hover-overlay { opacity: 1; }
.card-info { padding: 20px; text-align: center; color: #fff; }
.card-name { font-size: 18px; margin: 0 0 10px; font-weight: normal; color: #fff; }
.card-divider { width: 20px; height: 1px; background: #666; margin: 10px auto; }
.card-meta { display: flex; justify-content: space-between; color: #999; font-size: 12px; }
.price { color: #d4af37; font-size: 16px; }

.footer-blue-section {
  background-color: #102a43; padding: 50px 0; text-align: center; color: rgba(255,255,255,0.6);
  border-top: 5px solid #d4af37;
}
</style>