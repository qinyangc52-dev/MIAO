<template>
  <div class="address-container">
    <div class="nav-bar">
      <div class="nav-content">
        <div class="logo" @click="$router.push('/')">
          <span class="logo-icon">🏯</span>
          <span class="title">收货地址管理</span>
        </div>
        <div>
          <el-button link @click="$router.push('/person')">返回个人中心</el-button>
          <span style="margin:0 10px; color:#ddd">|</span>
          <el-button link @click="$router.push('/')">返回首页</el-button>
        </div>
      </div>
    </div>

    <div class="main-content">
      <el-card class="box-card">
        <template #header>
          <div class="card-header">
            <span>我的收货地址</span>
            <el-button type="primary" color="#8B0000" @click="openDialog()">+ 新增地址</el-button>
          </div>
        </template>

        <el-table :data="tableData" stripe style="width: 100%" empty-text="暂无地址，快去添加吧">
          <el-table-column prop="name" label="收货人" width="120" />
          <el-table-column prop="phone" label="手机号" width="150" />
          <el-table-column prop="address" label="详细地址" />
          <el-table-column label="操作" width="150" align="right">
            <template #default="scope">
              <el-button link type="primary" @click="openDialog(scope.row)">编辑</el-button>
              <el-button link type="danger" @click="handleDelete(scope.row.id)">删除</el-button>
            </template>
          </el-table-column>
        </el-table>
      </el-card>
    </div>

    <el-dialog v-model="dialogVisible" :title="form.id ? '编辑地址' : '新增地址'" width="500px">
      <el-form :model="form" label-width="80px">
        <el-form-item label="收货人">
          <el-input v-model="form.name" placeholder="请输入姓名" />
        </el-form-item>
        <el-form-item label="手机号">
          <el-input v-model="form.phone" placeholder="请输入联系电话" />
        </el-form-item>
        <el-form-item label="详细地址">
          <el-input type="textarea" v-model="form.address" placeholder="请输入省市区及街道门牌号" rows="3" />
        </el-form-item>
      </el-form>
      <template #footer>
        <span class="dialog-footer">
          <el-button @click="dialogVisible = false">取消</el-button>
          <el-button type="primary" color="#8B0000" @click="saveAddress">确定</el-button>
        </span>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, reactive, onMounted } from 'vue'
import axios from 'axios'
import { ElMessage, ElMessageBox } from 'element-plus'

const tableData = ref([])
const dialogVisible = ref(false)
const currentUser = ref({})

const form = reactive({
  id: null,
  userId: null,
  name: '',
  phone: '',
  address: ''
})

onMounted(() => {
  const userStr = localStorage.getItem('user')
  if (userStr) {
    currentUser.value = JSON.parse(userStr)
    fetchAddress()
  } else {
    ElMessage.warning('请先登录')
  }
})

// 获取列表
const fetchAddress = async () => {
  const res = await axios.get(`http://localhost:8080/address/list?userId=${currentUser.value.id}`)
  if (res.data.code === 200) {
    tableData.value = res.data.data
  }
}

// 打开弹窗
const openDialog = (row) => {
  if (row) {
    // 编辑模式
    Object.assign(form, row)
  } else {
    // 新增模式
    form.id = null
    form.userId = currentUser.value.id
    form.name = ''
    form.phone = ''
    form.address = ''
  }
  dialogVisible.value = true
}

// 保存
const saveAddress = async () => {
  if(!form.name || !form.phone || !form.address) {
    ElMessage.warning('请填写完整信息')
    return
  }
  
  try {
    const res = await axios.post('http://localhost:8080/address/save', form)
    if (res.data.code === 200) {
      ElMessage.success('保存成功')
      dialogVisible.value = false
      fetchAddress() // 刷新列表
    } else {
      ElMessage.error(res.data.msg)
    }
  } catch (e) {
    ElMessage.error('保存失败')
  }
}

// 删除
const handleDelete = (id) => {
  ElMessageBox.confirm('确定删除该地址吗？', '提示', { type: 'warning' }).then(async () => {
    const res = await axios.delete(`http://localhost:8080/address/${id}`)
    if (res.data.code === 200) {
      ElMessage.success('已删除')
      fetchAddress()
    }
  })
}
</script>

<style scoped>
.address-container { min-height: 100vh; background-color: #f5f7fa; }
.nav-bar { height: 60px; background: #fff; box-shadow: 0 2px 12px 0 rgba(0,0,0,0.1); margin-bottom: 30px; }
.nav-content { width: 1000px; margin: 0 auto; height: 100%; display: flex; align-items: center; justify-content: space-between; }
.logo { cursor: pointer; display: flex; align-items: center; gap: 10px; font-size: 18px; font-weight: bold; color: #8B0000; }
.main-content { width: 1000px; margin: 0 auto; }
.card-header { display: flex; justify-content: space-between; align-items: center; }
</style>