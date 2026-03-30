<template>
  <div class="banner-manage">
    <div class="toolbar">
      <h3>首页轮播图管理</h3>
      <el-button type="success" @click="openDialog()">+ 新增轮播图</el-button>
    </div>

    <el-table :data="tableData" border style="margin-top: 20px">
      <el-table-column label="图片" width="200">
        <template #default="scope">
          <img :src="scope.row.imageUrl" style="height: 80px; width: 150px; object-fit: cover; border-radius: 4px;" />
        </template>
      </el-table-column>
      <el-table-column prop="title" label="主标题" />
      <el-table-column prop="subTitle" label="副标题" />
      <el-table-column prop="linkUrl" label="跳转链接" />
      <el-table-column prop="sort" label="排序权重" width="100" />
      <el-table-column label="状态" width="100">
        <template #default="scope">
          <el-tag :type="scope.row.status === 1 ? 'success' : 'info'">
            {{ scope.row.status === 1 ? '启用' : '禁用' }}
          </el-tag>
        </template>
      </el-table-column>
      <el-table-column label="操作" width="150">
        <template #default="scope">
          <el-button link type="primary" @click="openDialog(scope.row)">编辑</el-button>
          <el-button link type="danger" @click="handleDelete(scope.row.id)">删除</el-button>
        </template>
      </el-table-column>
    </el-table>

    <el-dialog v-model="dialogVisible" :title="form.id ? '编辑轮播图' : '新增轮播图'" width="500px">
      <el-form :model="form" label-width="80px">
        <el-form-item label="上传图片">
          <el-upload
            action="http://localhost:8080/file/upload"
            :show-file-list="false"
            :on-success="handleSuccess"
            class="banner-uploader"
          >
            <img v-if="form.imageUrl" :src="form.imageUrl" class="banner-img" />
            <el-icon v-else class="uploader-icon"><Plus /></el-icon>
          </el-upload>
        </el-form-item>
        <el-form-item label="主标题">
          <el-input v-model="form.title" placeholder="例如：苗族银饰·穿在身上的史书" />
        </el-form-item>
        <el-form-item label="副标题">
          <el-input v-model="form.subTitle" placeholder="例如：国家级非遗保护项目" />
        </el-form-item>
        <el-form-item label="跳转链接">
          <el-input v-model="form.linkUrl" placeholder="点击后跳转的地址(可不填)" />
        </el-form-item>
        <el-form-item label="排序权重">
          <el-input-number v-model="form.sort" :min="0" placeholder="数字越大越靠前" />
        </el-form-item>
        <el-form-item label="状态">
          <el-switch v-model="form.status" :active-value="1" :inactive-value="0" active-text="启用" />
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="dialogVisible = false">取消</el-button>
        <el-button type="primary" @click="save">保存</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, reactive, onMounted } from 'vue'
import axios from 'axios'
import { Plus } from '@element-plus/icons-vue'
import { ElMessage, ElMessageBox } from 'element-plus'

const tableData = ref([])
const dialogVisible = ref(false)
const form = reactive({
  id: null,
  title: '',
  subTitle: '',
  imageUrl: '',
  linkUrl: '',
  sort: 0,
  status: 1
})

onMounted(() => fetchData())

const fetchData = async () => {
  // 后台查所有（不传status）
  const res = await axios.get('http://localhost:8080/sys/banner/list')
  if (res.data.code === 200) tableData.value = res.data.data
}

const handleSuccess = (res) => {
  form.imageUrl = res.data
}

const openDialog = (row) => {
  if (row) Object.assign(form, row)
  else {
    form.id = null
    form.title = ''
    form.subTitle = ''
    form.imageUrl = ''
    form.linkUrl = ''
    form.sort = 0
    form.status = 1
  }
  dialogVisible.value = true
}

const save = async () => {
  if(!form.imageUrl) return ElMessage.warning('请上传图片')
  await axios.post('http://localhost:8080/sys/banner/save', form)
  ElMessage.success('保存成功')
  dialogVisible.value = false
  fetchData()
}

const handleDelete = (id) => {
  ElMessageBox.confirm('确认删除?', '提示').then(async () => {
    await axios.delete(`http://localhost:8080/sys/banner/${id}`)
    ElMessage.success('删除成功')
    fetchData()
  })
}
</script>

<style scoped>
.banner-uploader .el-upload { border: 1px dashed #d9d9d9; border-radius: 6px; cursor: pointer; position: relative; overflow: hidden; }
.banner-uploader .el-upload:hover { border-color: #409EFF; }
.uploader-icon { font-size: 28px; color: #8c939d; width: 300px; height: 150px; line-height: 150px; text-align: center; border: 1px dashed #ddd;}
.banner-img { width: 300px; height: 150px; object-fit: cover; display: block; }
</style>