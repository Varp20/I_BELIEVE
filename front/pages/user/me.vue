<template>
  <div v-if="pending" class="m-auto text-xl">Loading...</div>

  <div v-else-if="error" class="m-auto text-red-600">
    Error: {{ errorMessage }}
  </div>

  <div v-else-if="user"
    class="max-w-2xl w-full mx-auto bg-white p-6 rounded-xl shadow"
       >

      <div class="flex items-start w-full gap-6">
        <img
            :src="avatarSrc"
            alt="Avatar"
            class="w-32 h-32 rounded-full shadow object-cover"
        />

        <div class="flex-1">
          <h1 class="text-3xl font-semibold">{{ user.name }}</h1>
          <p class="text-gray-600">ID: {{ user.id }}</p>

          <span
              class="inline-flex items-center mt-2 px-3 py-1 rounded-full text-xs font-medium ring-1"
              :class="
              user.status
                ? 'bg-green-50 text-green-700 ring-green-200'
                : 'bg-gray-50 text-gray-600 ring-gray-200'
            "
          >
            {{ user.status ? 'Completed' : 'Not Completed' }}
          </span>
        </div>
      </div>

    <div class="mt-8">
      <h2 class="text-xl font-semibold">Tasks</h2>

      <ul v-if="user.task_list?.length" class="mt-4 space-y-3">
        <li
            v-for="t in user.task_list"
            :key="t.id"
            class="rounded-xl border border-gray-200 p-4 shadow-sm bg-gray-50"
        >
          <div class="font-medium text-lg">{{ t.tasks }}</div>
          <p class="mt-1 text-sm text-gray-700">
            {{ t.description }}
          </p>
        </li>
      </ul>

      <p v-else class="mt-2 text-sm italic text-gray-500">
        No tasks.
      </p>
    </div>
  </div>

</template>

<script setup lang="ts">
import axios from 'axios'

definePageMeta({
  middleware: 'auth' as any
})

const { token } = useAuth()

const user = ref<any | null>(null)
const pending = ref(false)
const error = ref<unknown>(null)

const errorMessage = computed(
    () => (error.value as any)?.message ?? String(error.value ?? '')
)

const avatarSrc = computed(() => {
  if (!user.value?.avatar) return '/images/default-avatar.png'
  return user.value.avatar.includes(`.`)
      ? `/images/${user.value.avatar}`
      : `/images/${user.value.avatar}.png`
})

const load = async () =>{
  pending.value = true
  error.value = null

  try {
    const res= await axios.get('http://localhost:8080/api/v1/me-with-tasks', {
      headers: {
        Authorization: `Bearer ${token.value}`
      }
    })

    user.value = res.data
  } catch (e) {
    error.value = e
  } finally {
    pending.value= false
  }
}
onMounted(load)
</script>