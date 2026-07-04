<script setup lang="ts">
import {ref} from "vue";
import {addOrUpdateUserApi, getUserApi, isUserNameExistApi, type User} from "@/api/user/userApi.ts";

const visible = ref(false);
const isUpdate = ref(false);
const userForm = ref()
const userDialog=ref()
const submitting=ref(false)
const model = ref<User>({
  username: '',
  fullName: '',
  password: '',
  userId: ''
})
const emit = defineEmits<{
  submitSuccess: []
}>()
const rules = {
  username: [
    {required: true, message: '请输入用户名', trigger: 'blur'},
    {max:20,message: '用户名最大长度为20',trigger: 'blur'},
    { pattern: /^[a-zA-Z0-9-_]+$/, message: '用户名必须为字母数字下划线或中横线',trigger: 'blur'},
    {validator:async (rule:any,value:any,callback:any)=>{
      if (isUpdate.value){
        callback()
      }else {
        if (value&&value.length>0){
          let isNameExist:boolean= await isUserNameExistApi(value)
          if (isNameExist){
            callback(new Error('用户名已经存在'))
          }
        }else {
          callback()
        }
      }
    },trigger: 'blur'}
  ],
  password: [
    {required: true, message: '请输入用户密码', trigger: 'blur'},
    {max:10,message: '密码最大长度为10',trigger: 'blur'}
  ],
  fullName: [
    {required: true, message: '请输入姓名', trigger: 'blur'},
    {max:10,message: '姓名最大长度为10', trigger: 'blur'}
  ]
}
function beforeClose(done:()=>{}){
  submitting.value = false
  isUpdate.value = false
  model.value={
    username: '',
    fullName: '',
    password: '',
    userId: ''
  }
  done()
}
function submitUser() {
  userForm.value.validate(async (valid: boolean) => {
    if (valid) {
      submitting.value = true
      await addOrUpdateUserApi(model.value)
      submitting.value = false
      userDialog.value.handleClose()
      emit('submitSuccess')
    }
  })
}

defineExpose({
  show: async function (username:string) {
    if (username){
      isUpdate.value = true
      submitting.value = true
      model.value=await getUserApi(username)
      submitting.value = false
    }else {
      console.log('新增')
    }
    visible.value = true;
  }
})
</script>

<template>
  <el-dialog ref="userDialog" v-model="visible" :before-close="beforeClose" title="用户信息" width="600px" draggable destroy-on-close>
    <el-form ref="userForm" v-loading="submitting" :model="model" :rules="rules" label-width="75px" label-suffix=":">
      <el-form-item label="用户名" required prop="username">
        <el-input v-model="model.username" placeholder="请输入用户名" :disabled="isUpdate"/>
      </el-form-item>
      <el-form-item label="密码" required prop="password">
        <el-input v-model="model.password" show-password type="password" placeholder="请输入用户密码"/>
      </el-form-item>
      <el-form-item label="姓名" required prop="fullName">
        <el-input v-model="model.fullName" placeholder="请输入姓名"/>
      </el-form-item>
    </el-form>
    <template #footer>
      <div class="dialog-footer">
        <el-button @click="userDialog.handleClose()">取消</el-button>
        <el-button type="primary" @click="submitUser" :loading="submitting">确定</el-button>
      </div>
    </template>
  </el-dialog>
</template>

<style scoped>
.dialog-footer {
  display: flex;
  flex-direction: row;
  justify-content: center;
  align-items: center;
}
</style>