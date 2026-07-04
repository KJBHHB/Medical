<script setup lang="ts">
import {onMounted, ref} from "vue";
import type {DataPage} from "@/api/commons/dataPage.ts";
import {deleteUserApi, findUserApi, type User} from "@/api/user/userApi.ts";
import UserDialog from "@/views/user/UserDialog.vue";
import {ElMessageBox} from "element-plus";
import {useArrayMap} from "@vueuse/core";
const loading=ref(false);
const userDialog=ref()
const userTable=ref()
const selected=ref(false)
const users=ref<DataPage<User>>({
  pageNumber:1,
  pageSize:10,
  totalCount:0,
  content:[]
})
async function findUser(){
  loading.value = true;
  users.value=await findUserApi(users.value.pageNumber,users.value.pageSize)
  loading.value = false;
}
function onSizeChange(pageSize:number){
  users.value.pageSize = pageSize;
  findUser()
}
function onCurrentChange(pageNumber:number){
  users.value.pageNumber = pageNumber;
  findUser()
}
function selectChange(selections:User[]){
  selected.value=selections.length>0
}
function showUserDialog(usernames?:string){
  userDialog.value.show(usernames)
}
function batchDelete(){
  let rows=userTable.value.getSelectionRows()
  let usernames=useArrayMap(rows,(row:any)=>{
    return row.username
  })
  deleteUser(usernames.value)
}
async function deleteUser(usernames:string[]){
  ElMessageBox.confirm('确认删除吗?','提示',{
    type: "warning",
    draggable:true
  }).then(async ()=>{
    await deleteUserApi(usernames)
    await findUser()
  }).catch(()=>{

  })
}
onMounted(()=>{
  findUser()
})
</script>

<template>
  <el-card shadow="never">
    <el-table ref="userTable" v-loading="loading" @selection-change="selectChange" :data="users.content" row-key="userId" height="60vh" stripe border show-overflow-tooltip>
      <el-table-column type="index" width="50"></el-table-column>
      <el-table-column type="selection" width="50"></el-table-column>
      <el-table-column prop="userId" label="用户ID" width="120" sortable></el-table-column>
      <el-table-column prop="username" label="用户名" width="120" sortable></el-table-column>
      <el-table-column prop="password" label="密码" sortable></el-table-column>
      <el-table-column prop="fullName" label="姓名" width="120" sortable></el-table-column>
      <el-table-column fixed="right" label="操作" width="120">
        <template #default="{row}">
          <el-button link type="primary" @click="showUserDialog(row.username)">修改</el-button>
          <el-button link type="primary" @click="deleteUser([row.username])">删除</el-button>
        </template>
      </el-table-column>
    </el-table>
    <template #header>
      <el-page-header icon="" title="用户列表">
        <template #extra>
          <el-button link type="primary" @click="showUserDialog()">新增</el-button>
          <el-button link type="primary" :disabled="!selected" @click="batchDelete">删除</el-button>
          <el-button link type="primary" @click="findUser">刷新</el-button>
        </template>
      </el-page-header>
    </template>
    <template #footer>
      <div class="footer">
        <el-pagination
            v-model:current-page="users.pageNumber"
            v-model:page-size="users.pageSize"
            :page-sizes="[10, 20, 50, 100]"
            :pager-count="7"
            :background="true"
            layout="total, sizes, prev, pager, next, jumper"
            :total="users.totalCount"
            @size-change="onSizeChange"
            @current-change="onCurrentChange"
        />
      </div>
    </template>
    <user-dialog ref="userDialog" @submit-success="findUser"></user-dialog>
  </el-card>
</template>

<style scoped>
.footer{
  display: flex;
  flex-direction: row;
  justify-content: right;
  align-items: center;
}
</style>