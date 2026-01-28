<script setup lang="ts">
defineProps<{
  title: string
  value: string | number
  valueClass?: string
}>()
</script>

<template>
  <div class="bg-white rounded-xl p-4">
    <p class="text-gray-500 text-sm">{{ title }}</p>
    <p class="text-2xl font-bold" :class="valueClass">{{ value }}</p>
  </div>
</template>
