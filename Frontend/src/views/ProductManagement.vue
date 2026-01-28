<script setup lang="ts">
import { computed, onMounted, ref } from "vue"
import { useProducts } from "../composables/useProducts"

import StatCard from "@/components/stats/StatCard.vue"
import ProductFilters from "@/components/filters/ProductFilters.vue"
import ProductTable from "@/components/table/ProductTable.vue"
import AddProductModal from "@/components/modals/AddProductModal.vue"
import EditProductModal from "@/components/modals/EditProductModal.vue"

import type { Product } from "@/types/product"

const p = useProducts()

/* ---------------- ADD PRODUCT ---------------- */
const addProduct = async (product: Omit<Product, "id" | "dateAdded" | "lastUpdated">) => {
  await p.createProduct(product)
  closeAddProduct()
}

const showAddModal = ref(false)

const openAddProduct = () => {
  showAddModal.value = true
}

const closeAddProduct = () => {
  showAddModal.value = false
}

/* ---------------- EDIT PRODUCT ---------------- */
const showEditModal = ref(false)
const selectedProduct = ref<Product | null>(null)

const onEditProduct = (product: Product) => {
  // clone to avoid mutating table row directly
  selectedProduct.value = { ...product }
  showEditModal.value = true
}

const closeEditModal = () => {
  showEditModal.value = false
  selectedProduct.value = null
}

const updateProduct = (updated: Product) => {
  p.updateProduct({ ...updated, lastUpdated: new Date().toISOString() }).finally(() => closeEditModal())
}

/* ---------------- DELETE PRODUCT ---------------- */
const onDeleteProduct = (id: string) => {
  if (!confirm("Are you sure you want to delete this product?")) return
  p.deleteProduct(id)
}

const categories = computed(() => Object.keys(p.categoryBreakdown.value))

onMounted(() => {
  p.fetchProducts()
})
</script>

<template>
  <div class="p-8 bg-gray-50 min-h-screen">
    <!-- HEADER -->
    <div class="flex justify-between items-center mb-6">
      <div>
        <h1 class="text-3xl font-bold">Product Management</h1>
        <p class="text-gray-500">Manage your product inventory with ease</p>
      </div>

      <button @click="openAddProduct" class="bg-black text-white px-4 py-2 rounded-lg hover:bg-gray-800">
        + Add Product
      </button>
    </div>

    <!-- FILTERS -->
    <ProductFilters :search="p.search.value" :category="p.category.value" :status="p.status.value"
      :sortBy="p.sortBy.value" :categories="categories" @update:search="p.search.value = $event"
      @update:category="p.category.value = $event" @update:status="p.status.value = $event"
      @update:sortBy="p.sortBy.value = $event" />


    <!-- INVENTORY DASHBOARD -->
    <div class="space-y-6 mb-6">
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

      <!-- Category Breakdown -->
      <div>
        <h2 class="text-lg font-semibold mb-3">Category Distribution</h2>
        <div class="grid grid-cols-2 md:grid-cols-4 gap-4">
          <StatCard v-for="(count, category) in p.categoryBreakdown.value" :key="category" :title="String(category)"
            :value="count" valueClass="text-gray-700" />
        </div>
      </div>

      <!-- Weekly Financial Report -->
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
                ${{ p.currentWeekData.value.totalValue.toFixed(2) }}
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
                ${{ p.currentWeekData.value.avgPrice.toFixed(2) }}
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
                      ${{ week.totalValue.toFixed(2) }}
                    </span>
                  </td>
                </tr>
              </tbody>
            </table>
          </div>
        </div>
      </div>

      <!-- Category Breakdown (kept below) -->

      <!-- Top Insights -->
      <div v-if="p.mostExpensiveProduct.value || p.lowestStockProduct.value">
        <h2 class="text-lg font-semibold mb-3">Key Insights</h2>
        <div class="grid grid-cols-1 md:grid-cols-2 gap-4">
          <div v-if="p.mostExpensiveProduct.value" class="bg-white rounded-xl p-4 border-l-4 border-amber-500">
            <p class="text-sm text-gray-500 mb-1">Most Expensive Product</p>
            <p class="font-bold text-lg">{{ p.mostExpensiveProduct.value.name }}</p>
            <p class="text-amber-600 font-semibold">${{ p.mostExpensiveProduct.value.price }}</p>
          </div>
          <div v-if="p.lowestStockProduct.value" class="bg-white rounded-xl p-4 border-l-4 border-red-500">
            <p class="text-sm text-gray-500 mb-1">Lowest Stock Product</p>
            <p class="font-bold text-lg">{{ p.lowestStockProduct.value.name }}</p>
            <p class="text-red-600 font-semibold">{{ p.lowestStockProduct.value.stock }} units left</p>
          </div>
        </div>
      </div>
    </div>

    <!-- TABLE -->
    <ProductTable :products="p.filteredProducts.value" :total="p.products.value.length" @edit="onEditProduct"
      @delete="onDeleteProduct" />

    <!-- ADD MODAL -->
    <Teleport to="body">
      <AddProductModal v-if="showAddModal" @close="closeAddProduct" @add="addProduct" />
    </Teleport>

    <!-- EDIT MODAL -->
    <Teleport to="body">
      <EditProductModal v-if="showEditModal && selectedProduct" :product="selectedProduct" @close="closeEditModal"
        @update="updateProduct" />
    </Teleport>
  </div>
</template>
