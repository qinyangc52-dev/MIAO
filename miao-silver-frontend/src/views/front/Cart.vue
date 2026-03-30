<template>
  <div class="cart-container">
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
          <span @click="$router.push('/research')">学术研究</span>
          <span @click="$router.push('/about')">关于我们</span>
        </div>
        <div class="back-home" @click="$router.push('/')">
          <el-icon><ArrowLeft /></el-icon> 继续逛逛
        </div>
      </div>
    </div>

    <div class="cart-box">
      <div class="cart-header">
        <h2>🗳️ 我的珍宝箱</h2>
        <p>已选藏品清单</p>
      </div>

      <div v-if="cartList.length > 0">
        <el-table :data="cartList" style="width: 100%" class="custom-table">
          <el-table-column label="藏品信息" width="400">
            <template #default="scope">
              <div class="product-info">
                <img :src="scope.row.productImage" class="thumb-img" />
                <span class="p-name">{{ scope.row.productName }}</span>
              </div>
            </template>
          </el-table-column>
          
          <el-table-column label="单价" width="150">
            <template #default="scope">
              <span class="price">¥ {{ scope.row.price }}</span>
            </template>
          </el-table-column>
          
          <el-table-column prop="quantity" label="数量" width="150">
            <template #default="scope">
              <span style="font-weight: bold;">x {{ scope.row.quantity }}</span>
            </template>
          </el-table-column>
          
          <el-table-column label="小计" width="150">
            <template #default="scope">
              <span class="sub-total">¥ {{ (scope.row.price * scope.row.quantity).toFixed(2) }}</span>
            </template>
          </el-table-column>

          <el-table-column label="操作">
            <template #default="scope">
              <el-button type="danger" link @click="handleDelete(scope.row.id)">
                移除
              </el-button>
            </template>
          </el-table-column>
        </el-table>

        <div class="cart-footer">
          <div class="total-info">
            <span>共 <span class="count">{{ cartList.length }}</span> 件藏品</span>
            <span class="total-label">合计：</span>
            <span class="final-price">¥ {{ totalPrice }}</span>
          </div>
          <el-button color="#8B0000" size="large" class="checkout-btn" @click="handleCheckout">
            立即结算
          </el-button>
        </div>
      </div>

      <div v-else class="empty-cart">
        <el-icon :size="60" color="#ccc"><ShoppingCart /></el-icon>
        <p>您的珍宝箱还是空的</p>
        <el-button @click="$router.push('/collection')">去展厅看看</el-button>
      </div>
    </div>

    <el-dialog v-model="checkoutVisible" title="填写收货信息" width="500px">
      <el-form :model="orderForm" label-width="80px">
        <el-form-item label="收货人">
          <el-input v-model="orderForm.name" placeholder="请输入您的姓名" />
        </el-form-item>
        <el-form-item label="联系电话">
          <el-input v-model="orderForm.phone" placeholder="请输入手机号码" />
        </el-form-item>
        <el-form-item label="收货地址">
          <el-input type="textarea" v-model="orderForm.address" placeholder="请输入详细的配送地址" />
        </el-form-item>
        <el-alert title="注：非遗商品制作周期较长，请耐心等待发货" type="info" :closable="false" show-icon />
      </el-form>
      <template #footer>
        <span class="dialog-footer">
          <el-button @click="checkoutVisible = false">取消</el-button>
          <el-button type="primary" color="#8B0000" :loading="loading" @click="submitOrder">
            确认支付 ¥{{ totalPrice }}
          </el-button>
        </span>
      </template>
    </el-dialog>

  </div>
</template>

<script setup>
import { ref, computed, reactive, onMounted } from 'vue'
import axios from 'axios'
import { ElMessage, ElMessageBox } from 'element-plus'
import { ArrowLeft, ShoppingCart } from '@element-plus/icons-vue'
import { useRouter } from 'vue-router'

const router = useRouter()
const cartList = ref([])
const checkoutVisible = ref(false)
const loading = ref(false)

// 订单表单数据
const orderForm = reactive({
  name: '',
  phone: '',
  address: ''
})

// 计算总价
const totalPrice = computed(() => {
  let total = 0
  cartList.value.forEach(item => {
    total += item.price * item.quantity
  })
  return total.toFixed(2)
})

onMounted(() => {
  fetchCart()
})

// 1. 获取购物车数据
const fetchCart = async () => {
  const userStr = localStorage.getItem('user')
  if (!userStr) {
    ElMessage.warning('请先登录')
    router.push('/login')
    return
  }
  const user = JSON.parse(userStr)

  try {
    // ✅ 接口地址修正：/oms/cart/list
    const res = await axios.get(`http://localhost:8080/oms/cart/list?userId=${user.id}`)
    if (res.data.code === 200) {
      cartList.value = res.data.data
    }
  } catch (error) {
    console.error(error)
    ElMessage.error('获取购物车失败')
  }
}

// 2. 删除购物车商品
const handleDelete = (id) => {
  ElMessageBox.confirm('确定要移出这件藏品吗？', '提示', { type: 'warning' })
    .then(async () => {
      try {
        // ✅ 接口地址修正：/oms/cart/delete
        const res = await axios.get(`http://localhost:8080/oms/cart/delete?id=${id}`)
        if (res.data.code === 200) {
          ElMessage.success('已移除')
          fetchCart()
        }
      } catch (error) {
        ElMessage.error('删除失败')
      }
    })
    .catch(() => {})
}

// 3. 点击结算按钮
const handleCheckout = () => {
  if (cartList.value.length === 0) {
    return ElMessage.warning('购物车是空的，快去选购吧')
  }
  checkoutVisible.value = true // 打开弹窗
}

// 4. 提交订单
const submitOrder = async () => {
  // 简单校验
  if (!orderForm.name || !orderForm.phone || !orderForm.address) {
    return ElMessage.warning('请将收货信息填写完整')
  }

  const user = JSON.parse(localStorage.getItem('user'))
  loading.value = true

  try {
    // ✅ 接口地址修正：/oms/order/submit
    const res = await axios.post('http://localhost:8080/oms/order/submit', {
      userId: user.id,
      name: orderForm.name,
      phone: orderForm.phone,
      address: orderForm.address
    })

    if (res.data.code === 200) {
      // 成功逻辑
      const orderNo = res.data.data
      ElMessage.success('下单成功！订单号：' + orderNo)
      checkoutVisible.value = false
      cartList.value = [] // 清空前端购物车显示
    } else {
      ElMessage.error(res.data.msg)
    }
  } catch (error) {
    console.error(error)
    ElMessage.error('下单失败，请检查后端日志')
  } finally {
    loading.value = false
  }
}
</script>

<style scoped>
.cart-container {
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
.back-home { cursor: pointer; color: #666; display: flex; align-items: center; gap: 5px; }

/* 购物车主体 */
.cart-box {
  width: 1100px;
  margin: 40px auto;
  background: #fff;
  padding: 40px;
  min-height: 500px;
  box-shadow: 0 10px 30px rgba(0,0,0,0.05);
}

.cart-header {
  border-bottom: 2px solid #8B0000;
  margin-bottom: 20px;
  padding-bottom: 10px;
}
.cart-header h2 { margin: 0; color: #333; }
.cart-header p { margin: 5px 0 0; color: #999; font-size: 12px; }

/* 表格样式微调 */
.product-info {
  display: flex;
  align-items: center;
  gap: 15px;
}
.thumb-img {
  width: 80px;
  height: 80px;
  object-fit: cover;
  border: 1px solid #eee;
}
.p-name { font-weight: bold; color: #333; }
.price { color: #666; }
.sub-total { color: #8B0000; font-weight: bold; font-size: 16px; }

/* 底部结算 */
.cart-footer {
  margin-top: 30px;
  padding: 20px;
  background: #f9f9f9;
  display: flex;
  justify-content: flex-end;
  align-items: center;
  gap: 30px;
}
.total-info { font-size: 16px; }
.total-info .count { color: #8B0000; font-weight: bold; margin: 0 5px; }
.total-label { margin-left: 20px; }
.final-price { font-size: 32px; color: #8B0000; font-weight: bold; }
.checkout-btn { width: 180px; font-size: 18px; letter-spacing: 2px; }

/* 空状态 */
.empty-cart {
  text-align: center;
  padding: 80px 0;
  color: #ccc;
}
.empty-cart p { margin: 20px 0; }
</style>