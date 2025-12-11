<script setup lang="ts">
definePageMeta({
  middleware: 'guest' as any
})

const { signup } = useAuth()

const name = ref("")
const email = ref("")
const password = ref("")
const avatar = ref("")

const submit = async () => {
  try {
    const profile = await signup({
      name: name.value,
      email: email.value,
      password: password.value,
      avatar: avatar.value || "null"
    })

    navigateTo('/user/me')
  } catch (e: any) {
    console.error("Signup error RAW:", e)

    const backendMessage =
        e.response?._data ||
        e.message ||
        "Unknown registration error"

    alert(backendMessage) }
}
</script>

<template>
  <div class="min-h-screen flex items-center justify-center bg-gray-100">
    <div class="bg-white p-8 rounded-xl shadow-md w-full max-w-sm">
      <h1 class="text-2xl font-bold text-center mb-6">Sign Up</h1>

      <form @submit.prevent="submit" class="flex flex-col space-y-4">
        <input v-model="name" type="text" placeholder="Name" class="input" />
        <input v-model="email" type="email" placeholder="Email" class="input" />
        <input v-model="password" type="password" placeholder="Password" class="input" />
        <input v-model="avatar" type="text" placeholder="Avatar URL (optional)" class="input" />

        <button type="submit" class="btn-primary">Create Account</button>
      </form>

      <p class="text-center text-sm text-gray-600 mt-4">
        Already have an account?
        <NuxtLink to="/login" class="text-green-600 hover:underline">Login</NuxtLink>
      </p>
    </div>
  </div>
</template>

<style>
.input {
  @apply w-full px-4 py-2 border rounded-lg focus:ring-2 focus:ring-green-500;
}

.btn-primary {
  @apply w-full bg-green-600 text-white py-2 rounded-lg hover:bg-green-700 transition;
}
</style>