<template>
  <div class="product-manage">
    <div class="toolbar">
      <el-input v-model="searchKeyword" placeholder="搜索商品名称" style="width: 200px; margin-right: 10px;" />
      <el-button type="primary" @click="fetchData">查询</el-button>
      <el-button type="success" @click="openDialog()">+ 发布新商品</el-button>
    </div>

    <el-table :data="tableData" border style="width: 100%; margin-top: 20px;">
      <el-table-column prop="id" label="ID" width="60" />
      <el-table-column label="商品图片" width="100">
        <template #default="scope">
          <img :src="scope.row.mainImage" style="width: 60px; height: 60px; object-fit: cover; border-radius: 4px;" />
        </template>
      </el-table-column>
      <el-table-column prop="name" label="商品名称" show-overflow-tooltip />
      <el-table-column prop="price" label="价格" width="100">
        <template #default="scope">¥ {{ scope.row.price }}</template>
      </el-table-column>
      <el-table-column prop="stock" label="库存" width="80" />
      <el-table-column prop="material" label="材质" width="100" />
      
      <el-table-column prop="categoryId" label="分类ID" width="80" />

      <el-table-column label="标签" width="100">
        <template #default="scope">
          <el-tag v-if="scope.row.isHot === 1" type="danger" size="small" effect="dark">热门</el-tag>
        </template>
      </el-table-column>
      <el-table-column label="状态" width="100">
        <template #default="scope">
          <el-tag :type="scope.row.status === 1 ? 'success' : 'info'">
            {{ scope.row.status === 1 ? '上架中' : '已下架' }}
          </el-tag>
        </template>
      </el-table-column>
      <el-table-column label="操作" width="150" fixed="right">
        <template #default="scope">
          <el-button link type="primary" @click="openDialog(scope.row)">编辑</el-button>
          <el-button link type="danger" @click="handleDelete(scope.row.id)">删除</el-button>
        </template>
      </el-table-column>
    </el-table>

    <div class="pagination">
      <el-pagination 
        background 
        layout="prev, pager, next" 
        :total="total" 
        :page-size="pageSize"
        @current-change="handlePageChange"
      />
    </div>

    <el-dialog v-model="dialogVisible" :title="form.id ? '编辑商品' : '发布新商品'" width="700px" top="5vh">
      <el-form :model="form" label-width="100px">
        <el-row :gutter="20">
          <el-col :span="24">
            <el-form-item label="商品名称">
              <el-input v-model="form.name" placeholder="请输入商品名称" />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="副标题">
              <el-input v-model="form.subTitle" placeholder="一句话描述商品卖点" />
            </el-form-item>
          </el-col>

          <el-col :span="12">
            <el-form-item label="所属分类">
              <el-select v-model="form.categoryId" placeholder="请选择分类" style="width: 100%">
                <el-option label="苗族头饰" :value="1" />
                <el-option label="银项圈/颈饰" :value="2" />
                <el-option label="手镯/手环" :value="3" />
                <el-option label="银衣/服饰" :value="4" />
                <el-option label="生活器皿" :value="5" />
              </el-select>
            </el-form-item>
          </el-col>
          
          <el-col :span="12">
            <el-form-item label="商品价格">
              <el-input-number v-model="form.price" :precision="2" :step="10" :min="0" style="width: 100%" />
            </el-form-item>
          </el-col>

          <el-col :span="12">
            <el-form-item label="库存数量">
              <el-input-number v-model="form.stock" :min="0" style="width: 100%" />
            </el-form-item>
          </el-col>

          <el-col :span="12">
            <el-form-item label="材质">
              <el-input v-model="form.material" placeholder="例如：999足银" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="重量(克)">
              <el-input-number v-model="form.weight" :precision="2" :min="0" style="width: 100%" />
            </el-form-item>
          </el-col>

          <el-col :span="24">
            <el-form-item label="商品主图">
              <el-upload
                class="avatar-uploader"
                action="http://localhost:8080/file/upload"
                :show-file-list="false"
                :on-success="handleUploadSuccess"
              >
                <img v-if="form.mainImage" :src="form.mainImage" class="avatar" />
                <el-icon v-else class="avatar-uploader-icon"><Plus /></el-icon>
              </el-upload>
            </el-form-item>
          </el-col>

          <el-col :span="12">
            <el-form-item label="上架状态">
              <el-switch v-model="form.status" :active-value="1" :inactive-value="0" active-text="立即上架" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="是否热门">
              <el-switch v-model="form.isHot" :active-value="1" :inactive-value="0" active-text="热门推荐" />
            </el-form-item>
          </el-col>

          <el-col :span="24">
            <el-form-item label="详细介绍">
              <el-input type="textarea" v-model="form.detail" rows="4" placeholder="请输入商品的详细介绍..." />
            </el-form-item>
          </el-col>
        </el-row>
      </el-form>
      <template #footer>
        <span class="dialog-footer">
          <el-button @click="dialogVisible = false">取消</el-button>
          <el-button type="primary" @click="saveProduct">确定保存</el-button>
        </span>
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
const total = ref(0)
const currentPage = ref(1)
const pageSize = ref(10)
const searchKeyword = ref('')
const dialogVisible = ref(false)

const form = reactive({
  id: null,
  categoryId: 1, // 默认选中第一个分类
  name: '',
  subTitle: '',
  price: 0,
  stock: 100,
  weight: 0,
  material: '',
  mainImage: '',
  detail: '',
  status: 1,
  isHot: 0
})

onMounted(() => {
  fetchData()
})

const fetchData = async () => {
  const res = await axios.get('http://localhost:8080/pms/product/list', {
    params: {
      page: currentPage.value,
      size: pageSize.value,
      name: searchKeyword.value
    }
  })
  if (res.data.code === 200) {
    tableData.value = res.data.data.records
    total.value = res.data.data.total
  }
}

const handlePageChange = (val) => {
  currentPage.value = val
  fetchData()
}

const handleUploadSuccess = (res) => {
  form.mainImage = res.data
}

const openDialog = (row) => {
  if (row) {
    // 编辑：把 row 里的数据填入 form
    Object.assign(form, row)
  } else {
    // 新增：重置表单
    form.id = null
    form.categoryId = 1 // 默认 1
    form.name = ''
    form.subTitle = ''
    form.price = 99
    form.stock = 100
    form.weight = 0
    form.material = '纯银'
    form.mainImage = ''
    form.detail = ''
    form.status = 1
    form.isHot = 0
  }
  dialogVisible.value = true
}

const saveProduct = async () => {
  if (!form.name || !form.price) {
     ElMessage.warning('请至少填写商品名称和价格')
     return
  }
  
  try {
    await axios.post('http://localhost:8080/pms/product/save', form)
    ElMessage.success('保存成功')
    dialogVisible.value = false
    fetchData()
  } catch (error) {
    ElMessage.error('保存失败')
  }
}

const handleDelete = (id) => {
  ElMessageBox.confirm('确定删除该商品吗？', '警告', { type: 'warning' }).then(async () => {
    await axios.delete(`http://localhost:8080/pms/product/${id}`)
    ElMessage.success('已删除')
    fetchData()
  })
}
</script>

<style scoped>
.toolbar { background: #fff; padding: 20px; border-radius: 8px; }
.pagination { margin-top: 20px; display: flex; justify-content: flex-end; }
.avatar-uploader .el-upload { border: 1px dashed #d9d9d9; border-radius: 6px; cursor: pointer; position: relative; overflow: hidden; }
.avatar-uploader .el-upload:hover { border-color: #8B0000; }
.avatar-uploader-icon { font-size: 28px; color: #8c939d; width: 100px; height: 100px; line-height: 100px; text-align: center; }
.avatar { width: 100px; height: 100px; display: block; object-fit: cover; }
</style>