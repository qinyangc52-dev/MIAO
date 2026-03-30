<template>
  <div class="master-container">
    <div class="nav-bar">
      <div class="nav-content">
        <div class="logo" @click="$router.push('/')">
          <span class="logo-icon">🏯</span>
          <span class="title">苗岭银韵</span>
        </div>
        <div class="menu">
          <span @click="$router.push('/')">首页</span>
          <span @click="$router.push('/collection')">藏品鉴赏</span>
          <span class="active" @click="$router.push('/master')">大师工坊</span>
          <span @click="$router.push('/research')">学术研究</span>
          <span @click="$router.push('/about')">关于我们</span>
        </div>
        <div class="user-actions">
           <el-button color="#333" round size="small" style="color: white;" @click="$router.push('/cart')">
             珍宝箱
          </el-button>
        </div>
      </div>
    </div>

    <div class="hero-section">
      <div class="hero-text">
        <h1>匠心传承 · 千年银韵</h1>
        <p>每一件银饰背后，都有一位守护技艺的匠人</p>
      </div>
    </div>

    <div class="content-wrapper">
      <div class="section-title">
        <span class="cn">非遗传承人</span>
        <span class="en">INHERITOR</span>
      </div>

      <div class="master-list">
        <div v-for="(item, index) in masterList" :key="item.id" class="master-card" :class="{ 'reverse': index % 2 !== 0 }">
          <div class="master-img-box">
            <img :src="item.avatar" class="master-avatar" />
          </div>
          <div class="master-info">
            <h2 class="name">{{ item.name }}</h2>
            <div class="title-tag">{{ item.title }}</div>
            <div class="skill-row">
              <span class="label">擅长技艺：</span>
              <span class="value">{{ item.skill }}</span>
            </div>
            <div class="desc">
              {{ item.description }}
            </div>
            <el-button class="view-btn" plain round>查看代表作</el-button>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import axios from 'axios'

const masterList = ref([])

onMounted(() => {
  fetchData()
})

const fetchData = async () => {
  try {
    const res = await axios.get('http://localhost:8080/sys/craftsman/list')
    if (res.data.code === 200) {
      masterList.value = res.data.data
    }
  } catch (error) {
    console.error(error)
  }
}
</script>

<style scoped>
.master-container { min-height: 100vh; background-color: #f8f8f8; font-family: "Noto Serif SC", serif; }

/* 导航栏样式 */
.nav-bar { height: 60px; background: #fff; box-shadow: 0 2px 8px rgba(0,0,0,0.05); }
.nav-content { width: 1200px; margin: 0 auto; height: 100%; display: flex; align-items: center; justify-content: space-between; }
.logo { font-size: 20px; font-weight: bold; color: #8B0000; cursor: pointer; display: flex; align-items: center; gap: 8px;}
.menu span { margin: 0 15px; cursor: pointer; color: #666; transition: 0.3s; }
.menu span:hover, .menu span.active { color: #8B0000; font-weight: bold; border-bottom: 2px solid #8B0000; padding-bottom: 5px;}

/* 头部海报 */
.hero-section {
  height: 300px;
  background: linear-gradient(rgba(0,0,0,0.6), rgba(0,0,0,0.6)), url('https://picsum.photos/1200/400?grayscale');
  background-size: cover;
  background-position: center;
  display: flex;
  justify-content: center;
  align-items: center;
  color: #fff;
  text-align: center;
}
.hero-text h1 { font-size: 42px; margin-bottom: 10px; letter-spacing: 5px; font-weight: normal; }
.hero-text p { font-size: 16px; opacity: 0.8; letter-spacing: 2px; }

/* 内容区 */
.content-wrapper { width: 1000px; margin: 50px auto; padding-bottom: 50px; }
.section-title { text-align: center; margin-bottom: 60px; }
.section-title .cn { display: block; font-size: 28px; color: #333; margin-bottom: 5px; font-weight: bold; }
.section-title .en { font-size: 12px; color: #999; letter-spacing: 3px; }

/* 大师卡片 */
.master-card {
  display: flex;
  background: #fff;
  margin-bottom: 50px;
  box-shadow: 0 10px 30px rgba(0,0,0,0.05);
  border-radius: 4px;
  overflow: hidden;
  transition: transform 0.3s;
}
.master-card:hover { transform: translateY(-5px); }

/* 偶数个卡片反转布局 (左文右图) */
.master-card.reverse { flex-direction: row-reverse; }

.master-img-box { width: 400px; height: 350px; overflow: hidden; }
.master-avatar { width: 100%; height: 100%; object-fit: cover; transition: transform 0.5s; }
.master-card:hover .master-avatar { transform: scale(1.05); }

.master-info { flex: 1; padding: 40px; display: flex; flex-direction: column; justify-content: center; }
.name { font-size: 26px; color: #333; margin: 0 0 10px; }
.title-tag { display: inline-block; background: #8B0000; color: #fff; padding: 4px 10px; font-size: 12px; border-radius: 2px; align-self: flex-start; margin-bottom: 20px; }

.skill-row { font-size: 14px; color: #666; margin-bottom: 15px; }
.skill-row .value { color: #333; font-weight: bold; }

.desc { font-size: 14px; color: #555; line-height: 1.8; margin-bottom: 30px; text-align: justify; }

.view-btn { width: 120px; border-color: #333; color: #333; align-self: flex-start; transition: 0.3s; }
.view-btn:hover { background: #333; color: #fff; border-color: #333; }
</style>