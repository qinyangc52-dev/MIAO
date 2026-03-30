<template>
  <div class="collection-container">
    <div class="nav-bar">
      <div class="nav-content">
        <div class="logo" @click="$router.push('/')">
          <span class="logo-icon">🏯</span>
          <span class="title">苗岭银韵</span>
        </div>
        <div class="menu">
          <span @click="$router.push('/')">首页</span>
          <span class="active" @click="$router.push('/collection')">藏品鉴赏</span>
          <span @click="$router.push('/master')">大师工坊</span>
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

    <div class="main-body">
      <div class="category-sidebar">
        <div class="sidebar-title">藏品分类</div>
        <ul class="cat-list">
          <li :class="{ active: currentCategory === null }" @click="selectCategory(null)">
            全部藏品
          </li>
          <li :class="{ active: currentCategory === 1 }" @click="selectCategory(1)">苗族头饰</li>
          <li :class="{ active: currentCategory === 2 }" @click="selectCategory(2)">银项圈/颈饰</li>
          <li :class="{ active: currentCategory === 3 }" @click="selectCategory(3)">手镯/手环</li>
          <li :class="{ active: currentCategory === 4 }" @click="selectCategory(4)">银衣/服饰</li>
          <li :class="{ active: currentCategory === 5 }" @click="selectCategory(5)">生活器皿</li>
        </ul>
      </div>

      <div class="product-list-area">
        <div class="search-bar">
          <el-input 
            v-model="searchKeyword" 
            placeholder="搜索藏品名称..." 
            class="search-input"
            @keyup.enter="fetchData"
          >
            <template #append>
              <el-button @click="fetchData"><el-icon><Search /></el-icon></el-button>
            </template>
          </el-input>
        </div>

        <div v-if="loading" class="loading-box">
          <el-icon class="is-loading"><Loading /></el-icon> 正在从库房搬运藏品...
        </div>

        <div v-else-if="productList.length === 0" class="empty-box">
          <el-empty description="暂无该类藏品" />
        </div>

        <div v-else class="products-grid">
          <div v-for="item in productList" :key="item.id" class="collection-card" @click="goDetail(item.id)">
            <div class="img-wrapper">
              <img :src="item.mainImage" loading="lazy" />
              <div class="hover-info">
                <span>查看详情</span>
              </div>
            </div>
            <div class="info">
              <div class="name">{{ item.name }}</div>
              <div class="price">¥ {{ item.price }}</div>
            </div>
          </div>
        </div>

        <div class="pagination-box" v-if="total > 0">
          <el-pagination
            background
            layout="prev, pager, next"
            :total="total"
            :page-size="pageSize"
            @current-change="handlePageChange"
          />
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import axios from 'axios'
import { Search, Loading } from '@element-plus/icons-vue'

const router = useRouter()

const productList = ref([])
const loading = ref(false)
const total = ref(0)
const currentPage = ref(1)
const pageSize = ref(12) 

const currentCategory = ref(null) 
const searchKeyword = ref('')

onMounted(() => {
  fetchData()
})

const fetchData = async () => {
  loading.value = true
  try {
    const res = await axios.get('http://localhost:8080/pms/product/list', {
      params: {
        page: currentPage.value,
        size: pageSize.value,
        name: searchKeyword.value,
        categoryId: currentCategory.value
      }
    })
    if (res.data.code === 200) {
      productList.value = res.data.data.records
      total.value = res.data.data.total
    }
  } catch (error) {
    console.error(error)
  } finally {
    loading.value = false
  }
}

const selectCategory = (id) => {
  currentCategory.value = id
  currentPage.value = 1
  fetchData()
}

const handlePageChange = (page) => {
  currentPage.value = page
  fetchData()
}

const goDetail = (id) => {
  router.push(`/product/detail?id=${id}`)
}
</script>

<style scoped>
.collection-container { min-height: 100vh; background-color: #f9f9f9; font-family: "Noto Serif SC", serif; }

.nav-bar { height: 60px; background: #fff; box-shadow: 0 2px 8px rgba(0,0,0,0.05); margin-bottom: 30px; }
.nav-content { width: 1200px; margin: 0 auto; height: 100%; display: flex; align-items: center; justify-content: space-between; }
.logo { font-size: 20px; font-weight: bold; color: #8B0000; cursor: pointer; display: flex; align-items: center; gap: 8px;}
.menu span { margin: 0 15px; cursor: pointer; color: #666; transition: 0.3s; }
.menu span:hover, .menu span.active { color: #8B0000; font-weight: bold; }

.main-body { width: 1200px; margin: 0 auto; display: flex; gap: 30px; padding-bottom: 50px; }

.category-sidebar { width: 200px; background: #fff; border-radius: 8px; padding: 20px 0; height: fit-content; box-shadow: 0 2px 12px rgba(0,0,0,0.03); }
.sidebar-title { font-size: 18px; font-weight: bold; text-align: center; margin-bottom: 20px; color: #333; border-bottom: 2px solid #8B0000; padding-bottom: 10px; margin: 0 20px 20px;}
.cat-list { list-style: none; padding: 0; margin: 0; }
.cat-list li { padding: 12px 30px; cursor: pointer; color: #555; transition: all 0.3s; border-left: 3px solid transparent; }
.cat-list li:hover { background-color: #f5f5f5; color: #8B0000; }
.cat-list li.active { background-color: #fff1f1; color: #8B0000; border-left-color: #8B0000; font-weight: bold; }

.product-list-area { flex: 1; }
.search-bar { margin-bottom: 20px; display: flex; justify-content: flex-end; }
.search-input { width: 300px; }

.products-grid { display: grid; grid-template-columns: repeat(3, 1fr); gap: 20px; }
.collection-card { background: #fff; border-radius: 8px; overflow: hidden; cursor: pointer; transition: transform 0.3s, box-shadow 0.3s; border: 1px solid #eee; }
.collection-card:hover { transform: translateY(-5px); box-shadow: 0 8px 20px rgba(0,0,0,0.1); }

.img-wrapper { height: 220px; position: relative; overflow: hidden; }
.img-wrapper img { width: 100%; height: 100%; object-fit: cover; transition: transform 0.5s; }
.collection-card:hover img { transform: scale(1.05); }

.hover-info { position: absolute; top: 0; left: 0; width: 100%; height: 100%; background: rgba(0,0,0,0.5); display: flex; justify-content: center; align-items: center; opacity: 0; transition: opacity 0.3s; color: #fff; font-weight: bold; letter-spacing: 2px; }
.collection-card:hover .hover-info { opacity: 1; }

.info { padding: 15px; text-align: center; }
.name { font-size: 16px; color: #333; margin-bottom: 8px; white-space: nowrap; overflow: hidden; text-overflow: ellipsis; }
.price { color: #8B0000; font-weight: bold; font-size: 18px; font-family: sans-serif; }

.pagination-box { margin-top: 40px; display: flex; justify-content: center; }
.loading-box { text-align: center; padding: 50px; color: #999; }
</style>