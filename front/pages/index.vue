<template>
  <div class="p-8">
    <h1 class="text-2xl font-bold mb-4">
      Here is public central Web Page
    </h1>

    <div v-if="user" class="mt-4 p-4 bg-green-50 border border-green-200 rounded-lg">
      <p class="text-lg font-semibold">
        Logged in as: <span class="text-green-700">{{ user.name }}</span>
      </p>

      <NuxtLink
          :to="`/user/me`"
          class="text-blue-600 underline mt-2 inline-block"
      >
        Go to your profile
      </NuxtLink>
    </div>
  </div>
</template>

<script setup lang="ts">
import { useAuth } from '@/composables/useAuth'

const { isAuthenticated, fetchUserProfile, login } = useAuth()

const user = ref(null)

if (isAuthenticated.value) {
  fetchUserProfile()
      .then((profile) => {
        user.value = profile
      })
      .catch(() => {
        user.value = null
      })
}
</script>