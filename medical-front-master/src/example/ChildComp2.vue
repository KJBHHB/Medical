<script setup lang="ts">
const model=defineModel('data',{
  type:Number,
  required:true
})
function onClick(){
  model.value++
}
</script>

<template>
  <input v-model="model"/>
  <button @click="onClick">子组件增加</button>
</template>

<style scoped>

</style>