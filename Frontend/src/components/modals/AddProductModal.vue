<script setup lang="ts">
import type { Product } from "@/types/product"
import { ref } from "vue"

const emit = defineEmits<{
  (e: "add", product: Omit<Product, "id" | "dateAdded" | "lastUpdated">): void
  (e: "close"): void
}>()

const form = ref<Omit<Product, "id" | "dateAdded" | "lastUpdated">>({
  name: "",
  category: "",
  price: 0,
  stock: 0,
  status: "ACTIVE",
})

const resetForm = () => {
  form.value = {
    name: "",
    category: "",
    price: 0,
    stock: 0,
    status: "ACTIVE",
  }
}

const saveProduct = () => {
  emit("add", {
    ...form.value,
  })
  emit("close")
}

</script>

<template>
  <!-- Backdrop -->
  <div class="fixed inset-0 bg-black/50 flex items-center justify-center z-50">
    <!-- Modal Card -->
    <div class="bg-white rounded-xl w-full max-w-lg p-6 shadow-xl">
      <!-- Header -->
      <div class="flex justify-between items-start mb-4">
        <div>
          <h2 class="text-xl font-semibold">Add New Product</h2>
          <p class="text-sm text-gray-500">
            Fill in the details to create a new product.
          </p>
        </div>
        <button
          @click="emit('close')"
          class="text-gray-400 hover:text-black"
        >
          ✕
        </button>
      </div>

      <!-- Form -->
      <div class="space-y-4">
        <!-- Product Name -->
        <div>
          <label class="block text-sm font-medium mb-1">Product Name</label>
          <input
            v-model="form.name"
            type="text"
            placeholder="Enter product name"
            class="w-full rounded-lg border px-3 py-2 focus:ring-2 focus:ring-black outline-none"
          />
        </div>

        <!-- Category -->
        <div>
          <label class="block text-sm font-medium mb-1">Category</label>
          <select
            v-model="form.category"
            class="w-full rounded-lg border px-3 py-2 bg-gray-50"
          >
            <option value="" disabled>Select a category</option>
            <option>Electronics</option>
            <option>Furniture</option>
            <option>Clothing</option>
          </select>
        </div>

        <!-- Price & Stock -->
        <div class="grid grid-cols-2 gap-4">
          <div>
            <label class="block text-sm font-medium mb-1">Price (₹)</label>
            <input
              v-model.number="form.price"
              type="number"
              class="w-full rounded-lg border px-3 py-2 bg-gray-50"
            />
          </div>
          <div>
            <label class="block text-sm font-medium mb-1">Stock</label>
            <input
              v-model.number="form.stock"
              type="number"
              class="w-full rounded-lg border px-3 py-2 bg-gray-50"
            />
          </div>
        </div>

        <!-- Status -->
        <div>
          <label class="block text-sm font-medium mb-1">Status</label>
          <select
            v-model="form.status"
            class="w-full rounded-lg border px-3 py-2 bg-gray-50"
          >
            <option value="ACTIVE">Active</option>
            <option value="INACTIVE">Inactive</option>
          </select>
        </div>
      </div>

      <!-- Footer -->
      <div class="flex justify-end gap-3 mt-6">
        <button
          @click="emit('close')"
          class="px-4 py-2 rounded-lg border"
        >
          Cancel
        </button>
        <button
          @click="saveProduct"
          class="px-4 py-2 rounded-lg bg-black text-white hover:bg-gray-800"
        >
          Create Product
        </button>
      </div>
    </div>
  </div>
</template>
