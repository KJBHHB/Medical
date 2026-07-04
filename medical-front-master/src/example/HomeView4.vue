<script setup lang="ts">
import {ref} from "vue";
const name=ref('aa')
const name2=ref('')
function onClick(){
  name2.value=name.value
}
</script>

<template>
  <main>
    <input v-model.trim="name" type="text" />
    <input :value="name2" type="text" />
    <button @click="onClick">测试</button>
  </main>
</template>

<style scoped>

</style>