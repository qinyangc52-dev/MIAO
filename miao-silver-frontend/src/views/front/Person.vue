<template>
  <div class="person-container">
    <div class="nav-bar">
      <div class="nav-content">
        <div class="logo" @click="$router.push('/')">
          <span class="logo-icon">🏯</span>
          <span class="title">个人中心 · Personal Center</span>
        </div>
        <el-button link style="color: #666" @click="$router.push('/')">返回首页</el-button>
      </div>
    </div>

    <div class="main-content">
      <el-row :gutter="20">
        <el-col :span="8">
          <el-card class="box-card user-card">
            <div class="avatar-box">
              <el-upload
                class="avatar-uploader"
                action="http://localhost:8080/file/upload"
                :show-file-list="false"
                :on-success="handleAvatarSuccess"
                :before-upload="beforeAvatarUpload"
              >
                <img v-if="form.avatar" :src="form.avatar" class="avatar" />
                <el-icon v-else class="avatar-uploader-icon"><Plus /></el-icon>
                <div class="upload-tip">点击图片更换头像</div>
              </el-upload>
            </div>
            <div class="user-intro">
              <h3>{{ form.nickname || '未设置昵称' }}</h3>
              <p>账号：{{ form.username }}</p>
              <el-tag type="danger" effect="dark" round>
                {{ form.role === 'ADMIN' ? '超级管理员' : '银饰藏家' }}
              </el-tag>
            </div>
          </el-card>
        </el-col>

        <el-col :span="16">
          <el-card class="box-card form-card">
            <template #header>
              <div class="card-header">
                <span>编辑资料</span>
              </div>
            </template>
            
            <el-form :model="form" label-width="80px" size="large">
              <el-form-item label="昵称">
                <el-input v-model="form.nickname" placeholder="给自己起个好听的名字" />
              </el-form-item>
              
              <el-form-item label="手机号">
                <el-input v-model="form.phone" placeholder="绑定手机号" />
              </el-form-item>
              
              <el-form-item label="邮箱">
                <el-input v-model="form.email" placeholder="绑定邮箱" />
              </el-form-item>
              
              <el-form-item label="密码">
                <el-input v-model="form.password" show-password placeholder="不修改请留空" />
              </el-form-item>

              <el-form-item>
                <el-button type="primary" color="#8B0000" @click="save">保存修改</el-button>
                <el-button type="success" plain @click="$router.push('/address/list')">管理收货地址</el-button>
              </el-form-item>
            </el-form>
          </el-card>
        </el-col>
      </el-row>
    </div>
  </div>
</template>

<script setup>
import { ref, reactive, onMounted } from 'vue'
import { Plus } from '@element-plus/icons-vue' // 记得引入图标
import axios from 'axios'
import { ElMessage } from 'element-plus'

const form = reactive({
  id: '',
  username: '',
  password: '',
  nickname: '',
  phone: '',
  email: '',
  avatar: '',
  role: ''
})

onMounted(() => {
  loadUser()
})

// 1. 加载当前用户信息
const loadUser = () => {
  const userStr = localStorage.getItem('user')
  if (userStr) {
    const user = JSON.parse(userStr)
    // 把缓存里的数据填入表单
    Object.assign(form, user)
  }
}

// 2. 头像上传成功的回调
const handleAvatarSuccess = (res) => {
  if (res.code === 200) {
    // res.data 就是后端返回的图片链接 (http://localhost:8080/files/xxx.jpg)
    form.avatar = res.data
    ElMessage.success('头像上传成功，记得点保存哦')
  } else {
    ElMessage.error('上传失败')
  }
}

// 上传前校验
const beforeAvatarUpload = (rawFile) => {
  if (rawFile.type !== 'image/jpeg' && rawFile.type !== 'image/png') {
    ElMessage.error('头像必须是 JPG 或 PNG 格式!')
    return false
  }
  if (rawFile.size / 1024 / 1024 > 2) {
    ElMessage.error('头像大小不能超过 2MB!')
    return false
  }
  return true
}

// 3. 保存修改
const save = async () => {
  try {
    const res = await axios.put('http://localhost:8080/user/update', form)
    if (res.data.code === 200) {
      ElMessage.success('保存成功')
      
      // 更新浏览器缓存里的用户信息
      localStorage.setItem('user', JSON.stringify(res.data.data))
    } else {
      ElMessage.error(res.data.msg)
    }
  } catch (error) {
    ElMessage.error('保存失败')
  }
}
</script>

<style scoped>
.person-container {
  min-height: 100vh;
  background-color: #f5f7fa;
  background-image: linear-gradient(0deg, #f5f7fa 0%, #e4e7ed 100%);
}

.nav-bar {
  height: 60px;
  background: #fff;
  box-shadow: 0 2px 12px 0 rgba(0,0,0,0.1);
  margin-bottom: 30px;
}
.nav-content {
  width: 1000px;
  margin: 0 auto;
  height: 100%;
  display: flex;
  align-items: center;
  justify-content: space-between;
}
.logo { cursor: pointer; display: flex; align-items: center; gap: 10px; font-size: 18px; font-weight: bold; color: #333; }

.main-content {
  width: 1000px;
  margin: 0 auto;
  padding-bottom: 50px;
}

/* 头像区域样式 */
.user-card { text-align: center; padding: 30px 0; }
.avatar-box { margin-bottom: 20px; }
.avatar-uploader .el-upload {
  border: 1px dashed #d9d9d9;
  border-radius: 50%; /* 圆形头像 */
  cursor: pointer;
  position: relative;
  overflow: hidden;
  transition: var(--el-transition-duration-fast);
}
.avatar-uploader .el-upload:hover { border-color: #8B0000; }
.avatar-uploader-icon {
  font-size: 28px;
  color: #8c939d;
  width: 120px;
  height: 120px;
  line-height: 120px;
  text-align: center;
  border: 2px dashed #ddd;
  border-radius: 50%;
}
.avatar {
  width: 120px;
  height: 120px;
  display: block;
  border-radius: 50%;
  object-fit: cover;
}
.upload-tip { font-size: 12px; color: #999; margin-top: 10px; }

.user-intro h3 { margin: 10px 0; color: #333; }
.user-intro p { color: #666; font-size: 14px; margin-bottom: 15px; }

.form-card { min-height: 400px; }
</style>