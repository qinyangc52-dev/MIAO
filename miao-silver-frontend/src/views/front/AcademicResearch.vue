<template>
  <div class="research-container">
    <div class="nav-bar">
      <div class="nav-content">
        <div class="logo" @click="$router.push('/')">
          <span class="logo-icon">🏯</span>
          <span class="title">苗岭银韵</span>
        </div>
        <div class="menu">
          <span @click="$router.push('/')">首页</span>
          <span @click="$router.push('/collection')">藏品鉴赏</span>
          <span @click="$router.push('/master')">大师工坊</span>
          <span class="active">学术研究</span>
          <span @click="$router.push('/about')">关于我们</span>
        </div>
        <div class="user-actions">
           <el-button color="#333" round size="small" style="color: white;" @click="$router.push('/cart')">
             珍宝箱
          </el-button>
        </div>
      </div>
    </div>

    <div class="page-header">
      <div class="header-text">
        <h1>学术研究与文化传承</h1>
        <p>ACADEMIC RESEARCH</p>
      </div>
    </div>

    <div class="article-list-wrapper">
      <div v-for="article in articleList" :key="article.id" class="article-item" @click="goDetail(article.id)">
        <div class="cover-box">
          <img :src="article.coverImg" alt="封面" />
        </div>
        <div class="content-box">
          <h2 class="article-title">{{ article.title }}</h2>
          <div class="article-meta">
            <span><el-icon><User /></el-icon> {{ article.author }}</span>
            <span><el-icon><View /></el-icon> {{ article.views }} 阅读</span>
            <span><el-icon><Clock /></el-icon> {{ article.createTime?.substring(0,10) }}</span>
          </div>
          <p class="article-summary">{{ article.summary }}</p>
          <span class="read-more">阅读全文 &rarr;</span>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import axios from 'axios'
import { User, View, Clock } from '@element-plus/icons-vue'

const router = useRouter()
const articleList = ref([])

onMounted(() => {
  fetchArticles()
})

const fetchArticles = async () => {
  const res = await axios.get('http://localhost:8080/sys/article/list')
  if (res.data.code === 200) {
    articleList.value = res.data.data
  }
}

const goDetail = (id) => {
  router.push(`/article/detail?id=${id}`)
}
</script>

<style scoped>
.research-container { min-height: 100vh; background-color: #f4f4f4; font-family: "Noto Serif SC", serif; }

/* 导航样式复用 */
.nav-bar { height: 60px; background: #fff; box-shadow: 0 2px 8px rgba(0,0,0,0.05); }
.nav-content { width: 1200px; margin: 0 auto; height: 100%; display: flex; align-items: center; justify-content: space-between; }
.logo { font-size: 20px; font-weight: bold; color: #8B0000; cursor: pointer; display: flex; align-items: center; gap: 8px;}
.menu span { margin: 0 15px; cursor: pointer; color: #666; transition: 0.3s; }
.menu span:hover, .menu span.active { color: #8B0000; font-weight: bold; border-bottom: 2px solid #8B0000; padding-bottom: 5px;}

.page-header {
  height: 250px;
  background-color: #2b3a4d;
  color: #fff;
  display: flex;
  align-items: center;
  justify-content: center;
  text-align: center;
}
.header-text h1 { margin: 0; font-size: 32px; letter-spacing: 2px; }
.header-text p { margin-top: 10px; opacity: 0.6; letter-spacing: 5px; font-size: 14px; }

.article-list-wrapper { width: 1000px; margin: 40px auto; }
.article-item {
  background: #fff; display: flex; height: 220px; margin-bottom: 30px; cursor: pointer;
  transition: transform 0.3s, box-shadow 0.3s; border-radius: 4px; overflow: hidden;
}
.article-item:hover { transform: translateY(-5px); box-shadow: 0 10px 20px rgba(0,0,0,0.1); }

.cover-box { width: 350px; height: 100%; overflow: hidden; }
.cover-box img { width: 100%; height: 100%; object-fit: cover; transition: transform 0.5s; }
.article-item:hover .cover-box img { transform: scale(1.05); }

.content-box { flex: 1; padding: 30px; display: flex; flex-direction: column; justify-content: space-between; }
.article-title { margin: 0; color: #333; font-size: 20px; }
.article-meta { font-size: 13px; color: #999; margin: 10px 0; display: flex; gap: 20px; }
.article-meta span { display: flex; align-items: center; gap: 5px; }
.article-summary { color: #666; font-size: 14px; line-height: 1.6; margin: 0; display: -webkit-box; -webkit-line-clamp: 2; -webkit-box-orient: vertical; overflow: hidden; }
.read-more { color: #8B0000; font-weight: bold; font-size: 14px; margin-top: 10px; }
</style>