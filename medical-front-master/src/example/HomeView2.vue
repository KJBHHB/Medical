<script setup lang="ts">
import {ref} from "vue";
const aaa=ref<boolean>(true)
const bbb=ref<boolean>(true)
function show(){
  aaa.value=true
  bbb.value=true
}
function hide(){
  aaa.value=false
  bbb.value=false
}
</script>

<template>
  <main>
    <div v-if="aaa">页面标题</div>
    <div v-show="bbb">页面标题</div>
    <button @click="show">显示</button>
    <button @click="hide">隐藏</button>
  </main>
</template>

<style scoped>

</style>