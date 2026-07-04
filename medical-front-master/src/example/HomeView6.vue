<script setup lang="ts">
import ChildComp from "@/example/ChildComp.vue";
import {ref} from "vue";
const bottonTitle=ref("登录1")
function onUserLoginSuccess(username:string){
  console.log(`${username}登录成功`)
}
</script>

<template>
  <main>
    <ChildComp :title="bottonTitle" @login-success="onUserLoginSuccess">
      <template #longinTitle="{content}">
        欢迎登录{{content}}2
      </template>
    </ChildComp>
  </main>
</template>

<style scoped>

</style>