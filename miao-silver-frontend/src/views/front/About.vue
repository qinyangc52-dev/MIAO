<template>
  <div class="about-container">
    <div class="nav-bar">
      <div class="nav-content">
        <div class="logo" @click="$router.push('/')">
          <span class="logo-icon">🏯</span>
          <span class="title">苗岭银韵</span>
        </div>
        <div class="menu">
          <span @click="$router.push('/')">首页</span>
          <span @click="$router.push('/collection')">藏品鉴赏</span>
          <span @click="$router.push('/master')">大师工坊</span>
          <span @click="$router.push('/research')">学术研究</span>
          <span class="active" @click="$router.push('/about')">关于我们</span>
        </div>
        <div class="user-actions">
           <el-button color="#8B0000" round size="small" style="color: white;" @click="$router.push('/cart')">
             珍宝箱
          </el-button>
        </div>
      </div>
    </div>

    <div class="hero-section">
      <div class="hero-overlay"></div>
      <div class="hero-content">
        <div class="hero-icon">
          <img src="https://picsum.photos/100/100?grayscale&blur=1" alt="苗族图腾" />
        </div>
        <h1>源起 · 苗岭银韵</h1>
        <div class="hero-subtitle">MIAO SILVER MUSEUM</div>
        <p class="hero-desc">
          守护千年非遗技艺，传承民族文化瑰宝。<br>
          每一件银饰，都是穿在身上的无字史书。
        </p>
      </div>
    </div>

    <div class="intro-section">
      <div class="intro-bg-pattern"></div>
      <div class="intro-container">
        <div class="intro-image-box">
          <img src="https://picsum.photos/600/800?grayscale" alt="匠人精神" class="intro-img" />
          <div class="intro-border"></div>
        </div>
        <div class="intro-text-box">
          <div class="red-tag">馆长寄语</div>
          <h2>守护千年的叮当声</h2>
          <div class="intro-divider"></div>
          <p>
            苗岭银韵博物馆坐落于美丽的黔东南，这里是世界苗族银饰文化的中心。我们不仅是在展示精美的银器，更是在守护一种濒临失传的文化语言。
          </p>
          <p>
            在这里，您可以近距离感受“以银为史，以银为歌”的民族史诗。我们致力于通过数字化与实物陈列相结合，让古老的非遗技艺在现代社会焕发新生。
          </p>
          <div class="signature-box">
            <div class="signature-text">
              <span class="name">龙馆长</span>
              <span class="title">国家级非遗传承人</span>
            </div>
            <div class="seal">苗岭<br>银韵</div>
          </div>
        </div>
      </div>
    </div>

    <div class="craft-section">
      <div class="section-header">
        <h2>千锤百炼 · 始成银韵</h2>
        <div class="header-subtitle">THE ART OF SILVER FORGING</div>
      </div>
      <div class="craft-steps">
        <div class="step-item">
          <div class="step-icon-box">
            <el-icon><MostlyCloudy /></el-icon>
          </div>
          <h3>熔炼</h3>
          <p>化银为水，去除杂质，<br>是为纯净之始。</p>
        </div>
        <div class="step-divider">
          <el-icon><ArrowRight /></el-icon>
        </div>
        <div class="step-item">
          <div class="step-icon-box">
            <el-icon><Tools /></el-icon>
          </div>
          <h3>锻打</h3>
          <p>千次捶打，延展成片，<br>注入匠人温度。</p>
        </div>
        <div class="step-divider">
          <el-icon><ArrowRight /></el-icon>
        </div>
        <div class="step-item">
          <div class="step-icon-box">
            <el-icon><EditPen /></el-icon>
          </div>
          <h3>錾刻</h3>
          <p>以刀代笔，精雕细琢，<br>绘就民族史诗。</p>
        </div>
        <div class="step-divider">
          <el-icon><ArrowRight /></el-icon>
        </div>
        <div class="step-item">
          <div class="step-icon-box">
            <el-icon><MagicStick /></el-icon>
          </div>
          <h3>洗银</h3>
          <p>酸洗抛光，光亮如雪，<br>重现银饰辉煌。</p>
        </div>
      </div>
    </div>

    <div class="visit-section">
      <div class="visit-container">
        <div class="visit-item">
          <div class="visit-icon"><el-icon><LocationInformation /></el-icon></div>
          <h3>场馆地址</h3>
          <p>贵州省黔东南苗族侗族自治州<br>雷山县西江千户苗寨景区</p>
        </div>
        <div class="visit-divider"></div>
        <div class="visit-item">
          <div class="visit-icon"><el-icon><Timer /></el-icon></div>
          <h3>开馆时间</h3>
          <p>周二至周日 09:00 - 17:00<br>(周一闭馆，节假日除外)</p>
        </div>
        <div class="visit-divider"></div>
        <div class="visit-item">
          <div class="visit-icon"><el-icon><Phone /></el-icon></div>
          <h3>联系我们</h3>
          <p>参观预约：0855-8888888<br>商务合作：contact@miaosilver.com</p>
        </div>
      </div>
    </div>

    <div class="footer">
      <div class="footer-pattern"></div>
      <p>© 2025 苗岭银韵博物馆 | 国家级非物质文化遗产保护项目</p>
    </div>
  </div>
</template>

<script setup>
// 引入需要的图标
import { MostlyCloudy, Tools, EditPen, MagicStick, ArrowRight, LocationInformation, Timer, Phone } from '@element-plus/icons-vue'
</script>

<style scoped>
/* --- 全局样式与变量定义 --- */
:root {
  --miao-red: #8B0000;       /* 深红色，用于强调和背景 */
  --miao-blue: #2c3e50;      /* 深蓝色/深灰色，用于背景和深沉色块 */
  --miao-gold: #d4af37;      /* 古铜金，用于标题和装饰元素 */
  --miao-cream: #f4f4f4;     /* 米白色，用于背景图案和浅色文字 */
  --text-dark: #333333;      /* 深色文字 */
  --text-light: #ffffff;     /* 浅色文字 */
}

.about-container {
  min-height: 100vh;
  background-color: #fff;
  /* 使用更有传统韵味的衬线字体 */
  font-family: "Noto Serif SC", "Songti SC", serif;
  overflow-x: hidden;
}

/* --- 1. 导航栏 (样式微调) --- */
.nav-bar { height: 60px; background: #fff; box-shadow: 0 2px 8px rgba(0,0,0,0.05); position: sticky; top: 0; z-index: 100; border-bottom: 3px solid var(--miao-red); }
.nav-content { width: 1200px; margin: 0 auto; height: 100%; display: flex; align-items: center; justify-content: space-between; }
.logo { font-size: 22px; font-weight: bold; color: var(--miao-red); cursor: pointer; display: flex; align-items: center; gap: 10px;}
.menu span { margin: 0 18px; cursor: pointer; color: #555; transition: 0.3s; font-size: 16px; }
.menu span:hover, .menu span.active { color: var(--miao-red); font-weight: bold; }

/* --- 2. 头部海报 --- */
.hero-section {
  height: 550px;
  position: relative;
  /* 使用一张大气的黑白或低饱和度照片作为背景 */
  background: url('https://picsum.photos/1920/800?grayscale&blur=2') no-repeat center center/cover;
  display: flex;
  justify-content: center;
  align-items: center;
  text-align: center;
  color: var(--text-light);
}
/* 叠加一个深红到深蓝的渐变遮罩，营造神秘感和文化厚重感 */
.hero-overlay {
  position: absolute; top: 0; left: 0; width: 100%; height: 100%;
  background: linear-gradient(45deg, rgba(44, 62, 80, 0.85), rgba(139, 0, 0, 0.75));
}
.hero-content { position: relative; z-index: 2; }
.hero-icon img {
  width: 80px; height: 80px; border-radius: 50%; border: 3px solid var(--miao-gold);
  padding: 5px; background: rgba(0,0,0,0.3); margin-bottom: 20px;
}
.hero-content h1 { font-size: 56px; margin: 0 0 10px; font-weight: normal; letter-spacing: 10px; text-shadow: 0 2px 5px rgba(0,0,0,0.5); }
.hero-subtitle { font-size: 18px; color: var(--miao-gold); letter-spacing: 5px; margin-bottom: 30px; }
.hero-desc { font-size: 20px; line-height: 1.8; opacity: 0.9; max-width: 800px; margin: 0 auto; }

/* --- 3. 馆长寄语 (图文叠压版式) --- */
.intro-section {
  padding: 120px 0;
  position: relative;
  background-color: #fdfdfd;
  overflow: hidden;
}
/* 增加一个微妙的传统纹样背景 */
.intro-bg-pattern {
  position: absolute; top: 0; left: 0; width: 100%; height: 100%;
  opacity: 0.05;
  background-image: url("data:image/svg+xml,%3Csvg width='60' height='60' viewBox='0 0 60 60' xmlns='http://www.w3.org/2000/svg'%3E%3Cg fill='none' fill-rule='evenodd'%3E%3Cg fill='%23000000' fill-opacity='1'%3E%3Cpath d='M36 34v-4h-2v4h-4v2h4v4h2v-4h4v-2h-4zm0-30V0h-2v4h-4v2h4v4h2V6h4V4h-4zM6 34v-4H4v4H0v2h4v4h2v-4h4v-2H6zM6 4V0H4v4H0v2h4v4h2V6h4V4H6z'/%3E%3C/g%3E%3C/g%3E%3C/svg%3E");
}
.intro-container {
  width: 1100px; margin: 0 auto; position: relative; min-height: 600px; display: flex; align-items: center;
}
.intro-image-box {
  position: absolute; left: 0; top: 50%; transform: translateY(-50%);
  width: 650px; height: 500px; z-index: 1;
}
.intro-img { width: 100%; height: 100%; object-fit: cover; filter: grayscale(30%); }
/* 图片的传统纹样边框装饰 */
.intro-border {
  position: absolute; top: -20px; left: -20px; right: 20px; bottom: 20px;
  border: 2px solid var(--miao-gold); opacity: 0.3; z-index: -1;
}
/* 叠加的深色文字块，参考图6的设计 */
.intro-text-box {
  position: relative; right: -550px; width: 550px;
  background-color: var(--miao-blue); /* 深蓝色背景 */
  padding: 60px; color: var(--text-light);
  box-shadow: -10px 10px 30px rgba(0,0,0,0.3);
  z-index: 2;
}
.red-tag {
  display: inline-block; background: var(--miao-red); color: #fff;
  padding: 6px 15px; font-size: 14px; margin-bottom: 25px; letter-spacing: 2px;
}
.intro-text-box h2 { font-size: 36px; margin: 0 0 20px; color: var(--miao-gold); }
.intro-divider { width: 60px; height: 3px; background: var(--miao-red); margin-bottom: 30px; }
.intro-text-box p { font-size: 16px; line-height: 2; margin-bottom: 25px; opacity: 0.9; text-align: justify; }

.signature-box {
  margin-top: 50px; display: flex; justify-content: space-between; align-items: center;
  border-top: 1px solid rgba(255,255,255,0.1); padding-top: 25px;
}
.signature-text { display: flex; flex-direction: column; }
.signature-text .name { font-size: 28px; font-family: cursive, serif; color: var(--miao-gold); margin-bottom: 5px; }
.signature-text .title { font-size: 14px; opacity: 0.7; }
/* 模拟的红色印章 */
.seal {
  width: 60px; height: 60px; background: var(--miao-red); color: #fff;
  border-radius: 4px; display: flex; justify-content: center; align-items: center;
  text-align: center; font-size: 18px; font-weight: bold; line-height: 1.2;
  border: 3px double rgba(255,255,255,0.3);
}

/* --- 4. 工艺流程 (深蓝背景) --- */
.craft-section {
  background-color: var(--miao-blue); /* 使用深蓝色背景 */
  padding: 100px 0; color: var(--text-light); text-align: center;
  background-image: url("data:image/svg+xml,%3Csvg width='20' height='20' viewBox='0 0 20 20' xmlns='http://www.w3.org/2000/svg'%3E%3Cg fill='%23d4af37' fill-opacity='0.05' fill-rule='evenodd'%3E%3Ccircle cx='3' cy='3' r='3'/%3E%3Ccircle cx='13' cy='13' r='3'/%3E%3C/g%3E%3C/svg%3E");
}
.section-header h2 { font-size: 42px; color: var(--miao-gold); margin-bottom: 15px; letter-spacing: 5px; }
.header-subtitle { font-size: 16px; color: var(--miao-cream); opacity: 0.6; letter-spacing: 3px; margin-bottom: 70px; }
.craft-steps {
  width: 1100px; margin: 0 auto; display: flex; justify-content: space-between; align-items: flex-start;
}
.step-item { flex: 1; text-align: center; padding: 0 20px; }
.step-icon-box {
  width: 100px; height: 100px; margin: 0 auto 30px;
  background: rgba(212, 175, 55, 0.1); /* 金色半透明背景 */
  border: 2px solid var(--miao-gold); border-radius: 50%;
  display: flex; justify-content: center; align-items: center;
  font-size: 40px; color: var(--miao-gold);
  transition: all 0.3s;
}
.step-item:hover .step-icon-box { background: var(--miao-gold); color: var(--miao-blue); box-shadow: 0 0 20px rgba(212, 175, 55, 0.4); }
.step-item h3 { font-size: 24px; color: var(--miao-cream); margin-bottom: 15px; }
.step-item p { font-size: 15px; color: #aaa; line-height: 1.8; }
.step-divider {
  display: flex; align-items: center; height: 100px;
  font-size: 30px; color: var(--miao-gold); opacity: 0.3;
}

/* --- 5. 参观信息 (深红背景) --- */
.visit-section {
  background-color: var(--miao-red); /* 使用深红色背景 */
  padding: 90px 0; color: var(--text-light);
  background-image: linear-gradient(rgba(139, 0, 0, 0.9), rgba(139, 0, 0, 0.9)), url('https://picsum.photos/1920/600?grayscale&blur=5');
  background-size: cover; background-attachment: fixed;
}
.visit-container {
  width: 1100px; margin: 0 auto; display: flex; justify-content: space-around; align-items: center;
}
.visit-item { text-align: center; padding: 30px; flex: 1; }
.visit-icon { font-size: 48px; color: var(--miao-gold); margin-bottom: 25px; }
.visit-item h3 { font-size: 26px; margin-bottom: 20px; color: var(--miao-cream); }
.visit-item p { font-size: 16px; line-height: 2; opacity: 0.9; }
/* 传统的竖向分隔符 */
.visit-divider {
  width: 2px; height: 120px; background: linear-gradient(to bottom, transparent, var(--miao-gold), transparent); opacity: 0.5;
}

/* --- 6. 底部版权 --- */
.footer {
  background: #1a1a1a; padding: 30px 0; text-align: center; color: #777; font-size: 13px;
  border-top: 5px solid var(--miao-gold); /* 金色顶边 */
}
</style>