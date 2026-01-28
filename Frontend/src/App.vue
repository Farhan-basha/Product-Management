<script setup lang="ts">
import { RouterView } from "vue-router"
import NavigationBar from "@/components/layout/NavigationBar.vue"
</script>

<template>
  <div class="min-h-screen bg-gray-50">
    <NavigationBar />
    <RouterView />
  </div>
</template>
