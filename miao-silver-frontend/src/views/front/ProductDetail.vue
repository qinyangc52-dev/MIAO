<template>
  <div class="detail-container">
    <div class="nav-bar">
      <div class="nav-content">
        <div class="logo" @click="$router.push('/')" style="cursor: pointer;">
          <span class="logo-icon">🏯</span>
          <div class="logo-text">
            <span class="title">苗岭银韵博物馆</span>
            <span class="subtitle">MIAO SILVER MUSEUM</span>
          </div>
        </div>
        
        <div class="menu">
          <span @click="$router.push('/')">首页</span>
          <span @click="$router.push('/collection')">藏品鉴赏</span>
          <span @click="$router.push('/master')">大师工坊</span>
          <span>学术研究</span>
          <span @click="$router.push('/about')">关于我们</span>
        </div>

        <div class="user-actions">
           <el-button color="#333" round size="small" style="color: white;" @click="$router.push('/cart')">
             珍宝箱
          </el-button>
        </div>
      </div>
    </div>

    <div class="main-content" v-if="product.id">
      <div class="detail-box">
        <div class="image-section">
          <div class="main-image-box">
            <img :src="product.mainImage" class="main-img" />
          </div>
        </div>

        <div class="info-section">
          <h1 class="product-title">{{ product.name }}</h1>
          <p class="product-subtitle">{{ product.subTitle || '苗族非遗传承人手作 · 999纯银' }}</p>
          
          <div class="price-box">
            <span class="label">藏品价值</span>
            <span class="price">¥ {{ product.price }}</span>
          </div>

          <div class="divider"></div>

          <div class="meta-info">
            <p><strong>材质：</strong> {{ product.material || '足银999 / 苗银' }}</p>
            <p><strong>重量：</strong> {{ product.weight || '0' }} 克</p>
            <p><strong>库存：</strong> {{ product.stock }} 件 (仅剩少量)</p>
          </div>

          <div class="action-buttons">
            <el-input-number v-model="quantity" :min="1" :max="product.stock" class="num-input" />
            <el-button color="#8B0000" size="large" class="buy-btn" @click="addToCart">
              <el-icon><ShoppingCart /></el-icon> 加入珍宝箱
            </el-button>
          </div>
        </div>
      </div>

      <div class="desc-section">
        <div class="section-header">
          <h3>藏品档案</h3>
        </div>
        <div class="desc-content" v-html="product.detail || '暂无详细介绍'"></div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import axios from 'axios'
import { ElMessage } from 'element-plus'
import { ShoppingCart } from '@element-plus/icons-vue'

const route = useRoute()
const router = useRouter()
const product = ref({})
const quantity = ref(1)

onMounted(() => {
  const id = route.query.id
  if (id) {
    fetchDetail(id)
  }
})

const fetchDetail = async (id) => {
  try {
    const res = await axios.get(`http://localhost:8080/pms/product/detail?id=${id}`)
    if (res.data.code === 200) {
      product.value = res.data.data
    } else {
      ElMessage.error(res.data.msg)
    }
  } catch (error) {
    ElMessage.error('获取详情失败')
  }
}

const getUser = () => {
  const userStr = localStorage.getItem('user')
  return userStr ? JSON.parse(userStr) : null
}

const addToCart = async () => {
  const user = getUser()
  if (!user) {
    ElMessage.warning('请先登录才能加入购物车')
    router.push('/login')
    return
  }

  try {
    const cartItem = {
      userId: user.id,
      productId: product.value.id,
      quantity: quantity.value
    }

    // ✅ 关键修正：这里必须是 /oms/cart/add，对应 Order 模块的 Controller
    const res = await axios.post('http://localhost:8080/oms/cart/add', cartItem)
    
    if (res.data.code === 200) {
      ElMessage.success('已成功加入珍宝箱！')
    } else {
      // 如果后端有返回具体错误信息，显示出来
      ElMessage.error(res.data.msg || '添加失败，请重试')
    }
  } catch (error) {
    console.error(error) // 在控制台打印具体错误，方便调试
    ElMessage.error('添加失败，请检查后端服务')
  }
}
</script>

<style scoped>
.detail-container {
  min-height: 100vh;
  background-color: #f5f5f5;
  font-family: "Noto Serif SC", "STSong", serif;
}

/* 顶部导航 */
.nav-bar {
  height: 70px;
  background-color: #fff;
  border-bottom: 4px solid #333;
}
.nav-content {
  width: 1200px;
  margin: 0 auto;
  height: 100%;
  display: flex;
  align-items: center;
  justify-content: space-between;
}
.logo { display: flex; align-items: center; gap: 10px; }
.logo-icon { font-size: 30px; color: #8B0000; }
.logo-text .title { font-size: 20px; font-weight: bold; }
.logo-text .subtitle { font-size: 10px; color: #666; }

/* 菜单样式 */
.menu span { margin: 0 15px; cursor: pointer; color: #666; transition: 0.3s; font-size: 16px; }
.menu span:hover { color: #8B0000; font-weight: bold; }

/* 主体内容 */
.main-content {
  width: 1100px;
  margin: 40px auto;
}

.detail-box {
  display: flex;
  gap: 50px;
  background: #fff;
  padding: 40px;
  box-shadow: 0 10px 30px rgba(0,0,0,0.05);
  border-radius: 4px;
}

.image-section { flex: 1; }
.main-image-box { width: 100%; height: 400px; border: 1px solid #eee; padding: 10px; }
.main-img { width: 100%; height: 100%; object-fit: contain; }

.info-section { flex: 1; }
.product-title { font-size: 28px; margin: 0 0 10px 0; color: #333; }
.product-subtitle { color: #888; font-size: 14px; }
.price-box { background: #f9f9f9; padding: 20px; margin: 20px 0; border-left: 4px solid #8B0000; }
.price-box .label { font-size: 14px; color: #666; margin-right: 10px; }
.price-box .price { font-size: 32px; color: #8B0000; font-weight: bold; }

.divider { height: 1px; background: #eee; margin: 20px 0; }

.meta-info p { color: #555; margin: 10px 0; font-size: 14px; }

.action-buttons { margin-top: 40px; display: flex; gap: 20px; }
.buy-btn { width: 200px; font-size: 16px; letter-spacing: 1px; }

/* 底部图文 */
.desc-section { margin-top: 30px; background: #fff; padding: 40px; min-height: 300px; }
.section-header { border-bottom: 2px solid #eee; margin-bottom: 20px; }
.section-header h3 { display: inline-block; border-bottom: 3px solid #8B0000; padding-bottom: 10px; margin-bottom: -2px; }
.desc-content { color: #666; line-height: 1.8; }
:deep(.desc-content img) { max-width: 100%; }
</style>