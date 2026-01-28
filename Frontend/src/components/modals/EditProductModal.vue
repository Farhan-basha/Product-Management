<script setup lang="ts">
import { ref, watch } from "vue"
import type { Product } from "@/types/product"

const props = defineProps<{
  product: Product
}>()

const emit = defineEmits<{
  (e: "close"): void
  (e: "update", product: Product): void
}>()

const form = ref<Product>({ ...props.product })

// If product changes, re-fill form
watch(
  () => props.product,
  (val) => {
    form.value = { ...val }
  },
  { immediate: true }
)

const submit = () => {
  emit("update", form.value)
}
</script>
<template>
  <div class="fixed inset-0 bg-black/50 flex items-center justify-center z-[9999]">
    <div class="bg-white rounded-xl w-full max-w-lg p-6 shadow-xl">

      <!-- Header -->
      <div class="flex justify-between mb-4">
        <div>
          <h2 class="text-xl font-semibold">Edit Product</h2>
          <p class="text-sm text-gray-500">
            Update the product details below.
          </p>
        </div>
        <button @click="emit('close')">✕</button>
      </div>

      <!-- Form -->
      <div class="space-y-4">
        <div>
          <label class="text-sm">Product Name</label>
          <input v-model="form.name" class="input" />
        </div>

        <div>
          <label class="text-sm">Category</label>
          <input v-model="form.category" class="input" />
        </div>

        <div class="grid grid-cols-2 gap-4">
          <div>
            <label class="text-sm">Price (₹)</label>
            <input type="number" v-model.number="form.price" class="input" />
          </div>
          <div>
            <label class="text-sm">Stock</label>
            <input type="number" v-model.number="form.stock" class="input" />
          </div>
        </div>

        <div>
          <label class="text-sm">Status</label>
          <select v-model="form.status" class="input">
            <option value="ACTIVE">Active</option>
            <option value="INACTIVE">Inactive</option>
          </select>
        </div>
      </div>

      <!-- Footer -->
      <div class="flex justify-end gap-3 mt-6">
        <button @click="emit('close')" class="btn-secondary">
          Cancel
        </button>
        <button @click="submit" class="btn-primary">
          Update Product
        </button>
      </div>
    </div>
  </div>
</template>

<style scoped>
.input {
  @apply w-full bg-gray-100 rounded-lg px-4 py-2
         focus:ring-2 focus:ring-black outline-none;
}
.btn-primary {
  @apply bg-black text-white px-4 py-2 rounded-lg;
}
.btn-secondary {
  @apply border px-4 py-2 rounded-lg;
}
</style>
