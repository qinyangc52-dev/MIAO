# 苗族银饰销售管理系统 (Miao Silver Jewelry Sales Management System)

本项目是一个前后端分离的苗族银饰在线销售与管理系统，旨在展示苗族传统银饰文化并提供便捷的购买渠道。

## 目录结构

```text
c:\Miao
├── miao-silver-backend/    # 后端项目 (Spring Boot 3 + Java 17)
│   ├── src/main/java/      # Java 源代码
│   │   └── com/xms/silver/ # 业务逻辑
│   ├── src/main/resources/ # 配置文件 (application.yml)
│   └── pom.xml             # Maven 依赖管理
├── miao-silver-frontend/   # 前端项目 (Vue 3 + Vite + Element Plus)
│   ├── src/                # 前端源代码
│   │   ├── components/     # 公共组件
│   │   ├── router/         # 路由配置
│   │   ├── stores/         # Pinia 状态管理
│   │   └── views/          # 页面视图 (前台展示 & 后台管理)
│   ├── index.html          # 入口 HTML
│   ├── package.json        # 前端依赖管理
│   └── vite.config.js      # Vite 配置
├── uploads/                # 文件上传存储目录 (商品图片等)
└── README.md               # 本文档
```

## 技术栈

### 后端
- **核心框架**: Spring Boot 3.2.4
- **持久层**: MyBatis-Plus 3.5.15
- **数据库**: MySQL
- **缓存**: Redis
- **权限校验**: JWT (jjwt 0.11.5)
- **工具库**: Lombok

### 前端
- **核心框架**: Vue 3 (Composition API)
- **构建工具**: Vite
- **UI 组件库**: Element Plus
- **状态管理**: Pinia
- **路由管理**: Vue Router
- **网络请求**: Axios
- **动画库**: Animate.css

## 主要功能模块

### 1. 前台展示模块
- **首页展示**: 轮播图、精品推荐、非遗工坊入口。
- **商品详情**: 银饰详情查看、商品分类。
- **购物车与订单**: 添加购物车、下单、查看订单列表。
- **个人中心**: 收货地址管理、收藏夹、个人信息修改。
- **文化展示**: 大师工坊、学术研究、文章详情。

### 2. 后台管理模块
- **控制面板**: 系统数据概览。
- **商品管理**: 商品列表展示、新增/编辑/删除商品。
- **订单管理**: 订单状态跟踪与处理。
- **系统设置**: 轮播图管理等。

### 3. 认证模块
- **登录注册**: 支持用户注册、管理员/用户登录（基于 JWT）。

## 运行指南

### 环境准备
- JDK 17
- Node.js 20+
- MySQL 8.0
- Redis

### 启动后端
1. 进入 `miao-silver-backend` 目录。
2. 配置 `src/main/resources/application.yml` 中的数据库和 Redis 连接信息。
3. 运行 `mvn spring-boot:run` 或启动 `MiaoSilverApplication.java`。

### 启动前端
1. 进入 `miao-silver-frontend` 目录。
2. 运行 `npm install` 安装依赖。
3. 运行 `npm run dev` 启动开发服务器。
