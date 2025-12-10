<template>
<main class="flex min-h-screen p-12">
    <div v-for="u in users" :key="u.id" class="max-w-xl">
        <div class="flex items-start start gap-4">
            <img 
                :src="`/images/${u.avatar}`"
                alt="logo"
                class="w-32 h-32 rounded-full object-cover"
            />
            <div class="flex-1">
                <h1 class="text-2xl font-semibold leading-tight">{{ u.name }}</h1>
                <p class="text-sm text-gray-500">ID: {{ u.id }}</p>
                
                <span 
                    class="inline-flex items-center mt-2 px-2.5 py-0.5 rounded-full text-xs font-medium ring-1"
                    :class="u.completed 
                        ? 'bg-green-50 text-green-700 ring-green-200'
                        : 'bg-gray-50 text-gray-600 ring-gray-200'"
                >
                    {{ u.completed ? 'Completed' : 'Not Completed' }}
                </span>
            </div>
        </div>
        
        <div class="mt-6 space-y-4">
            <section>
                <h2 class="text-lg font-semibold">Tasks</h2>
                <ul v-if="u.tasks?.length" class="mt-3 space-y-3">
                    <li 
                        v-for="t in u.tasks" 
                        :key="t.id"
                        class="rounded-2xl border border-gray-200 p-4 shadow-sm"
                    >
                        <div class="font-medium">{{ t.tasks }}</div>
                        <p class="mt-1 text-sm text-gray-600">
                            {{ t.description }}
                        </p>
                    </li>
                </ul>
                <p v-else class="mt-2 text-sm italic text-gray-500">
                    Нет задач.
                </p>
            </section>
        </div>
    </div>
</main>
</template>

<script setup lang="ts">
import axios from 'axios';
import { useRoute } from 'vue-router';
import { computed, ref, onMounted, watch } from 'vue';

const route = useRoute();
const id = computed(() => route.params.id as string);

const users = ref<any[]>([]);
const pending = ref(false);
const error = ref<unknown>(null);
const errorMessage = computed(() => 
    (error.value as any)?.message ?? String(error.value)
);

async function load() {
    pending.value = true;
    error.value = null;
    try {
        console.log('route.params.id = ', id.value);
        const res = await axios.get(`http://localhost:8080/user/bydto/${id.value}`, {
            auth: { username: 'evdimid', password: 'evdimid' }
        });
        users.value = [res.data];
    } catch (e) {
        error.value = e;
    } finally {
        pending.value = false;
    }
}

onMounted(load);
watch(id, load);
</script>