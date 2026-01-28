<script setup lang="ts">
import { computed, onMounted, ref } from "vue"
import { useProducts } from "@/composables/useProducts"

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
        <h1 class="text-3xl font-bold">Products</h1>
        <p class="text-gray-500">Manage your product inventory</p>
      </div>

      <button @click="openAddProduct" class="bg-black text-white px-4 py-2 rounded-lg hover:bg-gray-800">
        + Add Product
      </button>
    </div>

    <!-- FILTERS -->
    <ProductFilters 
      :search="p.search.value" 
      :category="p.category.value" 
      :status="p.status.value"
      :sortBy="p.sortBy.value" 
      :categories="categories" 
      @update:search="p.search.value = $event"
      @update:category="p.category.value = $event" 
      @update:status="p.status.value = $event"
      @update:sortBy="p.sortBy.value = $event" 
    />

    <!-- TABLE -->
    <ProductTable 
      :products="p.filteredProducts.value" 
      :total="p.products.value.length" 
      @edit="onEditProduct"
      @delete="onDeleteProduct" 
    />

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
