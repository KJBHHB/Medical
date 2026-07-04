<script setup lang="ts">
import ChildComp2 from "@/example/ChildComp2.vue";
import {ref} from "vue";
const data=ref<number>(0)
function onClick(){
  data.value++
}
</script>

<template>
  <main>
    <ChildComp2 v-model:data="data"></ChildComp2>
    <div>父组件的值{{data}}</div>
    <button @click="onClick">父组件增加</button>
  </main>
</template>

<style scoped>

</style>