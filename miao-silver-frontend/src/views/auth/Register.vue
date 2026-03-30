<template>
  <div class="register-container">
    <div class="background-overlay"></div>
    
    <div class="register-box animate__animated animate__fadeInDown">
      <div class="title-box">
        <h2>加入苗岭银韵</h2>
        <p class="subtitle">传承非遗文化 · 共享银饰之美</p>
      </div>
      
      <el-form :model="form" :rules="rules" ref="ruleFormRef" size="large" class="register-form">
        <el-form-item prop="username">
          <el-input 
            v-model="form.username" 
            placeholder="请输入账号" 
            :prefix-icon="UserIcon" 
            class="custom-input"
          />
        </el-form-item>
        
        <el-form-item prop="password">
          <el-input 
            v-model="form.password" 
            type="password" 
            placeholder="请输入密码" 
            :prefix-icon="Lock" 
            show-password 
            class="custom-input"
          />
        </el-form-item>

        <el-form-item prop="confirmPass">
          <el-input 
            v-model="form.confirmPass" 
            type="password" 
            placeholder="请再次确认密码" 
            :prefix-icon="Lock" 
            show-password 
            class="custom-input"
          />
        </el-form-item>

        <el-button type="primary" class="reg-btn" :loading="loading" @click="handleRegister" round>
          立即注册
        </el-button>

        <div class="options">
          <span @click="$router.push('/login')">已有账号？返回登录</span>
        </div>
      </el-form>
    </div>
  </div>
</template>

<script setup>
import { ref, reactive } from 'vue'
import { User as UserIcon, Lock } from '@element-plus/icons-vue'
import axios from 'axios'
import { ElMessage } from 'element-plus'
import { useRouter } from 'vue-router'
import 'animate.css'; // 引入动画库，让盒子出现时更自然

const router = useRouter()
const ruleFormRef = ref()
const loading = ref(false)

const form = reactive({
  username: '',
  password: '',
  confirmPass: ''
})

const validatePass2 = (rule, value, callback) => {
  if (value === '') {
    callback(new Error('请再次输入密码'))
  } else if (value !== form.password) {
    callback(new Error('两次输入密码不一致!'))
  } else {
    callback()
  }
}

const rules = {
  username: [{ required: true, message: '请输入用户名', trigger: 'blur' }],
  password: [{ required: true, message: '请输入密码', trigger: 'blur' }],
  confirmPass: [{ validator: validatePass2, trigger: 'blur' }]
}

const handleRegister = () => {
  ruleFormRef.value.validate(async (valid) => {
    if (valid) {
      loading.value = true
      try {
        // 这里的地址是正确的 /user/register
        const res = await axios.post('http://localhost:8080/user/register', {
          username: form.username,
          password: form.password
        })
        
        if (res.data.code === 200) {
          ElMessage.success('注册成功！请登录')
          setTimeout(() => {
            router.push('/login')
          }, 1500)
        } else {
          ElMessage.error(res.data.msg)
        }
      } catch (error) {
        ElMessage.error('注册失败，请检查网络')
      } finally {
        loading.value = false
      }
    }
  })
}
</script>

<style scoped>
.register-container {
  height: 100vh;
  display: flex;
  justify-content: center;
  align-items: center;
  position: relative;
  /* 使用一张高清的苗族图片作为背景，这里用 picsum 随机图代替，你可以换成自己的 */
  background: url('https://picsum.photos/1920/1080?random=2') no-repeat center center;
  background-size: cover;
}

/* 核心：背景磨砂叠加层 */
.background-overlay {
  position: absolute;
  top: 0; left: 0; right: 0; bottom: 0;
  background: rgba(0, 0, 0, 0.4); /* 深色半透明遮罩 */
  backdrop-filter: blur(10px); /* 关键的毛玻璃效果 */
  z-index: 1;
}

/* 注册框样式 */
.register-box {
  position: relative;
  z-index: 2; /* 确保在遮罩层之上 */
  width: 420px;
  padding: 50px 40px;
  background: rgba(255, 255, 255, 0.9); /* 半透明白色背景 */
  border-radius: 16px;
  box-shadow: 0 20px 50px rgba(0,0,0,0.3); /* 更柔和的阴影 */
  text-align: center;
}

.title-box {
  margin-bottom: 40px;
}
.title-box h2 {
  color: #333;
  margin: 0 0 10px;
  font-size: 28px;
  font-weight: 600;
}
.subtitle {
  color: #666;
  margin: 0;
  font-size: 14px;
  letter-spacing: 2px;
}

/* 表单和输入框样式微调 */
.register-form .el-form-item {
  margin-bottom: 25px;
}

/* 自定义输入框样式，使其更通透 */
:deep(.custom-input .el-input__wrapper) {
  background-color: rgba(245, 247, 250, 0.8);
  border-radius: 8px;
  box-shadow: none;
  border: 1px solid #e4e7ed;
  transition: all 0.3s;
}
:deep(.custom-input .el-input__wrapper.is-focus) {
  border-color: #8B0000;
  box-shadow: 0 0 0 2px rgba(139, 0, 0, 0.1);
}

.reg-btn {
  width: 100%;
  background-color: #8B0000; /* 苗族红 */
  border-color: #8B0000;
  margin-top: 15px;
  font-size: 16px;
  padding: 22px 0;
  transition: all 0.3s;
}
.reg-btn:hover {
  background-color: #a50000;
  border-color: #a50000;
  transform: translateY(-2px); /* 鼠标悬停时轻微上浮 */
  box-shadow: 0 5px 15px rgba(139, 0, 0, 0.3);
}

.options {
  margin-top: 25px;
  font-size: 14px;
}
.options span {
  cursor: pointer;
  color: #606266;
  transition: color 0.3s;
}
.options span:hover {
  color: #8B0000;
  text-decoration: underline;
}
</style>