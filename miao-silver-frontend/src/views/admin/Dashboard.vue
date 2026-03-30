<template>
  <div class="dashboard-container">
    <el-row :gutter="20">
      <el-col :span="6">
        <el-card shadow="hover" class="data-card card-blue">
          <div class="card-content">
            <div class="text">
              <div class="label">总销售额</div>
              <div class="value">¥ 2,093.00</div>
            </div>
            <el-icon class="icon"><Money /></el-icon>
          </div>
        </el-card>
      </el-col>
      <el-col :span="6">
        <el-card shadow="hover" class="data-card card-green">
          <div class="card-content">
            <div class="text">
              <div class="label">总订单数</div>
              <div class="value">12</div>
            </div>
            <el-icon class="icon"><List /></el-icon>
          </div>
        </el-card>
      </el-col>
      <el-col :span="6">
        <el-card shadow="hover" class="data-card card-orange">
          <div class="card-content">
            <div class="text">
              <div class="label">商品库存</div>
              <div class="value">85</div>
            </div>
            <el-icon class="icon"><Goods /></el-icon>
          </div>
        </el-card>
      </el-col>
      <el-col :span="6">
        <el-card shadow="hover" class="data-card card-purple">
          <div class="card-content">
            <div class="text">
              <div class="label">注册用户</div>
              <div class="value">5</div>
            </div>
            <el-icon class="icon"><User /></el-icon>
          </div>
        </el-card>
      </el-col>
    </el-row>

    <el-row :gutter="20" style="margin-top: 20px;">
      <el-col :span="8">
        <el-card shadow="never" class="box-card">
          <template #header>
            <div class="card-header">
              <span>⚡ 快捷操作</span>
            </div>
          </template>
          <div class="action-buttons">
            <el-button type="primary" plain @click="$router.push('/admin/product')">发布新商品</el-button>
            <el-button type="success" plain @click="$router.push('/admin/order')">处理待发货</el-button>
            <el-button type="info" plain @click="$router.push('/')">前往前台</el-button>
          </div>
        </el-card>

        <el-card shadow="never" class="box-card" style="margin-top: 20px;">
          <template #header>
            <div class="card-header">
              <span>📢 系统公告</span>
            </div>
          </template>
          <div class="notice-list">
            <p>1. 苗族银饰文化节即将开始，请准备库存。</p>
            <p>2. 系统将于今晚 02:00 进行例行维护。</p>
            <p>3. 新增了“蜡染”分类，请及时上传新品。</p>
          </div>
        </el-card>
      </el-col>

      <el-col :span="16">
        <el-card shadow="never" class="box-card">
          <template #header>
            <div class="card-header">
              <span>📈 近七日销售趋势 (模拟数据)</span>
            </div>
          </template>
          <div class="chart-box">
            <div class="bar-item" style="height: 40%;"><span class="bar-val">周一</span></div>
            <div class="bar-item" style="height: 60%;"><span class="bar-val">周二</span></div>
            <div class="bar-item" style="height: 30%;"><span class="bar-val">周三</span></div>
            <div class="bar-item" style="height: 80%;"><span class="bar-val">周四</span></div>
            <div class="bar-item" style="height: 50%;"><span class="bar-val">周五</span></div>
            <div class="bar-item" style="height: 90%;"><span class="bar-val">周六</span></div>
            <div class="bar-item" style="height: 70%;"><span class="bar-val">周日</span></div>
          </div>
        </el-card>
      </el-col>
    </el-row>
  </div>
</template>

<script setup>
import { Money, List, Goods, User } from '@element-plus/icons-vue'
// 这里的数据目前是写死的，作为毕设展示足够了。
// 如果你想动态获取，可以调用之前的 product/list 和 order/list 接口来计算 length。
</script>

<style scoped>
.dashboard-container {
  padding: 10px;
}
/* 数据卡片样式 */
.data-card {
  color: #fff;
  border: none;
  cursor: pointer;
  transition: transform 0.3s;
}
.data-card:hover {
  transform: translateY(-5px);
}
.card-content {
  display: flex;
  justify-content: space-between;
  align-items: center;
}
.card-content .icon {
  font-size: 48px;
  opacity: 0.8;
}
.card-content .text .label {
  font-size: 14px;
  opacity: 0.9;
}
.card-content .text .value {
  font-size: 24px;
  font-weight: bold;
  margin-top: 5px;
}

/* 颜色 */
.card-blue { background: linear-gradient(135deg, #36d1dc, #5b86e5); }
.card-green { background: linear-gradient(135deg, #11998e, #38ef7d); }
.card-orange { background: linear-gradient(135deg, #fc4a1a, #f7b733); }
.card-purple { background: linear-gradient(135deg, #8e2de2, #4a00e0); }

/* 快捷操作 */
.action-buttons {
  display: flex;
  gap: 15px;
  flex-wrap: wrap;
}

/* 公告 */
.notice-list p {
  font-size: 14px;
  color: #666;
  border-bottom: 1px dashed #eee;
  padding: 10px 0;
  margin: 0;
}

/* 模拟图表 */
.chart-box {
  height: 300px;
  background: #fdfdfd;
  display: flex;
  justify-content: space-around;
  align-items: flex-end;
  padding-bottom: 20px;
  border-bottom: 2px solid #eee;
}
.bar-item {
  width: 40px;
  background-color: #409EFF;
  border-radius: 4px 4px 0 0;
  position: relative;
  transition: height 1s;
}
.bar-item:hover {
  background-color: #66b1ff;
}
.bar-val {
  position: absolute;
  bottom: -25px;
  width: 100%;
  text-align: center;
  color: #666;
  font-size: 12px;
}
</style>