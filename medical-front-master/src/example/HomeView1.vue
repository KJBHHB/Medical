<script setup lang="ts">
import {ref, reactive} from "vue";

const name = ref<number>(0)

function change() {
  name.value++
}

interface Counter {
  count: number
}

const counter: Counter = reactive({
  count: 0
})

function change2() {
  counter.count++
}
</script>

<template>
  <main>
    <input type="text" :value="name"/>
    <input type="text" :value="counter.count"/>
    <div>{{ name }}</div>
    <div>{{ counter.count }}</div>
    <button @click="change">按钮</button>
    <button @click="change2">按钮</button>
  </main>
</template>

<style scoped>

</style>