<template>
  <div class="order-container">
    <div class="nav-bar">
      <div class="nav-content">
        <div class="logo" @click="$router.push('/')" style="cursor: pointer;">
          <span class="logo-icon">🏯</span>
          <div class="logo-text">
            <span class="title">苗岭银韵博物馆</span>
            <span class="subtitle">MIAO SILVER MUSEUM</span>
          </div>
        </div>
        <div class="back-home" @click="$router.push('/')">
          <el-icon><ArrowLeft /></el-icon> 返回展厅
        </div>
      </div>
    </div>

    <div class="main-content">
      <div class="page-header">
        <h2>📜 藏品征集记录</h2>
        <p>我的订单历史</p>
      </div>

      <div v-if="orderList.length > 0" class="order-list">
        <el-card v-for="order in orderList" :key="order.id" class="order-card" shadow="hover">
          <template #header>
            <div class="card-header">
              <div class="header-left">
                <span class="order-no">订单号：{{ order.orderNo }}</span>
                <span class="order-time">{{ formatTime(order.createTime) }}</span>
              </div>
              <el-tag :type="getStatusType(order.status)" effect="dark" round>
                {{ getStatusText(order.status) }}
              </el-tag>
            </div>
          </template>

          <div class="order-items">
            <div v-for="item in order.orderItemList" :key="item.id" class="item-row">
              <img :src="item.productImage" class="thumb" />
              <div class="info">
                <p class="name">{{ item.productName }}</p>
                <div class="price-line">
                  <span class="price">¥ {{ item.currentPrice }}</span>
                  <span class="qty">x {{ item.quantity }}</span>
                </div>
              </div>
            </div>
          </div>

          <div class="card-footer">
            <div class="receiver-info">
               <el-icon><Location /></el-icon>
               <span class="text">{{ parseReceiver(order.receiverInfo) }}</span>
            </div>
            <div class="total-section">
              <span class="label">实付金额：</span>
              <span class="amount">¥ {{ order.totalAmount }}</span>
            </div>
          </div>
        </el-card>
      </div>

      <div v-else class="empty-state">
        <el-empty description="您还没有收藏任何藏品" />
        <el-button color="#8B0000" @click="$router.push('/')">去展厅逛逛</el-button>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import axios from 'axios'
import { ArrowLeft, Location } from '@element-plus/icons-vue'
import { ElMessage } from 'element-plus'

const orderList = ref([])

onMounted(() => {
  fetchOrders()
})

// 获取订单数据
const fetchOrders = async () => {
  const userStr = localStorage.getItem('user')
  if (!userStr) return // 没登录就不查了
  
  const user = JSON.parse(userStr)

  try {
    const res = await axios.get(`http://localhost:8080/oms/order/list?userId=${user.id}`)
    if (res.data.code === 200) {
      orderList.value = res.data.data
    }
  } catch (error) {
    console.error(error)
    ElMessage.error('获取订单记录失败')
  }
}

// 解析收货信息 (JSON -> 字符串)
const parseReceiver = (jsonStr) => {
  if (!jsonStr) return '无收货信息'
  try {
    // 尝试解析 JSON {"name":"...","phone":"...","address":"..."}
    const obj = JSON.parse(jsonStr)
    return `${obj.name} (${obj.phone}) | ${obj.address}`
  } catch (e) {
    // 如果解析失败（旧数据），直接返回原字符串
    return jsonStr
  }
}

// 格式化时间
const formatTime = (val) => {
  if (!val) return ''
  // 处理 Java LocalDateTime 数组 [2025, 12, 20, 14, 30, 25]
  if (Array.isArray(val)) {
    const fix = (num) => (num < 10 ? '0' + num : num)
    return `${val[0]}-${fix(val[1])}-${fix(val[2])} ${fix(val[3])}:${fix(val[4])}`
  }
  return val.replace('T', ' ')
}

// 订单状态字典
const getStatusText = (status) => {
  const map = { 0: '待发货', 1: '已发货', 2: '已完成', 3: '已取消' }
  return map[status] || '处理中'
}
const getStatusType = (status) => {
  const map = { 0: 'warning', 1: 'primary', 2: 'success', 3: 'info' }
  return map[status] || ''
}
</script>

<style scoped>
.order-container {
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
.back-home { cursor: pointer; color: #666; display: flex; align-items: center; gap: 5px; }
.back-home:hover { color: #8B0000; }

/* 页面主体 */
.main-content {
  width: 1000px;
  margin: 40px auto;
}
.page-header {
  text-align: center;
  margin-bottom: 30px;
  border-bottom: 1px solid #ddd;
  padding-bottom: 15px;
}
.page-header h2 { margin: 0; color: #333; }
.page-header p { margin: 5px 0 0; color: #999; font-size: 14px; }

/* 订单卡片 */
.order-card {
  margin-bottom: 20px;
  border: 1px solid #e0e0e0;
}
.card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
}
.order-no { font-weight: bold; margin-right: 15px; color: #333; }
.order-time { color: #999; font-size: 12px; }

/* 商品行 */
.item-row {
  display: flex;
  gap: 15px;
  padding: 15px 0;
  border-bottom: 1px dashed #eee;
}
.item-row:last-child { border-bottom: none; }

.thumb {
  width: 70px;
  height: 70px;
  object-fit: cover;
  border: 1px solid #eee;
  border-radius: 4px;
}
.info { flex: 1; }
.name { font-weight: bold; color: #444; margin: 0 0 5px; }
.price-line { font-size: 14px; color: #666; }
.price { color: #8B0000; margin-right: 10px; }
.qty { color: #999; }

/* 底部汇总 */
.card-footer {
  background: #fafafa;
  padding: 15px;
  display: flex;
  justify-content: space-between;
  align-items: center;
  border-top: 1px solid #eee;
  margin-top: 10px;
}
.receiver-info {
  display: flex;
  align-items: center;
  gap: 5px;
  color: #666;
  font-size: 13px;
  max-width: 600px;
}
.total-section .label { font-size: 14px; }
.total-section .amount { font-size: 20px; color: #8B0000; font-weight: bold; }

.empty-state { padding: 60px 0; text-align: center; }
</style>