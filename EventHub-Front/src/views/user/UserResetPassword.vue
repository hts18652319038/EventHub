<script setup>
import { ref } from 'vue'
import { ElMessage } from 'element-plus'
import request from '@/utils/request.js'
import useUserInfoStore from '@/stores/userInfo.js'

const userInfoStore = useUserInfoStore()

const formRef = ref()

// 表单数据
const passwordModel = ref({
  old_pwd: '',
  new_pwd: '',
  re_pwd: ''
})

// 校验两次新密码是否一致
const validateRePwd = (rule, value, callback) => {
  if (value !== passwordModel.value.new_pwd) {
    callback(new Error('两次输入的密码不一致'))
  } else {
    callback()
  }
}

// 校验规则
const rules = {
  old_pwd: [
    { required: true, message: '请输入原密码', trigger: 'blur' }
  ],
  new_pwd: [
    { required: true, message: '请输入新密码', trigger: 'blur' },
    { min: 6, max: 16, message: '密码长度为 6-16 位', trigger: 'blur' }
  ],
  re_pwd: [
    { required: true, message: '请再次输入新密码', trigger: 'blur' },
    { validator: validateRePwd, trigger: 'blur' }
  ]
}

// 重置表单
const resetForm = () => {
  passwordModel.value = {
    old_pwd: '',
    new_pwd: '',
    re_pwd: ''
  }
  formRef.value?.resetFields()
}

// 提交修改密码
const updatePassword = async () => {
  try {
    await formRef.value.validate()

    const result = await request.patch('/user/updatePwd', passwordModel.value)

    ElMessage.success(result.msg || '密码修改成功')

    // 清空用户信息 / token
    userInfoStore.removeInfo?.()
    localStorage.removeItem('token')

    ElMessage.success('请重新登录')

    setTimeout(() => {
      window.location.href = '/login'
    }, 1000)
  } catch (error) {
    console.error('修改密码失败：', error)
    ElMessage.error(error.message || '修改密码失败')
  }
}
</script>

<template>
  <el-card class="page-container">
    <template #header>
      <div class="header">
        <span>修改密码</span>
      </div>
    </template>

    <el-row>
      <el-col :span="12">
        <el-form
            ref="formRef"
            :model="passwordModel"
            :rules="rules"
            label-width="100px"
            status-icon
        >
          <el-form-item label="原密码" prop="old_pwd">
            <el-input
                v-model="passwordModel.old_pwd"
                type="password"
                placeholder="请输入原密码"
                show-password
            />
          </el-form-item>

          <el-form-item label="新密码" prop="new_pwd">
            <el-input
                v-model="passwordModel.new_pwd"
                type="password"
                placeholder="请输入新密码"
                show-password
            />
          </el-form-item>

          <el-form-item label="确认密码" prop="re_pwd">
            <el-input
                v-model="passwordModel.re_pwd"
                type="password"
                placeholder="请再次输入新密码"
                show-password
            />
          </el-form-item>

          <el-form-item>
            <el-button type="primary" @click="updatePassword">修改密码</el-button>
            <el-button @click="resetForm">重置</el-button>
          </el-form-item>
        </el-form>
      </el-col>
    </el-row>
  </el-card>
</template>

<style lang="scss" scoped>
.page-container {
  min-height: 100%;
  box-sizing: border-box;
}

.header {
  display: flex;
  align-items: center;
  justify-content: space-between;
}
</style>
