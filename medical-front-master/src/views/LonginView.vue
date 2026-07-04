<script setup lang="ts">
import {useRouter} from "vue-router"
import {type LoginUser,loginUserStore} from "@/stores/loginUser.ts";
import requestClient from "@/api/request.ts";
import {ElMessageBox} from "element-plus"
import {markRaw, ref} from 'vue'
import {Warning} from '@element-plus/icons-vue'
const router = useRouter()
const userStore = loginUserStore()
const loginForm=ref()
interface User {
  username: string
  password: string
}

const model = ref<User>({
  username: '',
  password: '',
})
const rules = {
  username: [
    {required: true, message: '请输入用户名', trigger: 'blur'},
  ],
  password: [
    {required: true, message: '请输入用户密码', trigger: 'blur'},
  ]
}
function onSubmit(){
  loginForm.value.validate((valid:boolean) => {
    if (valid){
      login()
    }
  })
}
async function login() {
  try {
    let data:any = await requestClient.post(import.meta.env.VITE_LOGIN_URL, model.value, {
      headers: {
        'Content-Type': 'application/x-www-form-urlencoded'
      }
    })
    userStore.saveToken(data.details.accessToken)
    let user:any= await requestClient.get('/system/getUser', {
      params: {
        username: data.principal
      }
    })
    let loginUser:LoginUser={
      username:data.principal,
      fullName:user.fullName,
      accessToken:data.details.accessToken,
      isLoggedIn:true
    }
    userStore.login(loginUser)
    await router.push({
      name: 'welcome',
    })
  } catch (error: any) {
    ElMessageBox.alert(error, '提示', {
      confirmButtonText: '确定',
      draggable: true,
      type: 'warning',
      icon: markRaw(Warning),

    })
  }
}
</script>

<template>
  <div class="login_container">
    <el-card style="width: 400px;">
      <el-form ref="loginForm" :model="model" :rules="rules" label-width="75px" label-suffix=":">
        <el-form-item label="用户名" required prop="username">
          <el-input v-model="model.username" placeholder="请输入用户名"/>
        </el-form-item>
        <el-form-item label="密码" required prop="password">
          <el-input v-model="model.password" show-password type="password" placeholder="请输入用户密码"/>
        </el-form-item>
      </el-form>
      <template #header>
        登录
      </template>
      <template #footer>
        <div class="footer">
          <el-button type="primary" @click="onSubmit">登录</el-button>
        </div>
      </template>
    </el-card>
  </div>
</template>

<style scoped>
.login_container{
  width:100vw;
  height:100vh;
  display: flex;
  flex-direction: row;
  justify-content: center;
  align-items: center;
}
.footer{
  display: flex;
  flex-direction: row;
  justify-content: center;
  align-items: center;
}
</style>