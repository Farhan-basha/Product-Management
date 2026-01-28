<script setup lang="ts">
import type { Product } from "@/types/product"

defineProps<{
  products: Product[]
  total: number
}>()

const emit = defineEmits<{
  (e: "edit", product: Product): void
  (e: "delete", id: string): void
}>()
</script>

<template>
  <div class="bg-white rounded-xl p-4">
    <p class="text-sm text-gray-500 mb-3">
      Showing {{ products.length }} of {{ total }} products
    </p>

    <table class="w-full text-left">
      <thead class="border-b">
        <tr class="text-sm text-gray-500">
          <th>ID</th>
          <th>Name</th>
          <th>Category</th>
          <th>Price</th>
          <th>Stock</th>
          <th>Status</th>
          <th class="text-right">Actions</th>
        </tr>
      </thead>

      <tbody>
        <tr
          v-for="p in products"
          :key="p.productId"
          class="border-b last:border-0"
        >
          <td>{{ p.productId }}</td>
          <td class="font-medium">{{ p.name }}</td>
          <td>{{ p.category }}</td>
          <td>₹{{ p.price }}</td>
          <td :class="p.stock <= 5 ? 'text-red-500' : ''">
            {{ p.stock }}
          </td>
          <td>
            <span
              class="px-3 py-1 text-xs rounded-full"
              :class="
                p.status === 'ACTIVE'
                  ? 'bg-black text-white'
                  : 'bg-gray-200 text-gray-700'
              "
            >
              {{ p.status }}
            </span>
          </td>

          <!-- ✅ ACTIONS -->
          <td class="text-right space-x-2">
            <!-- ✏️ EDIT -->
            <button
              @click="emit('edit', p)"
              class="p-2 hover:bg-gray-100 rounded-md transition-all
                     border border-transparent hover:border-gray-200"
            >
              <img
                src="https://img.icons8.com/?size=100&id=ky9dlsSpTXp0&format=png&color=000000"
                alt="Edit Icon"
                class="w-6 h-6"
              />
            </button>

            <!-- 🗑️ DELETE -->
            <button
              @click="emit('delete', p.productId)"
              class="p-2 rounded-full hover:bg-red-50 transition-colors group"
            >
              <img
                src="https://img.icons8.com/?size=100&id=MP1v19TnqCL3&format=png&color=000000"
                alt="Delete"
                class="w-6 h-6 opacity-70 group-hover:opacity-100
                       group-hover:invert-[20%] group-hover:sepia
                       group-hover:saturate-[5000%]
                       group-hover:hue-rotate-[350deg]"
              />
            </button>
          </td>
        </tr>
      </tbody>
    </table>
  </div>
</template>
