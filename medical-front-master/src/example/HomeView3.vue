<script setup lang="ts">
import {ref} from "vue";

const items =ref([{text: 'Foo'}, {text: 'Bar'}])
const user = {
  password: '123456',
  username: 'foo'
}
function onClick(){
  items.value.push({text: 'Bar1'})
}
</script>
<template>
  <main>
    <div v-for="item in items">
      {{ item.text }}
    </div>
    <div v-for="(item, index) in items">
      {{index}}--{{item.text}}
    </div>
    <div v-for="(value, key) in user">
      {{key}}--{{value}}
    </div>
    <div v-for="(value, name, index) in user">
      {{index}}--{{name}}--{{value}}
    </div>
    <button @click.once.ctrl="onClick">ctrl按钮</button>
    <button @click.once.ctrl="onClick">once按钮</button>
  </main>
</template>

<style scoped>

</style>