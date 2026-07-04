<script setup lang="ts">
import { ref,computed,watch } from "vue"
const count = ref<number>(0)
const double = computed<number>(() => {
  return count.value*2
})
function increment() {
  count.value = count.value +1
}
const a =ref<number>(0)
const b =ref<number>(0)
watch(count,(newValue: number,oldValue: number)=>{
  a.value = newValue
  b.value = oldValue
})
import {onMounted,onBeforeMount,onUnmounted} from "vue";
onBeforeMount(() =>{
  console.log("beforeMount")
})
onMounted(() => {
  console.log("mounted")
})
onUnmounted(() =>{
  console.log("unmounted")
})
</script>

<template>
  <main>
    <button @click="increment">
      {{ double }}
    </button>
    <span>newValue:{{a}}</span><br>
    <span>oldValue:{{b}}</span>
  </main>
</template>

<style scoped>

</style>