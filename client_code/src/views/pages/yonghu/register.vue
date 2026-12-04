<template>
  <div class="register_view">
    <div class="form" style="z-index: 1">
      <div class="logo"></div>
      <div class="projectName">{{ projectName }}注册</div>
      <div class="register_form">
        <div class="list_item">
          <div class="list_label">账号：</div>
          <el-input
            class="list_inp"
            v-model="registerForm.zhanghao"
            placeholder="请输入账号"
            type="text"
          />
        </div>
        <div class="list_item">
          <div class="list_label">密码：</div>
          <el-input
            class="list_inp"
            v-model="registerForm.mima"
            placeholder="请输入密码"
            type="password"
            show-password
          />
        </div>
        <div class="list_item">
          <div class="list_label">确认密码：</div>
          <el-input
            class="list_inp"
            v-model="registerForm.mima2"
            type="password"
            placeholder="请输入确认密码"
            show-password
          />
        </div>
        <div class="list_item">
          <div class="list_label">姓名：</div>
          <el-input
            class="list_inp"
            v-model="registerForm.xingming"
            placeholder="请输入姓名"
            type="text"
          />
        </div>
        <div class="list_item">
          <div class="list_label">性别：</div>
          <el-select
            class="list_sel"
            v-model="registerForm.xingbie"
            placeholder="请选择性别"
          >
            <el-option
              v-for="item in yonghuxingbieLists"
              :label="item"
              :value="item"
            ></el-option>
          </el-select>
        </div>
        <div class="list_item">
          <div class="list_label">头像：</div>
          <div class="list_file_list">
            <uploads
              action="file/upload"
              tip="请上传头像"
              :fileUrls="registerForm.touxiang ? registerForm.touxiang : ''"
              @change="touxiangUploadSuccess"
            >
            </uploads>
          </div>
        </div>
        <div class="list_item">
          <div class="list_label">手机：</div>
          <el-input
            class="list_inp"
            v-model="registerForm.shouji"
            placeholder="请输入手机"
            type="text"
          />
        </div>
      </div>

      <div class="btn">
        <el-button class="register" @click="handleRegister">注册</el-button>
      </div>
      <div class="back" @click="close">已有账号，直接登录</div>
      <div class="form-circle1"></div>
      <div class="form-circle2"></div>
    </div>
    <div class="circle1"></div>
    <div class="circle2"></div>
  </div>
</template>
<script setup>
import { ref, getCurrentInstance, nextTick, onMounted } from 'vue'
const context = getCurrentInstance()?.appContext.config.globalProperties
const projectName = context.$project.projectName
//获取注册类型
import { useRoute } from 'vue-router'
const route = useRoute()
const tableName = ref('yonghu')

//公共方法
const getUUID = () => {
  return new Date().getTime()
}
const registerForm = ref({
  xingbie: '',
})
const yonghuxingbieLists = ref([])
const init = () => {
  yonghuxingbieLists.value = '男,女'.split(',')
}
const touxiangUploadSuccess = (fileUrls) => {
  registerForm.value.touxiang = fileUrls
}

//注册按钮
const handleRegister = () => {
  let url = tableName.value + '/register'
  if (!registerForm.value.zhanghao) {
    context?.$toolUtil.message(`账号不能为空`, 'error')
    return false
  }
  if (!registerForm.value.mima) {
    context?.$toolUtil.message(`密码不能为空`, 'error')
    return false
  }
  if (registerForm.value.mima != registerForm.value.mima2) {
    context?.$toolUtil.message('两次密码输入不一致', 'error')
    return false
  }
  if (!registerForm.value.xingming) {
    context?.$toolUtil.message(`姓名不能为空`, 'error')
    return false
  }
  if (!registerForm.value.xingbie) {
    context?.$toolUtil.message(`性别不能为空`, 'error')
    return false
  }
  if (registerForm.value.touxiang != null) {
    registerForm.value.touxiang = registerForm.value.touxiang.replace(
      new RegExp(context?.$config.url, 'g'),
      '',
    )
  }
  if (!registerForm.value.touxiang) {
    context?.$toolUtil.message(`头像不能为空`, 'error')
    return false
  }
  if (!registerForm.value.shouji) {
    context?.$toolUtil.message(`手机不能为空`, 'error')
    return false
  }
  if (
    registerForm.value.shouji &&
    !context?.$toolUtil.isMobile(registerForm.value.shouji)
  ) {
    context?.$toolUtil.message(`手机应输入手机格式`, 'error')
    return false
  }
  context
    ?.$http({
      url: url,
      method: 'post',
      data: registerForm.value,
    })
    .then((res) => {
      context?.$toolUtil.message('注册成功', 'success', (obj) => {
        context?.$router.push({
          path: '/login',
        })
      })
    })
}
//返回登录
const close = () => {
  context?.$router.push({
    path: '/login',
  })
}
init()
onMounted(() => {})
</script>
<style lang="scss">
.register_view {
  background-image: url('http://localhost:9080/hospitalRegistration/file/57003a2f20a04759871f08f44a4f3efc.jpg') !important;
}
.register_view {
  background: url(http://localhost:9080/hospitalRegistration/file/8c39bea6783e486b8294acf31e3dc245.jpg)
    no-repeat center top / cover;
  min-height: 100vh;
  display: flex;
  align-items: center;
  justify-content: center;
  position: relative;
  overflow: hidden;
  padding: 50px;
}

.register_view .form {
  background: #fcfcf4;
  width: 700px;
  box-shadow: 0 10px 25px rgba(0, 0, 0, 0.1);
  padding: 50px 60px 30px 60px;
  border-radius: 24px;
  position: relative;
  overflow: hidden;
  text-align: center;
}

.register_view .projectName {
  font-size: 24px;
  color: var(--theme);
  font-weight: 700;
  width: 100%;
  text-align: center;
  margin-top: 20px;
  text-shadow: 1px 1px 2px rgba(0, 0, 0, 0.3);
}
.register_view .logo {
  background: url(http://localhost:9080/hospitalRegistration/file/889d208e5ddd4107bce6600713cdf6d1.webp);
  background-size: 100% 100%;
  width: 80px;
  height: 80px;
  animation: float 3s ease-in-out infinite;
  margin: 0 auto;
  display: none;
}
@keyframes float {
  0%,
  100% {
    transform: translateY(0);
  }
  50% {
    transform: translateY(-10px);
  }
}

.register_view .register_form {
  text-align: left;
  display: flex;
  flex-direction: column;
  margin-top: 40px;
  padding: 0 0px;
}

.register_view .list_item {
  display: flex;
  align-items: center;
  margin-bottom: 20px;
}

.register_view .list_label {
  width: 130px;
  text-align: right;
}

.register_view .list_item .list_inp {
  flex: 1;
}
.register_view .list_item .el-select {
  flex: 1;
}
.register_view .list_item .list_date {
  flex: 1;
}

.register_view .list_code {
  display: flex;
}
.register_view .list_code .list_code_btn {
  background: #fff;
  color: #333;
  border-radius: 10px;
  border: 2px dashed #2b2d42;
  height: var(--input-height);
  line-height: var(--input-height);
}

.register_view .list_item .el-input__wrapper {
  border: none;
  outline: none;
  box-shadow: none !important;
  padding: 0;
  background: none !important;
}

.register_view .list_item .el-input__inner {
  background: #fff;
  height: var(--input-height);
  line-height: var(--input-height);
  border: 2px solid var(--theme30);
  padding: 0 10px;
  border-radius: 6px;
}
.register_view .list_item .el-input__inner:focus {
  border: 2px solid var(--theme);
}

.register_view .list_item .list_date {
  background: #fff;
  height: var(--input-height);
  line-height: var(--input-height);
  border: 2px solid var(--theme30);
  padding: 0 10px;
  border-radius: 6px;
}
.register_view .list_item .list_date .el-input__inner {
  background: none;
  height: var(--input-height);
  line-height: var(--input-height);
  border: 0px solid rgba(193, 42, 49, 0.3);
  padding: 0 0px;
  border-radius: 0px;
}
.register_view .list_item .list_date .el-input__inner:focus {
  border: 0px solid rgba(193, 42, 49, 1);
}

.register_view .list_item .el-select .el-select__wrapper {
  background: #fff;
  height: var(--input-height);
  line-height: var(--input-height);
  box-shadow: none;
  border: 2px solid var(--theme30);
  padding: 0 10px;
  border-radius: 6px;
}
.register_view .list_item .el-select .el-select__wrapper:focus {
  border: 2px solid var(--theme);
}

.register_view .list_code_item {
  display: flex;
  gap: 20px;
}

.el-upload-list--picture-card {
  --el-upload-list-picture-card-size: 80px;
}
.el-upload--picture-card {
  --el-upload-picture-card-size: 80px;
}
.el-upload__tip {
  color: var(--el-text-color-regular);
  font-size: 14px;
  margin-top: 8px;
}
.el-radio__input.is-checked .el-radio__inner {
  background: var(--theme);
  border-color: var(--theme);
}
.el-radio__input.is-checked + .el-radio__label {
  color: var(--theme);
}
.el-upload-dragger .el-upload__text em {
  color: var(--theme);
}
.el-checkbox__input.is-checked + .el-checkbox__label {
  color: var(--theme);
}

.register_view .list_item .el-upload {
  --el-upload-dragger-padding-horizontal: 10px;
  --el-upload-dragger-padding-vertical: 10px;
}
.register_view .list_item .el-upload-dragger .el-icon--upload {
  color: var(--el-text-color-placeholder);
  font-size: 60px;
  line-height: 1;
  margin-bottom: 0px;
}

.el-checkbox__input.is-checked .el-checkbox__inner {
  background-color: var(--theme);
  border-color: var(--theme);
}

.register_view .btn {
  width: 100%;
  padding-left: 130px;
}
.register_view .btn .register {
  background: var(--theme);
  border: none;
  color: #fff;
  width: 100%;
  margin-top: 30px;
  height: 40px;
  font-size: 18px;
}

.register_view .back {
  width: 100%;
  padding-left: 130px;
  margin: 20px auto;
}
</style>
