import { createRouter, createWebHistory } from "vue-router"
import Dashboard from "@/views/Dashboard.vue"
import Products from "@/views/Products.vue"
import Analytics from "@/views/Analytics.vue"
import Categories from "@/views/Categories.vue"

const routes = [
  {
    path: "/",
    name: "Dashboard",
    component: Dashboard
  },
  {
    path: "/products",
    name: "Products",
    component: Products
  },
  {
    path: "/analytics",
    name: "Analytics",
    component: Analytics
  },
  {
    path: "/categories",
    name: "Categories",
    component: Categories
  }
]

export default createRouter({
  history: createWebHistory(),
  routes
})
