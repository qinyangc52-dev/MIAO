<template>
  <div class="login-container">
    <div class="login-box">
      <h2>苗族银饰销售管理系统</h2>
      <p class="subtitle">Miao Silver Jewelry Management</p>
      
      <el-form :model="loginForm" :rules="rules" ref="loginFormRef">
        <el-form-item prop="username">
          <el-input 
            v-model="loginForm.username" 
            placeholder="请输入账号" 
            prefix-icon="User"
            size="large"
          />
        </el-form-item>
        
        <el-form-item prop="password">
          <el-input 
            v-model="loginForm.password" 
            type="password" 
            placeholder="请输入密码" 
            prefix-icon="Lock"
            show-password
            size="large"
          />
        </el-form-item>

        <el-button type="primary" class="login-btn" :loading="loading" @click="handleLogin" size="large">
          立即登录
        </el-button>

        <div class="options">
          <el-button link type="primary" @click="$router.push('/register')">
            没有账号？立即注册
          </el-button>
        </div>

      </el-form>
    </div>
  </div>
</template>

<script setup>
import { reactive, ref } from 'vue'
import { useRouter } from 'vue-router'
import { User, Lock } from '@element-plus/icons-vue'
import { ElMessage } from 'element-plus'
import axios from 'axios'

const router = useRouter()
const loginFormRef = ref(null)
const loading = ref(false)

const loginForm = reactive({
  username: '', 
  password: ''
})

const rules = {
  username: [{ required: true, message: '请输入账号', trigger: 'blur' }],
  password: [{ required: true, message: '请输入密码', trigger: 'blur' }]
}

const handleLogin = () => {
  loginFormRef.value.validate(async (valid) => {
    if (valid) {
      loading.value = true
      try {
        // ✅ 这里的地址是正确的 /user/login
        const res = await axios.post('http://localhost:8080/user/login', { 
          username: loginForm.username, 
          password: loginForm.password 
        })
        
        if (res.data.code === 200) {
          ElMessage.success('登录成功，欢迎回来！')
          // 存用户信息
          localStorage.setItem('user', JSON.stringify(res.data.data))
          
          // 根据角色跳转
          const user = res.data.data
          if (user.role === 'ADMIN') {
             router.push('/admin/dashboard') // 管理员去后台
          } else {
             router.push('/') // 普通用户去前台
          }
        } else {
          ElMessage.error(res.data.msg)
        }
      } catch (error) {
        ElMessage.error('连接服务器失败，请检查后端是否启动')
        console.error(error)
      } finally {
        loading.value = false
      }
    }
  })
}
</script>

<style scoped>
.login-container {
  height: 100vh;
  background: linear-gradient(135deg, #2c3e50, #4ca1af);
  display: flex;
  justify-content: center;
  align-items: center;
}

.login-box {
  width: 400px;
  padding: 40px;
  background: white;
  border-radius: 10px;
  box-shadow: 0 10px 25px rgba(0,0,0,0.2);
  text-align: center;
}

h2 { color: #333; margin-bottom: 5px; }
.subtitle { color: #666; margin-bottom: 30px; font-size: 14px; }
.login-btn { width: 100%; margin-top: 10px; }

/* 新增样式的部分 */
.options {
  margin-top: 15px;
  text-align: right;
}
</style>