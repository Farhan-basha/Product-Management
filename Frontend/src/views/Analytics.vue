<script setup lang="ts">
import { onMounted } from "vue"
import { useProducts } from "@/composables/useProducts"

const p = useProducts()

onMounted(() => {
  p.fetchProducts()
})
</script>

<template>
  <div class="p-8 bg-gray-50 min-h-screen">
    <!-- HEADER -->
    <div class="mb-6">
      <h1 class="text-3xl font-bold">Analytics</h1>
      <p class="text-gray-500">Financial reports and performance trends</p>
    </div>

    <!-- Weekly Financial Report -->
    <div class="space-y-6">
      <div>
        <h2 class="text-lg font-semibold mb-3">📊 Weekly Financial Report</h2>

        <!-- Current vs Last Week Comparison -->
        <div class="bg-gradient-to-r from-blue-50 to-indigo-50 rounded-xl p-6 mb-4">
          <div class="flex justify-between items-center mb-4">
            <h3 class="text-lg font-semibold text-gray-800">This Week Performance</h3>
            <span class="text-sm text-gray-600">vs Last Week</span>
          </div>

          <div class="grid grid-cols-2 md:grid-cols-4 gap-4">
            <!-- Products Added -->
            <div class="bg-white rounded-lg p-4 shadow-sm">
              <p class="text-xs text-gray-500 mb-1">Products Added</p>
              <p class="text-2xl font-bold text-gray-900">{{ p.currentWeekData.value.productsAdded }}</p>
              <div class="flex items-center mt-2">
                <span :class="p.weeklyComparison.value.productsChange >= 0 ? 'text-green-600' : 'text-red-600'"
                  class="text-sm font-semibold flex items-center">
                  <span v-if="p.weeklyComparison.value.productsChange >= 0">↑</span>
                  <span v-else>↓</span>
                  {{ Math.abs(p.weeklyComparison.value.productsChange).toFixed(1) }}%
                </span>
                <span class="text-xs text-gray-500 ml-2">from last week</span>
              </div>
            </div>

            <!-- Total Value -->
            <div class="bg-white rounded-lg p-4 shadow-sm">
              <p class="text-xs text-gray-500 mb-1">Total Value</p>
              <p class="text-2xl font-bold text-blue-600">
                ₹{{ p.currentWeekData.value.totalValue.toFixed(2) }}
              </p>
              <div class="flex items-center mt-2">
                <span :class="p.weeklyComparison.value.valueChange >= 0 ? 'text-green-600' : 'text-red-600'"
                  class="text-sm font-semibold flex items-center">
                  <span v-if="p.weeklyComparison.value.valueChange >= 0">↑</span>
                  <span v-else>↓</span>
                  {{ Math.abs(p.weeklyComparison.value.valueChange).toFixed(1) }}%
                </span>
                <span class="text-xs text-gray-500 ml-2">from last week</span>
              </div>
            </div>

            <!-- Average Price -->
            <div class="bg-white rounded-lg p-4 shadow-sm">
              <p class="text-xs text-gray-500 mb-1">Avg Price</p>
              <p class="text-2xl font-bold text-indigo-600">
                ₹{{ p.currentWeekData.value.avgPrice.toFixed(2) }}
              </p>
              <div class="flex items-center mt-2">
                <span :class="p.weeklyComparison.value.avgPriceChange >= 0 ? 'text-green-600' : 'text-red-600'"
                  class="text-sm font-semibold flex items-center">
                  <span v-if="p.weeklyComparison.value.avgPriceChange >= 0">↑</span>
                  <span v-else>↓</span>
                  {{ Math.abs(p.weeklyComparison.value.avgPriceChange).toFixed(1) }}%
                </span>
                <span class="text-xs text-gray-500 ml-2">from last week</span>
              </div>
            </div>

            <!-- Total Stock -->
            <div class="bg-white rounded-lg p-4 shadow-sm">
              <p class="text-xs text-gray-500 mb-1">Stock Added</p>
              <p class="text-2xl font-bold text-teal-600">{{ p.currentWeekData.value.totalStock }}</p>
              <div class="flex items-center mt-2">
                <span :class="p.weeklyComparison.value.stockChange >= 0 ? 'text-green-600' : 'text-red-600'"
                  class="text-sm font-semibold flex items-center">
                  <span v-if="p.weeklyComparison.value.stockChange >= 0">↑</span>
                  <span v-else>↓</span>
                  {{ Math.abs(p.weeklyComparison.value.stockChange).toFixed(1) }}%
                </span>
                <span class="text-xs text-gray-500 ml-2">from last week</span>
              </div>
            </div>
          </div>
        </div>

        <!-- Last 4 Weeks Trend -->
        <div class="bg-white rounded-xl p-6">
          <h3 class="text-md font-semibold text-gray-800 mb-4">📈 4-Week Trend</h3>

          <div class="overflow-x-auto">
            <table class="w-full">
              <thead class="border-b-2 border-gray-200">
                <tr class="text-left text-sm text-gray-600">
                  <th class="pb-3">Week Period</th>
                  <th class="pb-3 text-center">Products Added</th>
                  <th class="pb-3 text-right">Total Value</th>
                </tr>
              </thead>
              <tbody>
                <tr v-for="(week, index) in p.last4Weeks.value" :key="index"
                  class="border-b border-gray-100 hover:bg-gray-50"
                  :class="index === 0 ? 'bg-blue-50 font-semibold' : ''">
                  <td class="py-3">
                    <div>
                      <p class="font-medium text-gray-900">{{ week.week }}</p>
                      <p class="text-xs text-gray-500">{{ week.startDate }} - {{ week.endDate }}</p>
                    </div>
                  </td>
                  <td class="py-3 text-center">
                    <span
                      class="inline-flex items-center justify-center w-10 h-10 rounded-full bg-blue-100 text-blue-700 font-semibold">
                      {{ week.productsAdded }}
                    </span>
                  </td>
                  <td class="py-3 text-right">
                    <span class="font-semibold text-gray-900">
                      ₹{{ week.totalValue.toFixed(2) }}
                    </span>
                  </td>
                </tr>
              </tbody>
            </table>
          </div>
        </div>
      </div>

      <!-- Summary Cards -->
      <div>
        <h2 class="text-lg font-semibold mb-3">Performance Summary</h2>
        <div class="grid grid-cols-1 md:grid-cols-3 gap-4">
          <div class="bg-white rounded-xl p-6 border border-gray-200">
            <div class="flex items-center justify-between mb-4">
              <h3 class="font-semibold text-gray-900">Growth Rate</h3>
              <span class="text-2xl">📊</span>
            </div>
            <p class="text-3xl font-bold text-blue-600">
              {{ p.weeklyComparison.value.productsChange >= 0 ? '+' : '' }}{{ p.weeklyComparison.value.productsChange.toFixed(1) }}%
            </p>
            <p class="text-sm text-gray-500 mt-1">Weekly product additions</p>
          </div>

          <div class="bg-white rounded-xl p-6 border border-gray-200">
            <div class="flex items-center justify-between mb-4">
              <h3 class="font-semibold text-gray-900">Value Growth</h3>
              <span class="text-2xl">💰</span>
            </div>
            <p class="text-3xl font-bold text-green-600">
              {{ p.weeklyComparison.value.valueChange >= 0 ? '+' : '' }}{{ p.weeklyComparison.value.valueChange.toFixed(1) }}%
            </p>
            <p class="text-sm text-gray-500 mt-1">Inventory value change</p>
          </div>

          <div class="bg-white rounded-xl p-6 border border-gray-200">
            <div class="flex items-center justify-between mb-4">
              <h3 class="font-semibold text-gray-900">Price Trend</h3>
              <span class="text-2xl">💵</span>
            </div>
            <p class="text-3xl font-bold text-indigo-600">
              {{ p.weeklyComparison.value.avgPriceChange >= 0 ? '+' : '' }}{{ p.weeklyComparison.value.avgPriceChange.toFixed(1) }}%
            </p>
            <p class="text-sm text-gray-500 mt-1">Average price movement</p>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>
