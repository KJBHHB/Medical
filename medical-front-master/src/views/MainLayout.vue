<script setup lang="ts">
import {RouterView,useRouter} from 'vue-router'
import {loginUserStore} from "@/stores/loginUser.ts";
import { Menu as IconMenu  } from '@element-plus/icons-vue'
import requestClient from "@/api/request.ts";
const userStore=loginUserStore()
const router = useRouter()
async function onCommand(command:string){
  switch (command){
    case 'logout':
      await requestClient.get('userLogout')
        userStore.logout()
      await router.push({name:'login'})
      break;
    case 'personInfo':
      break;
  }
}
</script>

<template>
  <el-container class="container">
    <el-aside class="left-side">
      <el-menu style="height:100vh;" router default-active="/mainLayout/welcome" background-color="#425f94"
               active-text-color="orange" textColor="white">
        <el-menu-item index="/mainLayout/welcome">
          <el-icon>
            <IconMenu/>
          </el-icon>
          <template #title>工作台</template>
        </el-menu-item>
        <el-menu-item index="/mainLayout/userList">
          <el-icon>
            <IconMenu/>
          </el-icon>
          <template #title>用户管理</template>
        </el-menu-item>
        <el-menu-item index="2">
          <el-icon>
            <IconMenu/>
          </el-icon>
          <template #title>权限管理</template>
        </el-menu-item>
      </el-menu>
    </el-aside>
    <el-container>
      <el-header class="header">
        <el-dropdown  trigger="click" @command="onCommand">
          <span class="el-dropdown-link">
            登录用户:{{ userStore.currentUser.fullName }}
            <el-icon class="el-icon--right">
              <arrow-down />
            </el-icon>
          </span>
          <template #dropdown>
            <el-dropdown-menu>
              <el-dropdown-item command="personInfo">个人中心</el-dropdown-item>
              <el-dropdown-item command="logout">退出</el-dropdown-item>
            </el-dropdown-menu>
          </template>
        </el-dropdown>
      </el-header>
      <el-main class="main">
        <div class="content">
          <RouterView/>
        </div>
      </el-main>
    </el-container>
  </el-container>
</template>

<style scoped>
.container {
  width: 100vw;
  height: 100vh;
}
.header {
  display: flex;
  flex-direction: row;
  justify-content: flex-end;
  align-items: center;
  height: 10vh;
  background-color: #5a83d1;
  color: white;
}
.left-side {
  width: 15vw;
  height: 100vh;
}
.main {
  width: 85vw;
  height: 70vh;
  display: flex;
}
.content {
  flex: 1;
  height: 70vh;
}
</style>