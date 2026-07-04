<script setup lang="ts">
import {ref} from "vue";

interface User {
  username: string;
  password: string;
}
const user=ref<User>({
  username:'',
  password:''
})
const button=defineProps({
  title:String
});
const emit =defineEmits<{
  loginSuccess: [username: string]
}>()
function  userLogin(){
  console.log(user.value);
  emit('loginSuccess',user.value.username);
}
const content=ref<string>('aa')
</script>

<template>
  <div>
    <slot name="longinTitle" :content="content">欢迎登录</slot>
  </div>
  用户名:<input type="text" v-model="user.username"/><br>
  密码:<input type="password" v-model="user.password"/><br>
  <button @click="userLogin">{{button.title}}</button>
</template>

<style scoped>

</style>