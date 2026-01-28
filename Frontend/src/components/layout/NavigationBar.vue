<script setup lang="ts">
import { RouterLink, useRoute } from "vue-router"
import { computed } from "vue"

const route = useRoute()

const isActive = (path: string) => {
  return route.path === path
}
</script>

<template>
  <nav class="bg-white border-b border-gray-200 sticky top-0 z-50">
    <div class="max-w-7xl mx-auto px-4 sm:px-6 lg:px-8">
      <div class="flex justify-between h-16">
        <!-- Logo and Brand -->
        <div class="flex items-center">
          <div class="flex-shrink-0 flex items-center">
            <h1 class="text-2xl font-bold text-gray-900">BeeGeeX</h1>
            <span class="ml-2 text-sm text-gray-500">Product Management</span>
          </div>
        </div>

        <!-- Navigation Links -->
        <div class="flex items-center space-x-1">
          <RouterLink
            to="/"
            :class="[
              'px-4 py-2 rounded-lg text-sm font-medium transition-all duration-200',
              isActive('/') 
                ? 'bg-black text-white' 
                : 'text-gray-600 hover:bg-gray-100 hover:text-gray-900'
            ]"
          >
            <div class="flex items-center gap-2">
              <span>📊</span>
              <span>Dashboard</span>
            </div>
          </RouterLink>

          <RouterLink
            to="/products"
            :class="[
              'px-4 py-2 rounded-lg text-sm font-medium transition-all duration-200',
              isActive('/products') 
                ? 'bg-black text-white' 
                : 'text-gray-600 hover:bg-gray-100 hover:text-gray-900'
            ]"
          >
            <div class="flex items-center gap-2">
              <span>📦</span>
              <span>Products</span>
            </div>
          </RouterLink>

          <RouterLink
            to="/analytics"
            :class="[
              'px-4 py-2 rounded-lg text-sm font-medium transition-all duration-200',
              isActive('/analytics') 
                ? 'bg-black text-white' 
                : 'text-gray-600 hover:bg-gray-100 hover:text-gray-900'
            ]"
          >
            <div class="flex items-center gap-2">
              <span>📈</span>
              <span>Analytics</span>
            </div>
          </RouterLink>

          <RouterLink
            to="/categories"
            :class="[
              'px-4 py-2 rounded-lg text-sm font-medium transition-all duration-200',
              isActive('/categories') 
                ? 'bg-black text-white' 
                : 'text-gray-600 hover:bg-gray-100 hover:text-gray-900'
            ]"
          >
            <div class="flex items-center gap-2">
              <span>🏷️</span>
              <span>Categories</span>
            </div>
          </RouterLink>
        </div>
      </div>
    </div>
  </nav>
</template>
