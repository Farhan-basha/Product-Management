<script setup lang="ts">
import { computed, onMounted } from "vue"
import { useProducts } from "@/composables/useProducts"
import StatCard from "@/components/stats/StatCard.vue"

const p = useProducts()

onMounted(() => {
  p.fetchProducts()
})

// Get category stats with product counts
const categoryStats = computed(() => {
  return Object.entries(p.categoryBreakdown.value).map(([category, count]) => {
    const categoryProducts = p.products.value.filter(prod => prod.category === category)
    
    const totalValue = categoryProducts.reduce((sum, prod) => sum + (prod.price * prod.stock), 0)
    const totalStock = categoryProducts.reduce((sum, prod) => sum + prod.stock, 0)
    const avgPrice = categoryProducts.length > 0 
      ? categoryProducts.reduce((sum, prod) => sum + prod.price, 0) / categoryProducts.length 
      : 0
    const activeCount = categoryProducts.filter(prod => prod.status === 'ACTIVE').length

    return {
      name: category,
      count,
      totalValue,
      totalStock,
      avgPrice,
      activeCount,
      inactiveCount: count - activeCount
    }
  }).sort((a, b) => b.count - a.count)
})

// Category with most products
const topCategory = computed(() => categoryStats.value[0])

// Category with highest value
const mostValuableCategory = computed(() => {
  return [...categoryStats.value].sort((a, b) => b.totalValue - a.totalValue)[0]
})
</script>

<template>
  <div class="p-8 bg-gray-50 min-h-screen">
    <!-- HEADER -->
    <div class="mb-6">
      <h1 class="text-3xl font-bold">Categories</h1>
      <p class="text-gray-500">Browse and analyze product categories</p>
    </div>

    <!-- Category Overview -->
    <div class="space-y-6">
      <!-- Summary Cards -->
      <div>
        <h2 class="text-lg font-semibold mb-3">Category Overview</h2>
        <div class="grid grid-cols-1 md:grid-cols-3 gap-4">
          <div class="bg-white rounded-xl p-6 border border-gray-200">
            <div class="flex items-center justify-between mb-4">
              <h3 class="font-semibold text-gray-900">Total Categories</h3>
              <span class="text-2xl">🏷️</span>
            </div>
            <p class="text-3xl font-bold text-purple-600">{{ p.totalCategories.value }}</p>
            <p class="text-sm text-gray-500 mt-1">Active product categories</p>
          </div>

          <div v-if="topCategory" class="bg-white rounded-xl p-6 border border-gray-200">
            <div class="flex items-center justify-between mb-4">
              <h3 class="font-semibold text-gray-900">Top Category</h3>
              <span class="text-2xl">🏆</span>
            </div>
            <p class="text-3xl font-bold text-blue-600">{{ topCategory.name }}</p>
            <p class="text-sm text-gray-500 mt-1">{{ topCategory.count }} products</p>
          </div>

          <div v-if="mostValuableCategory" class="bg-white rounded-xl p-6 border border-gray-200">
            <div class="flex items-center justify-between mb-4">
              <h3 class="font-semibold text-gray-900">Most Valuable</h3>
              <span class="text-2xl">💎</span>
            </div>
            <p class="text-3xl font-bold text-green-600">{{ mostValuableCategory.name }}</p>
            <p class="text-sm text-gray-500 mt-1">₹{{ mostValuableCategory.totalValue.toFixed(2) }} total value</p>
          </div>
        </div>
      </div>

      <!-- Category Distribution -->
      <div>
        <h2 class="text-lg font-semibold mb-3">Category Distribution</h2>
        <div class="grid grid-cols-2 md:grid-cols-4 gap-4">
          <StatCard 
            v-for="(count, category) in p.categoryBreakdown.value" 
            :key="category" 
            :title="String(category)"
            :value="count" 
            valueClass="text-gray-700" 
          />
        </div>
      </div>

      <!-- Detailed Category Stats -->
      <div>
        <h2 class="text-lg font-semibold mb-3">Detailed Category Analysis</h2>
        <div class="bg-white rounded-xl p-6">
          <div class="overflow-x-auto">
            <table class="w-full">
              <thead class="border-b-2 border-gray-200">
                <tr class="text-left text-sm text-gray-600">
                  <th class="pb-3">Category</th>
                  <th class="pb-3 text-center">Products</th>
                  <th class="pb-3 text-center">Active</th>
                  <th class="pb-3 text-center">Inactive</th>
                  <th class="pb-3 text-right">Total Stock</th>
                  <th class="pb-3 text-right">Avg Price</th>
                  <th class="pb-3 text-right">Total Value</th>
                </tr>
              </thead>
              <tbody>
                <tr 
                  v-for="category in categoryStats" 
                  :key="category.name"
                  class="border-b border-gray-100 hover:bg-gray-50"
                >
                  <td class="py-4">
                    <span class="font-semibold text-gray-900">{{ category.name }}</span>
                  </td>
                  <td class="py-4 text-center">
                    <span class="inline-flex items-center justify-center w-10 h-10 rounded-full bg-blue-100 text-blue-700 font-semibold">
                      {{ category.count }}
                    </span>
                  </td>
                  <td class="py-4 text-center">
                    <span class="inline-flex items-center justify-center w-10 h-10 rounded-full bg-green-100 text-green-700 font-semibold">
                      {{ category.activeCount }}
                    </span>
                  </td>
                  <td class="py-4 text-center">
                    <span class="inline-flex items-center justify-center w-10 h-10 rounded-full bg-gray-100 text-gray-700 font-semibold">
                      {{ category.inactiveCount }}
                    </span>
                  </td>
                  <td class="py-4 text-right">
                    <span class="font-semibold text-gray-900">{{ category.totalStock }}</span>
                    <span class="text-xs text-gray-500 ml-1">units</span>
                  </td>
                  <td class="py-4 text-right">
                    <span class="font-semibold text-indigo-600">₹{{ category.avgPrice.toFixed(2) }}</span>
                  </td>
                  <td class="py-4 text-right">
                    <span class="font-bold text-green-600">₹{{ category.totalValue.toFixed(2) }}</span>
                  </td>
                </tr>
              </tbody>
            </table>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>
