<script setup lang="ts">
import { computed, onMounted } from "vue"
import { useProducts } from "@/composables/useProducts"
import { RouterLink } from "vue-router"
import StatCard from "@/components/stats/StatCard.vue"

const p = useProducts()

onMounted(() => {
  p.fetchProducts()
})
</script>

<template>
  <div class="p-8 bg-gray-50 min-h-screen">
    <!-- HEADER -->
    <div class="mb-6">
      <h1 class="text-3xl font-bold">Dashboard</h1>
      <p class="text-gray-500">Overview of your product inventory</p>
    </div>

    <!-- MAIN STATS -->
    <div class="space-y-6">
      <!-- Main Stats Grid -->
      <div>
        <h2 class="text-lg font-semibold mb-3">Inventory Overview</h2>
        <div class="grid grid-cols-2 md:grid-cols-4 gap-4">
          <StatCard title="Total Products" :value="p.totalProducts.value" valueClass="text-gray-900" />
          <StatCard title="Active Products" :value="p.activeProducts.value" valueClass="text-green-600" />
          <StatCard title="Inactive Products" :value="p.inactiveProducts.value" valueClass="text-gray-500" />
          <StatCard title="Categories" :value="p.totalCategories.value" valueClass="text-purple-600" />
        </div>
      </div>

      <!-- Stock Status Grid -->
      <div>
        <h2 class="text-lg font-semibold mb-3">Stock Status</h2>
        <div class="grid grid-cols-2 md:grid-cols-4 gap-4">
          <StatCard title="Well Stocked" :value="p.wellStocked.value" valueClass="text-green-600" />
          <StatCard title="Low Stock" :value="p.lowStock.value" valueClass="text-orange-600" />
          <StatCard title="Out of Stock" :value="p.outOfStock.value" valueClass="text-red-600" />
          <StatCard title="Total Stock Units" :value="p.totalStockUnits.value" valueClass="text-blue-600" />
        </div>
      </div>

      <!-- Financial Stats Grid -->
      <div>
        <h2 class="text-lg font-semibold mb-3">Financial Metrics</h2>
        <div class="grid grid-cols-2 md:grid-cols-4 gap-4">
          <StatCard title="Total Inventory Value" :value="p.totalValue.value" valueClass="text-blue-600" />
          <StatCard title="Revenue Potential" :value="p.totalRevenuePotential.value" valueClass="text-green-600" />
          <StatCard title="Average Price" :value="p.averagePrice.value" valueClass="text-indigo-600" />
          <StatCard title="Avg Stock/Product" :value="p.averageStockPerProduct.value" valueClass="text-teal-600" />
        </div>
      </div>

      <!-- Quick Actions -->
      <div>
        <h2 class="text-lg font-semibold mb-3">Quick Actions</h2>
        <div class="grid grid-cols-1 md:grid-cols-3 gap-4">
          <RouterLink
            to="/products"
            class="bg-white rounded-xl p-6 border border-gray-200 hover:border-black hover:shadow-lg transition-all cursor-pointer group"
          >
            <div class="flex items-center gap-4">
              <div class="w-12 h-12 bg-blue-100 rounded-lg flex items-center justify-center text-2xl group-hover:bg-black group-hover:text-white transition-all">
                📦
              </div>
              <div>
                <p class="font-semibold text-gray-900">Manage Products</p>
                <p class="text-sm text-gray-500">Add, edit, or delete products</p>
              </div>
            </div>
          </RouterLink>

          <RouterLink
            to="/analytics"
            class="bg-white rounded-xl p-6 border border-gray-200 hover:border-black hover:shadow-lg transition-all cursor-pointer group"
          >
            <div class="flex items-center gap-4">
              <div class="w-12 h-12 bg-green-100 rounded-lg flex items-center justify-center text-2xl group-hover:bg-black group-hover:text-white transition-all">
                📈
              </div>
              <div>
                <p class="font-semibold text-gray-900">View Analytics</p>
                <p class="text-sm text-gray-500">Financial reports and trends</p>
              </div>
            </div>
          </RouterLink>

          <RouterLink
            to="/categories"
            class="bg-white rounded-xl p-6 border border-gray-200 hover:border-black hover:shadow-lg transition-all cursor-pointer group"
          >
            <div class="flex items-center gap-4">
              <div class="w-12 h-12 bg-purple-100 rounded-lg flex items-center justify-center text-2xl group-hover:bg-black group-hover:text-white transition-all">
                🏷️
              </div>
              <div>
                <p class="font-semibold text-gray-900">Browse Categories</p>
                <p class="text-sm text-gray-500">View category breakdown</p>
              </div>
            </div>
          </RouterLink>
        </div>
      </div>

      <!-- Key Insights -->
      <div v-if="p.mostExpensiveProduct.value || p.lowestStockProduct.value">
        <h2 class="text-lg font-semibold mb-3">Key Insights</h2>
        <div class="grid grid-cols-1 md:grid-cols-2 gap-4">
          <div v-if="p.mostExpensiveProduct.value" class="bg-white rounded-xl p-4 border-l-4 border-amber-500">
            <p class="text-sm text-gray-500 mb-1">Most Expensive Product</p>
            <p class="font-bold text-lg">{{ p.mostExpensiveProduct.value.name }}</p>
            <p class="text-amber-600 font-semibold">₹{{ p.mostExpensiveProduct.value.price }}</p>
          </div>
          <div v-if="p.lowestStockProduct.value" class="bg-white rounded-xl p-4 border-l-4 border-red-500">
            <p class="text-sm text-gray-500 mb-1">Lowest Stock Product</p>
            <p class="font-bold text-lg">{{ p.lowestStockProduct.value.name }}</p>
            <p class="text-red-600 font-semibold">{{ p.lowestStockProduct.value.stock }} units left</p>
          </div>
        </div>
      </div>

      <!-- Quick Actions
      <div>
        <h2 class="text-lg font-semibold mb-3">Quick Actions</h2>
        <div class="grid grid-cols-1 md:grid-cols-3 gap-4">
          <RouterLink
            to="/products"
            class="bg-white rounded-xl p-6 border border-gray-200 hover:border-black hover:shadow-lg transition-all cursor-pointer group"
          >
            <div class="flex items-center gap-4">
              <div class="w-12 h-12 bg-blue-100 rounded-lg flex items-center justify-center text-2xl group-hover:bg-black group-hover:text-white transition-all">
                📦
              </div>
              <div>
                <p class="font-semibold text-gray-900">Manage Products</p>
                <p class="text-sm text-gray-500">Add, edit, or delete products</p>
              </div>
            </div>
          </RouterLink>

          <RouterLink
            to="/analytics"
            class="bg-white rounded-xl p-6 border border-gray-200 hover:border-black hover:shadow-lg transition-all cursor-pointer group"
          >
            <div class="flex items-center gap-4">
              <div class="w-12 h-12 bg-green-100 rounded-lg flex items-center justify-center text-2xl group-hover:bg-black group-hover:text-white transition-all">
                📈
              </div>
              <div>
                <p class="font-semibold text-gray-900">View Analytics</p>
                <p class="text-sm text-gray-500">Financial reports and trends</p>
              </div>
            </div>
          </RouterLink>

          <RouterLink
            to="/categories"
            class="bg-white rounded-xl p-6 border border-gray-200 hover:border-black hover:shadow-lg transition-all cursor-pointer group"
          >
            <div class="flex items-center gap-4">
              <div class="w-12 h-12 bg-purple-100 rounded-lg flex items-center justify-center text-2xl group-hover:bg-black group-hover:text-white transition-all">
                🏷️
              </div>
              <div>
                <p class="font-semibold text-gray-900">Browse Categories</p>
                <p class="text-sm text-gray-500">View category breakdown</p>
              </div>
            </div>
          </RouterLink>
        </div>
      </div> -->
    </div>
  </div>
</template>
