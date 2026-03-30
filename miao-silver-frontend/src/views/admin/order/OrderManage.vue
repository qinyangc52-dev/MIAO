<template>
  <div class="order-manage">
    <div class="header">
      <h2>📦 订单管理</h2>
      <el-button @click="fetchOrders">刷新列表</el-button>
    </div>

    <el-card shadow="never">
      <el-table :data="tableData" border style="width: 100%">
        <el-table-column type="expand">
          <template #default="props">
            <div class="order-items-box">
              <p style="font-weight: bold; margin-bottom: 10px;">商品明细：</p>
              <el-table :data="props.row.orderItemList" size="small" border>
                <el-table-column label="图片" width="80">
                  <template #default="scope">
                    <img :src="scope.row.productImage" style="width: 40px; height: 40px; object-fit: cover;" />
                  </template>
                </el-table-column>
                <el-table-column prop="productName" label="商品名称" />
                <el-table-column prop="currentPrice" label="单价" width="100" />
                <el-table-column prop="quantity" label="数量" width="80" />
                <el-table-column prop="totalPrice" label="小计" width="100" />
              </el-table>
            </div>
          </template>
        </el-table-column>

        <el-table-column prop="orderNo" label="订单号" width="200" />
        <el-table-column prop="totalAmount" label="总金额" width="120">
          <template #default="scope">
            <span style="color: #f56c6c; font-weight: bold;">¥{{ scope.row.totalAmount }}</span>
          </template>
        </el-table-column>
        
        <el-table-column label="收货信息" min-width="250">
          <template #default="scope">
            {{ parseReceiver(scope.row.receiverInfo) }}
          </template>
        </el-table-column>

        <el-table-column prop="status" label="状态" width="100">
          <template #default="scope">
            <el-tag :type="getStatusType(scope.row.status)">
              {{ getStatusText(scope.row.status) }}
            </el-tag>
          </template>
        </el-table-column>

        <el-table-column prop="createTime" label="下单时间" width="180">
          <template #default="scope">
            {{ formatTime(scope.row.createTime) }}
          </template>
        </el-table-column>

        <el-table-column label="操作" width="150" fixed="right">
          <template #default="scope">
            <el-button 
              v-if="scope.row.status === 0" 
              type="primary" 
              size="small" 
              @click="handleShip(scope.row.id)"
            >
              立即发货
            </el-button>
            <el-tag v-else type="success" size="small">无需操作</el-tag>
          </template>
        </el-table-column>
      </el-table>
    </el-card>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import axios from 'axios'
import { ElMessage, ElMessageBox } from 'element-plus'

const tableData = ref([])

onMounted(() => {
  fetchOrders()
})

const fetchOrders = async () => {
  try {
    const res = await axios.get('http://localhost:8080/oms/order/admin/list')
    if (res.data.code === 200) {
      tableData.value = res.data.data
    }
  } catch (error) {
    ElMessage.error("获取订单列表失败")
  }
}

// 发货操作
const handleShip = (id) => {
  ElMessageBox.confirm('确定要为该订单发货吗？', '提示', { type: 'warning' })
    .then(async () => {
      try {
        const res = await axios.post(`http://localhost:8080/oms/order/admin/ship?orderId=${id}`)
        if (res.data.code === 200) {
          ElMessage.success('发货成功')
          fetchOrders() // 刷新列表
        }
      } catch (error) {
        ElMessage.error('操作失败')
      }
    })
    .catch(() => {})
}

// 工具：解析 JSON
const parseReceiver = (jsonStr) => {
  try {
    const obj = JSON.parse(jsonStr)
    return `${obj.name} / ${obj.phone} / ${obj.address}`
  } catch (e) {
    return jsonStr
  }
}

// 工具：状态文本
const getStatusText = (status) => {
  const map = { 0: '待发货', 1: '待发货', 2: '已发货', 3: '已完成' }
  return map[status] || '未知'
}
const getStatusType = (status) => {
  const map = { 0: 'danger', 1: 'warning', 2: 'success', 3: 'info' }
  return map[status] || ''
}

// 工具：时间格式化
const formatTime = (val) => {
  if (!val) return ''
  if (Array.isArray(val)) {
    const fix = n => n < 10 ? '0'+n : n
    return `${val[0]}-${fix(val[1])}-${fix(val[2])} ${fix(val[3])}:${fix(val[4])}`
  }
  return val
}
</script>

<style scoped>
.order-manage { padding: 20px; }
.header { display: flex; justify-content: space-between; align-items: center; margin-bottom: 20px; }
.order-items-box { padding: 10px 20px; background: #f9f9f9; }
</style>