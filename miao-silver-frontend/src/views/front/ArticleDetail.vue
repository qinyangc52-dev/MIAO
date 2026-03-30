<template>
  <div class="article-detail-page">
    <div class="nav-bar">
      <div class="nav-content">
        <div class="logo" @click="$router.push('/')">
          <span class="logo-icon">🏯</span>
          <span class="title">苗岭银韵</span>
        </div>
        <div class="back-link" @click="$router.push('/research')">
          &lt; 返回文章列表
        </div>
      </div>
    </div>

    <div class="main-content" v-if="article.id">
      <h1 class="title">{{ article.title }}</h1>
      <div class="meta">
        <span>发布时间：{{ article.createTime?.replace('T', ' ') }}</span>
        <span>作者：{{ article.author }}</span>
        <span>阅读：{{ article.views }}</span>
      </div>
      
      <div class="cover-img" v-if="article.coverImg">
        <img :src="article.coverImg" />
      </div>

      <div class="rich-content" v-html="article.content"></div>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useRoute } from 'vue-router'
import axios from 'axios'

const route = useRoute()
const article = ref({})

onMounted(() => {
  const id = route.query.id
  if(id) loadDetail(id)
})

const loadDetail = async (id) => {
  const res = await axios.get(`http://localhost:8080/sys/article/detail?id=${id}`)
  if(res.data.code === 200) {
    article.value = res.data.data
  }
}
</script>

<style scoped>
.article-detail-page { min-height: 100vh; background: #fff; font-family: "Noto Serif SC", serif; }
.nav-bar { height: 60px; border-bottom: 1px solid #eee; }
.nav-content { width: 1000px; margin: 0 auto; height: 100%; display: flex; align-items: center; justify-content: space-between; }
.logo { font-size: 18px; font-weight: bold; color: #8B0000; cursor: pointer; }
.back-link { cursor: pointer; color: #666; font-size: 14px; }
.back-link:hover { color: #8B0000; }

.main-content { width: 800px; margin: 50px auto; padding-bottom: 100px; }
.title { font-size: 32px; color: #333; margin-bottom: 20px; line-height: 1.4; }
.meta { color: #999; font-size: 13px; display: flex; gap: 30px; margin-bottom: 40px; border-bottom: 1px solid #f5f5f5; padding-bottom: 20px; }
.cover-img { margin-bottom: 40px; }
.cover-img img { width: 100%; border-radius: 4px; }

.rich-content { line-height: 2; color: #444; font-size: 16px; }
/* 让富文本里的图片自适应 */
:deep(.rich-content img) { max-width: 100%; height: auto; display: block; margin: 20px 0; }
</style>