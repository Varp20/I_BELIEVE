<script setup lang="ts">

const { login } = useAuth()

definePageMeta({
  middleware: 'guest' as any
})

const email = ref('')
const password = ref('')

const submit = async () => {
  console.log('SUBMIT CLICKED', { email: email.value, password: password.value })

  if (!email.value || !password.value) {
    alert('Enter email and password')
    return
  }

  try {
    const profile = await login({
      email: email.value,
      password: password.value
    })

    console.log('LOGIN SUCCESS:', profile)

    if (!profile?.id) {
      alert('Авторизация прошла, но ID пользователя не пришёл')
      return
    }

    await navigateTo(`/user/me`)
  } catch (e) {
    console.error('Login error:', e)
    alert('Login error (check login or username)')
  }
}
</script>

<template>
  <div class="min-h-screen flex items-center justify-center bg-gray-100">
    <div class="bg-white p-8 rounded-xl shadow-md w-full max-w-sm">
      <h1 class="text-2xl font-bold text-center mb-6">Login</h1>

      <form @submit.prevent="submit" class="flex flex-col space-y-4">

        <input
            v-model="email"
            type="text"
            placeholder="Email or Name"
            class="w-full px-4 py-2 border rounded-lg focus:ring-2 focus:ring-blue-500"
        />

        <input
            v-model="password"
            type="password"
            placeholder="Password"
            class="w-full px-4 py-2 border rounded-lg focus:ring-2 focus:ring-blue-500"
        />

        <button
            type="submit"
            @click.prevent="submit"
            class="w-full bg-blue-600 text-white py-2 rounded-lg hover:bg-blue-700 transition"
        >
          Login
        </button>
      </form>

      <p class="text-center text-sm text-gray-600 mt-4">
        Don't have an account?
        <NuxtLink to="/signup" class="text-blue-600 hover:underline">Sign Up</NuxtLink>
      </p>
    </div>
  </div>
</template>