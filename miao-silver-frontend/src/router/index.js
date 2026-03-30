import { createRouter, createWebHistory } from 'vue-router'

const router = createRouter({
  history: createWebHistory(import.meta.env.BASE_URL),
  routes: [
    // ===========================
    // 1. 前台展示模块
    // ===========================
    {
      path: '/',
      name: 'home',
      component: () => import('../views/front/Home.vue')
    },
    {
      path: '/product/detail',
      name: 'product-detail',
      component: () => import('../views/front/ProductDetail.vue')
    },
    {
      path: '/cart',
      name: 'cart',
      component: () => import('../views/front/Cart.vue')
    },
    {
      path: '/order/list',
      name: 'order-list',
      component: () => import('../views/front/OrderList.vue')
    },
    {
      path: '/person',
      name: 'person',
      component: () => import('../views/front/Person.vue')
    },
    {
      path: '/address/list',
      name: 'address-list',
      component: () => import('../views/front/AddressList.vue')
    },
    {
      path: '/collection',
      name: 'collection',
      component: () => import('../views/front/Collection.vue')
    },
    {
      path: '/master',
      name: 'master',
      component: () => import('../views/front/MasterWorkshop.vue')
    },
    // ... 之前的路由
    {
      path: '/research',  // 列表页
      name: 'research',
      component: () => import('../views/front/AcademicResearch.vue')
    },
    {
      path: '/article/detail', // 详情页
      name: 'article-detail',
      component: () => import('../views/front/ArticleDetail.vue')
    },
    {
      path: '/about',
      name: 'about',
      component: () => import('../views/front/About.vue')
    },
    // ...

    // ===========================
    // 2. 认证模块
    // ===========================
    {
      path: '/login',
      name: 'login',
      component: () => import('../views/admin/Login.vue')
    },
    {
      path: '/register',
      name: 'register',
      component: () => import('../views/auth/Register.vue') 
    },

    // ===========================
    // 3. 后台管理模块
    // ===========================
    {
      path: '/admin',
      // ✅ 修正点：这里的路径改回了 components/layout
      component: () => import('../components/layout/AdminLayout.vue'),
      
      children: [
        {
          path: 'dashboard',
          name: 'admin-dashboard',
          component: () => import('../views/admin/Dashboard.vue')
        },
        {
          path: 'product',
          name: 'admin-product',
          component: () => import('../views/admin/product/ProductList.vue')
        },
        {
          path: 'order',
          name: 'admin-order',
          component: () => import('../views/admin/order/OrderManage.vue')
        },
        {
          path: 'banner', 
          name: 'admin-banner',
          component: () => import('../views/admin/sys/BannerList.vue') 
        }
      ]
    }
  ]
})

export default router