<script setup lang="ts">
import type { SortBy } from "../../types/product"

defineProps<{
  search: string
  category: string | null
  status: "ACTIVE" | "INACTIVE" | null
  sortBy: SortBy
  categories: string[]
}>()


const emit = defineEmits<{
  (e: "update:search", value: string): void
  (e: "update:category", value: string | null): void
  (e: "update:status", value: "ACTIVE" | "INACTIVE" | null): void
  (e: "update:sortBy", value: SortBy): void
}>()
</script>

<template>
  <div class="grid grid-cols-1 md:grid-cols-4 gap-4 bg-white p-4 rounded-xl">
    <!-- Search -->
    <div class="space-y-2">
      <label class="text-sm text-gray-600">Search</label>
      <input
        type="text"
        class="input"
        placeholder="Search products..."
        :value="search"
        @input="emit('update:search', ($event.target as HTMLInputElement).value)"
      />
    </div>

    <!-- Category -->
    <div class="space-y-2">
      <label class="text-sm text-gray-600">Category</label>
      <select
        class="input"
        :value="category ?? 'all'"
        @change="
          emit(
            'update:category',
            ($event.target as HTMLSelectElement).value === 'all'
              ? null
              : ($event.target as HTMLSelectElement).value
          )
        "
      >
        <option value="all">All Categories</option>
        <option
          v-for="category in categories"
          :key="category"
          :value="category"
        >
          {{ category }}
        </option>
      </select>
    </div>

    <!-- Status -->
    <div class="space-y-2">
      <label class="text-sm text-gray-600">Status</label>
      <select
        class="input"
        :value="status ?? 'all'"
        @change="
          emit(
            'update:status',
            ($event.target as HTMLSelectElement).value === 'all'
              ? null
              : (($event.target as HTMLSelectElement).value as 'ACTIVE' | 'INACTIVE')
          )
        "
      >
        <option value="all">All Statuses</option>
        <option value="ACTIVE">Active</option>
        <option value="INACTIVE">Inactive</option>
      </select>
    </div>

    <!-- Sort -->
    <div class="space-y-2">
      <label class="text-sm text-gray-600">Sort By</label>
      <select
        class="input"
        :value="sortBy"
        @change="emit('update:sortBy', ($event.target as HTMLSelectElement).value as SortBy)"
      >
        <option value="NAME">Name</option>
        <option value="PRICE_ASC">Price: Low to High</option>
        <option value="PRICE_DESC">Price: High to Low</option>
      </select>
    </div>
  </div>
</template>

<style scoped>
.input {
  @apply w-full bg-gray-100 rounded-lg px-4 py-2 outline-none focus:ring-2 focus:ring-black;
}
</style>
