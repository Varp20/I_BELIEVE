<template>
  <main class="flex flex-col gap-2 items-center justify-center min-h-screen">
    <h1>Hello, My Dear</h1>
    <img :src="`/images/${msg}.png`">

    <table class="min-w-[800px] w-full border border-gray-200 text-sm">
    <thead class="bg-gray-100">
        <tr>
            <th class="border px-3 py-2 text-left">Avatar</th>
            <th class="border px-3 py-2 text-left">ID</th>
            <th class="border px-3 py-2 text-left">Name</th>
            <th class="border px-3 py-2 text-left">Completed</th>
            <th class="border px-3 py-2 text-left">Tasks</th>
            <th class="border px-3 py-2 text-left">Description</th>
        </tr>
    </thead>
    <tbody>
        <tr v-for="u in users" :key="u.id" class="odd:bg-white even:bg-gray-50">
            
            <td class="border px-3 py-2 text-center">
                <img 
                    v-if="u.avatar" 
                    :src="`/images/${u.avatar}`" 
                    alt="User Avatar"
                    class="w-8 h-8 rounded-full object-cover mx-auto" 
                />
            </td>
            
            <td class="border px-3 py-2">{{ u.id }}</td>
            
            <td class="border px-3 py-2">
                <NuxtLink :to="`/user/${u.id}`" class="text-blue-600 hover:underline">
                    {{ u.name }}
                </NuxtLink>
            </td>

            <td class="border px-3 py-2 text-center">
                <span
                    class="inline-flex items-center px-2.5 py-0.5 rounded-full text-xs font-medium"
                    :class="u.completed
                        ? 'bg-green-100 text-green-800'
                        : 'bg-gray-100 text-gray-600'"
                >
                    {{ u.completed ? 'Completed' : 'In Progress' }}
                </span>
            </td>
            
            <td class="border px-3 py-2">
                <ul v-if="u.tasks && u.tasks.length" class="list-disc pl-4">
                    <li v-for="t in u.tasks" :key="t.id" class="text-xs">
                        {{ t.tasks }}
                    </li>
                </ul>
            </td>
            
            <td class="border px-3 py-2">
                <ul v-if="u.tasks && u.tasks.length" class="list-disc pl-4">
                    <li v-for="t in u.tasks" :key="t.id" class="text-xs">
                        {{ t.description }}
                    </li>
                </ul>
            </td>
        </tr>
    </tbody>
</table>
  </main>
</template>

<script setup lang="ts">
import { onMounted, ref } from 'vue';
import axios from 'axios';
import {id} from "postcss-selector-parser";

const msg = ref<string>(".......")
const users = ref<{ 
    id: number; 
    name: string; 
    tasks: any[]; 
    avatar: string; 
    completed: boolean 
}[]>([]);

onMounted(async () => {
    const mug = await axios.get("http://localhost:8080/api/hello", { 
        responseType: 'text',
        auth: {
            username: "evdimid",
            password: "evdimid"
        }
    })
    msg.value = mug.data

    const dtbs = await axios.get("http://localhost:8080/user/allusers_with_tasks", {
        auth: {
            username: "evdimid",
            password: "evdimid"
        }
    })
    users.value = dtbs.data
})
</script>