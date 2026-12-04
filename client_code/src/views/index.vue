<template>
  <div id="index" class="main-containers">
    <div class="index_top">
      <div class="top-header">
        <div class="projectName">{{ projectName }}</div>

        <el-button v-if="!Token" class="login" @click="loginClick">
          <el-icon><User /></el-icon>登录
        </el-button>

        <div class="user" v-if="Token">
          <!-- 日历图标 -->
          <div class="calendar-icon-wrapper" @click="calendarVisible = true">
            <el-icon :size="22">
              <Calendar />
            </el-icon>
          </div>

          <el-dropdown class="avatar-container" trigger="hover">
            <div class="avatar-wrapper">
              <img
                class="user-avatar"
                :src="store.getters['user/avatar']"
                style="width: 50px"
              />
              <div class="nickname">{{ store.getters['user/showName'] }}</div>
              <el-icon class="el-icon-arrow-down">
                <arrow-down />
              </el-icon>
            </div>
            <template #dropdown>
              <el-dropdown-menu class="user-dropDown" slot="dropdown">
                <el-dropdown-item @click="menuHandler('center')" class="center">
                  <span>个人中心</span>
                </el-dropdown-item>
                <el-dropdown-item @click="loginOut" class="loginOut">
                  <span>退出登录</span>
                </el-dropdown-item>
              </el-dropdown-menu>
            </template>
          </el-dropdown>
        </div>
      </div>
      <div class="menu-wrapper">
        <el-scrollbar wrap-class="scrollbar-wrapper" class="menu_scrollbar">
          <el-menu
            :unique-opened="true"
            :default-active="menuIndex"
            class="menu_view"
            mode="horizontal"
            @select="menuChange"
            :key="menuIndex"
            :ellipsis="false"
          >
            <el-menu-item
              class="first-item"
              index="/index/home"
              @click="menuHandler('/')"
            >
              <i class="iconfont icon-zhuye2"></i>
              <template #title>
                <span>首页</span>
              </template>
            </el-menu-item>
            <template v-for="(menu, index) in menuList" :key="menu.menu">
              <el-sub-menu
                v-if="menu.child.length > 1"
                :index="menu.name"
                class="first-item"
                :teleported="true"
              >
                <template #title>
                  <i class="iconfont" :class="menu.icon"></i>
                  <span>{{ menu.name }}</span>
                </template>
                <el-menu-item
                  class="second-item"
                  v-for="(child, index1) in menu.child"
                  :key="index1"
                  :index="child.url"
                  @click="menuHandler(child.url)"
                  >{{ child.name }}
                </el-menu-item>
              </el-sub-menu>
              <el-menu-item
                v-else
                :index="menu.child[0].url"
                class="first-item"
                @click="menuHandler(menu.child[0].url)"
              >
                <i class="iconfont" :class="menu.icon"></i>
                <template #title>
                  <span>{{ menu.child[0].name }}</span>
                </template>
              </el-menu-item>
            </template>
            <el-menu-item
              v-if="Token"
              :index="`/index/${context.$toolUtil.storageGet(
                'frontSessionTable',
              )}Center`"
              class="first-item"
              @click="menuHandler('center')"
            >
              <i class="iconfont icon-user1"></i>
              <template #title>
                <span>个人中心</span>
              </template>
            </el-menu-item>
          </el-menu>
        </el-scrollbar>
      </div>

      <div class="rotation_view">
        <mySwiper
          :type="3"
          :data="rotationList"
          :autoHeight="false"
          :autoplay="true"
          :loop="false"
          :navigation="false"
          :pagination="true"
          paginationType="2"
          :scrollbar="false"
          slidesPerView="1"
          spaceBetween="20"
          :centeredSlides="false"
          :freeMode="false"
          effectType="0"
          direction="horizontal"
        >
          <template #default="scope">
            <img
              :src="scope.row.value ? baseUrl + scope.row.value : ''"
              @click="carouselClick(scope.row.url)"
            />
          </template>
        </mySwiper>
      </div>
    </div>
    <el-scrollbar class="contain_view body-containers">
      <router-view :key="routerKey" />
      <el-backtop :right="100" :bottom="100" />
      <div class="bottom_view ql-snow ql-editor"></div>
    </el-scrollbar>
    <el-dialog
      v-model="remindVisibie"
      :title="remindForm.title"
      append-to-body
      width="60%"
    >
      <div v-html="remindForm.content"></div>
    </el-dialog>

    <!-- 日历弹窗 -->
    <el-dialog
      v-model="calendarVisible"
      title="日历"
      width="800px"
      :append-to-body="true"
    >
      <div class="calendar-wrapper">
        <div class="calendar-header">
          <el-button @click="prevYear" size="small">上一年</el-button>
          <el-button @click="prevMonth" size="small">上一月</el-button>
          <span class="current-date">{{ currentYear }}年{{ currentMonth }}月</span>
          <el-button @click="nextMonth" size="small">下一月</el-button>
          <el-button @click="nextYear" size="small">下一年</el-button>
        </div>

        <table class="custom-calendar">
          <thead>
            <tr>
              <th v-for="(item,index) in calendarHeads" :key="index">{{item}}</th>
            </tr>
          </thead>
          <tbody>
            <tr v-for="(week,weekIndex) in calendarWeeks" :key="weekIndex">
              <td
                v-for="(day,dayIndex) in week.days"
                :key="dayIndex"
                :class="{
                  'other-month': day.isOther,
                  'today': day.isToday,
                  'has-schedule': day.hasSchedule
                }"
                @click="handleDayClick(day)"
              >
                <div class="calendar-day">
                  <div class="day-number">{{day.day}}</div>
                  <div class="day-lunar">{{day.text}}</div>
                  <div class="schedule-dot" v-if="day.hasSchedule"></div>
                </div>
              </td>
            </tr>
          </tbody>
        </table>
      </div>
    </el-dialog>

    <!-- 日程详情弹窗 -->
    <el-dialog v-model="scheduleDialogVisible" title="日程详情" width="600px" :append-to-body="true">
      <div v-if="selectedDateSchedules.length === 0" class="no-schedule">
        该日期暂无日程安排
      </div>
      <div v-else>
        <div v-for="schedule in selectedDateSchedules" :key="schedule.id" class="schedule-item">
          <div class="schedule-title">{{ schedule.title }}</div>
          <div class="schedule-content">{{ schedule.content }}</div>
          <div class="schedule-meta">
            <span class="type-tag">{{ schedule.type }}</span>
            <span class="schedule-date">{{ schedule.date }}</span>
          </div>
        </div>
      </div>
    </el-dialog>
  </div>
</template>
<script setup>
import menu from '@/utils/menu'
import axios from 'axios'
const moment = window.moment
import { Calendar } from '@element-plus/icons-vue'
import {
  ref,
  onBeforeUnmount,
  onMounted,
  getCurrentInstance,
  nextTick,
  computed,
  watch,
  provide,
} from 'vue'
import { useRouter, useRoute } from 'vue-router'
import { useStore } from 'vuex'
const store = useStore()
const router = useRouter()
const route = useRoute()
const context = getCurrentInstance()?.appContext.config.globalProperties
const baseUrl = ref(context.$config.url)
const projectName = ref(`医院预约挂号系统`)
const Token = ref('')

// 日历相关
const calendarVisible = ref(false)
const calendarValue = ref(new Date())
const currentYear = computed(() => calendarValue.value.getFullYear())
const currentMonth = computed(() => calendarValue.value.getMonth() + 1)
const calendarHeads = ref(['一', '二', '三', '四', '五', '六', '日'])
const calendarWeeks = ref([])
const scheduleList = ref([])
const scheduleDialogVisible = ref(false)
const selectedDateSchedules = ref([])

// 渲染日历
const renderCalendar = (year, month, weekStart = 1) => {
  const months = window.SolarMonth.fromYm(year, month)
  const weeks = []

  months.getWeeks(weekStart).forEach(w => {
    const week = {
      index: 0,
      days: []
    }
    week.index = w.getIndexInYear()
    const days = []
    w.getDays().forEach(d => {
      days.push(buildDay(d, month))
    })
    week.days = days
    weeks.push(week)
  })
  return weeks
}

const buildDay = (d, month) => {
  const lunar = d.getLunar()
  const now = window.Solar.fromDate(new Date())
  const day = {
    day: 0,
    text: '',
    isFestival: false,
    isToday: false,
    isOther: false,
    hasSchedule: false,
    dateStr: '',
  }
  day.day = d.getDay()
  let text = lunar.getDayInChinese()
  if (1 === d.getDay()) {
    text = lunar.getMonthInChinese() + '月'
  }
  let festivals = d.getFestivals()
  if (festivals.length > 0) {
    text = festivals[0]
    day.isFestival = true
  }
  festivals = lunar.getFestivals()
  if (festivals.length > 0) {
    text = festivals[0]
    day.isFestival = true
  }
  const jq = lunar.getJieQi()
  if (jq) {
    text = jq
    day.isFestival = true
  }
  day.text = text
  if (d.toYmd() === now.toYmd()) {
    day.isToday = true
  }
  if (d.getMonth() !== month) {
    day.isOther = true
  }
  day.dateStr = d.toYmd()
  const scheduleInfo = scheduleList.value.find(item => item.date === day.dateStr)
  if (scheduleInfo) {
    day.hasSchedule = true
  }
  return day
}

// 获取日程数据
const getSchedules = () => {
  if (!Token.value) return

  context.$http.get('calendarschedule/page', {
    params: {
      page: 1,
      limit: 999,
      sort: 'date',
      order: 'asc',
    }
  }).then(res => {
    scheduleList.value = res.data.data.list
    calendarWeeks.value = renderCalendar(calendarValue.value.getFullYear(), calendarValue.value.getMonth() + 1)
  }).catch(err => {
    console.log('获取日程失败:', err)
  })
}

// 点击日期查看详情
const handleDayClick = (day) => {
  selectedDateSchedules.value = scheduleList.value.filter(schedule => schedule.date === day.dateStr)
  scheduleDialogVisible.value = true
}

const prevYear = () => {
  const date = new Date(calendarValue.value)
  date.setFullYear(date.getFullYear() - 1)
  calendarValue.value = date
  calendarWeeks.value = renderCalendar(date.getFullYear(), date.getMonth() + 1)
}

const nextYear = () => {
  const date = new Date(calendarValue.value)
  date.setFullYear(date.getFullYear() + 1)
  calendarValue.value = date
  calendarWeeks.value = renderCalendar(date.getFullYear(), date.getMonth() + 1)
}

const prevMonth = () => {
  const date = new Date(calendarValue.value)
  date.setMonth(date.getMonth() - 1)
  calendarValue.value = date
  calendarWeeks.value = renderCalendar(date.getFullYear(), date.getMonth() + 1)
}

const nextMonth = () => {
  const date = new Date(calendarValue.value)
  date.setMonth(date.getMonth() + 1)
  calendarValue.value = date
  calendarWeeks.value = renderCalendar(date.getFullYear(), date.getMonth() + 1)
}

// 监听日历弹窗打开
watch(calendarVisible, (newVal) => {
  if (newVal) {
    getSchedules()
  }
})

if (localStorage.getItem('frontToken') && !store.getters['user/session'].id) {
  store.dispatch('user/getSession')
}
onBeforeUnmount(() => {
  clearTimeout(timesAll.value)
  clearTimeout(timesOnce.value)
  context.$notify.closeAll()
})
// 获取默认菜单index
const setMenuIndex = (path) => {
  if (path) {
    menuIndex.value = path.replace('Detail', 'List')
  } else {
    menuIndex.value = ''
  }
}
// 默认菜单index
const menuIndex = ref('')
const routerKey = ref(Math.random())
watch(
  () => router.currentRoute.value,
  (value, oldValue) => {
    Token.value = context?.$toolUtil.storageGet('frontToken')
    if (value.path == oldValue?.path) {
      //改变路由query时重新加载router-view
      routerKey.value = Math.random()
    }
    if (value.query.centerType) {
      setMenuIndex()
    } else {
      setMenuIndex(value.path)
    }
  },
  {
    immediate: true,
  },
)
const init = () => {
  // 获取菜单
  getMenu()
  // 赋值token
  Token.value = context?.$toolUtil.storageGet('frontToken')
  // 轮播图
  getRotationList()
  if (Token.value) {
    getSession()
    getRecommendAll()
    getRecommendOnce()
  }
}
// 切换菜单保存index
const menuChange = (e) => {
  if (e == 'chat') return
}
// 轮播图
const rotationList = ref([])
const getRotationList = () => {
  context
    ?.$http({
      url: 'config/list',
      method: 'get',
      params: {
        page: 1,
        limit: 3,
      },
    })
    .then((res) => {
      rotationList.value = res.data.data.list
    })
}

// 轮播图跳转
const carouselClick = (url) => {
  if (url) {
    if (url.startsWith('http')) {
      window.open(url)
    } else {
      context.$router.push(url)
    }
  }
}
const menuList = ref([])
const role = ref('')
const getMenu = () => {
  let params = {
    page: 1,
    limit: 1,
    sort: 'id',
  }
  context
    ?.$http({
      url: 'menu/list',
      method: 'get',
      params: params,
    })
    .then((res) => {
      context?.$toolUtil.storageSet('menus', res.data.data.list[0].menujson)
    })
  menuList.value = context?.$config.menuList
}
const loginClick = () => {
  context?.$toolUtil.storageSet('toPath', window.history.state.current)
  router.push('/login')
}
const loginOut = () => {
  store.dispatch('user/loginOut')
  context?.$toolUtil.message('退出成功', 'success')
  context?.$toolUtil.storageClear()
  router.replace('/index/home')
  Token.value = ''
}
const remindVisibie = ref(false)
const remindForm = ref({})
const timesAll = ref(null)
const timesOnce = ref(null)

const getRecommendAll = async () => {
  let res = await context.$http.get('popupremind/list', {
    params: { type: '全局' },
  })
  let list = res.data.data.list
  for (let x in list) {
    if (new Date() > new Date(list[x].remindTime)) {
      let obj = await context.$http.get('storeup/page', {
        params: { refid: list[x].id, tablename: 'popupremind', type: '61' },
      })
      if (!obj.data.data.list.length) {
        context.$notify({
          title: list[x].title,
          dangerouslyUseHTMLString: true,
          message: list[x].brief,
          duration: 0,
          position: 'bottom-right',
          onClick() {
            remindForm.value = list[x]
            remindVisibie.value = true
          },
        })
        context.$http.post('storeup/add', {
          userid: store.getters['user/session'].id,
          refid: list[x].id,
          tablename: 'popupremind',
          name: list[x].title,
          type: '61',
          picture: '',
        })
      }
    }
  }
  timesAll.value = setTimeout(() => {
    getRecommendAll()
  }, 10000)
}
const getRecommendOnce = async () => {
  if (!localStorage.getItem('frontToken')) return
  let res = await context.$http.get('popupremind/page', {
    params: { type: '私人' },
  })
  let list = res.data.data.list
  for (let x in list) {
    if (new Date() > new Date(list[x].remindTime)) {
      let obj = await context.$http.get('storeup/page', {
        params: { refid: list[x].id, tablename: 'popupremind', type: '61' },
      })
      if (!obj.data.data.list.length) {
        context.$notify({
          title: list[x].title,
          dangerouslyUseHTMLString: true,
          message: list[x].brief,
          duration: 0,
          position: 'top-right',
          onClick() {
            remindForm.value = list[x]
            remindVisibie.value = true
          },
        })
        context.$http.post('storeup/add', {
          userid: store.getters['user/session'].id,
          refid: list[x].id,
          tablename: 'popupremind',
          name: list[x].title,
          type: '61',
          picture: '',
        })
      }
    }
  }
  timesOnce.value = setTimeout(() => {
    getRecommendOnce()
  }, 10000)
}
//菜单跳转
const menuHandler = (name) => {
  if (name == 'center') {
    name = `${context?.$toolUtil.storageGet('frontSessionTable')}Center`
    menuChange('center')
  }
  router.push(name)
}
// 获取用户信息
const getSession = () => {
  context
    ?.$http({
      url: `${context?.$toolUtil.storageGet('frontSessionTable')}/session`,
      method: 'get',
    })
    .then((res) => {
      context?.$toolUtil.storageSet('userid', res.data.data.id)
      if (context?.$toolUtil.storageGet('frontSessionTable') == 'yonghu') {
        context?.$toolUtil.storageSet('frontName', res.data.data.zhanghao)
      }
      if (context?.$toolUtil.storageGet('frontSessionTable') == 'yonghu') {
        context?.$toolUtil.storageSet(
          'headportrait',
          res.data.data.touxiang || '',
        )
      }
      if (context?.$toolUtil.storageGet('frontSessionTable') == 'yisheng') {
        context?.$toolUtil.storageSet(
          'frontName',
          res.data.data.yishengzhanghao,
        )
      }
      if (context?.$toolUtil.storageGet('frontSessionTable') == 'yisheng') {
        context?.$toolUtil.storageSet(
          'headportrait',
          res.data.data.touxiang || '',
        )
      }
      if (
        context?.$toolUtil.storageGet('frontSessionTable') ==
        'yaofangguanliyuan'
      ) {
        context?.$toolUtil.storageSet('frontName', res.data.data.guanlizhanghao)
      }
      if (
        context?.$toolUtil.storageGet('frontSessionTable') ==
        'yaofangguanliyuan'
      ) {
        context?.$toolUtil.storageSet(
          'headportrait',
          res.data.data.touxiang || '',
        )
      }
    })
}
init()
</script>
<style lang="scss">
.el-aside {
  transition: width 0.15s;
  -webkit-transition: width 0.15s;
  -moz-transition: width 0.15s;
  -webkit-transition: width 0.15s;
  -o-transition: width 0.15s;
}
.chat-badge {
  position: absolute;
  background: red;
  color: rgb(255, 255, 255);
  font-size: 12px;
  border-radius: 14px;
  padding: 0 4px;
  height: 14px;
  display: flex;
  justify-content: center;
  align-items: center;
  top: -4px;
  right: -10px;
}
.index_top .top-header {
  background: #2b2d43;
  display: flex;
  align-items: center;
  padding: 10px 7%;
  gap: 16px;
  color: #fff;
}
.index_top .projectName {
  margin-right: auto;
  font-size: 20px;
  color: #fff;
  font-weight: 500;
}
.index_top .weather {
  display: flex;
  color: #fff;
}
.index_top .notice-btn {
  background: none;
  border: none;
  color: #fff;
}
.index_top .login {
  background: none;
  border: 1px solid #ffffff50;
  color: #fff;
}

.index_top .avatar-wrapper {
  display: flex;
  align-items: center;
  gap: 6px;
}
.index_top img.user-avatar {
  width: 40px !important;
  height: 40px;
}
.index_top .avatar-wrapper .nickname {
  color: #fff;
}
.index_top .avatar-wrapper .el-icon {
  color: #fff;
}

.bottom_view {
  width: 100%;
  min-height: 100px;
  background: #2b2d43;
  padding: 20px 0;
  color: #fff;
  display: flex;
  flex-wrap: wrap;
  align-items: center;
  align-content: center;
  justify-content: center;
}

.el-backtop {
  right: 40px !important;
}
.main-containers {
  background: url(http://localhost:9080/hospitalRegistration/file/1f4d51c39fd844f0ac5619aaf0b75f8d.jpg);
}

.menu-wrapper {
  background: none;
}
.menu-wrapper ul.el-menu.el-menu--horizontal.menu_view {
  width: calc(100% - 0px);
  margin: 0 auto;
  border-top: 0px solid #f0f0f0;
  font-size: 16px;
  line-height: 50px;
  height: 50px;
  background: var(--theme);
  padding: 0 7%;
}
.menu-wrapper .el-menu--horizontal.el-menu {
  border-bottom: 0px;
}

.menu-wrapper .el-menu--horizontal > .el-menu-item {
  align-items: center;
  border-bottom: 0px solid transparent;
  color: #fff;
  font-size: 16px;
}
.menu-wrapper .el-menu--horizontal > .el-menu-item:hover {
  background: var(--theme2) !important;
  color: #fff !important;
}
.menu-wrapper .el-menu--horizontal > .el-menu-item.is-active {
  background: var(--theme2) !important;
  color: #fff !important;
  border-bottom: none;
}

.menu-wrapper .menu_view .first-item {
  position: relative;
}
.menu-wrapper .menu_view .first-item .el-sub-menu__title {
  color: #fff;
  font-size: 16px;
}
.menu-wrapper .menu_view .first-item .el-sub-menu__title:hover {
  background: var(--theme2);
  color: #fff;
}
.menu-wrapper
  .el-menu--horizontal
  > .el-sub-menu.is-active
  .el-sub-menu__title {
  background: var(--theme2);
  border-bottom: none;
}
.menu-wrapper .el-menu--horizontal > .el-menu-item.is-active,
.menu-wrapper
  .el-menu--horizontal
  > .el-sub-menu.is-active
  .el-sub-menu__title {
  background: var(--theme2);
  color: #fff !important;
  font-size: inherit;
}
.menu-wrapper .el-menu--horizontal .el-menu-item:not(.is-disabled):focus,
.menu-wrapper .el-menu--horizontal .el-menu-item:not(.is-disabled):hover {
  background: var(--theme-light4);
}

.menu-wrapper .menu_wrapper {
  --el-menu-bg-color: none;
  --el-menu-active-color: var(--theme-dark);
}
.menu-wrapper .el-menu--horizontal > .el-menu-item .el-sub-menu__icon-more {
  color: #fff;
}

.menu-wrapper .el-menu--popup {
  border: none;
  border-radius: var(--el-border-radius-small);
  box-shadow: var(--el-box-shadow-light);
  min-width: 200px;
  padding: 0px 0;
  z-index: 100;
}
.menu-wrapper .el-menu--popup .second-item:hover {
  background: #f46036 !important;
  color: #fff !important;
}

.menu-wrapper i.el-icon.el-sub-menu__icon-more {
  color: #fff;
}
.rotation_view {
  width: 100%;
  padding: 0 7%;
  margin: 20px 0;
}
.rotation_view .swiper {
  height: 380px;
}
.rotation_view .swiper-slide img {
  width: 100%;
  height: 100%;
  object-fit: cover;
  border-radius: 4px;
}
.swiper-pagination-bullet-active {
  background: var(--theme);
}
.breadcrumb-wrapper {
  display: flex;
  justify-content: space-between;
  align-items: center;
  width: 100%;
  padding: 10px;
}

.chat_view {
  display: flex;
  flex-direction: column;
  margin: 0px 0px;
  padding: 0px 0px 0px;
  background: #fff;
  border: 0px solid rgb(221, 221, 221);
  border-radius: 4px;
  font-size: 16px;
}

.chat_view .chat-content {
  margin: 0px 0px 30px;
  padding: 0px 0px 30px;
  max-height: 300px;
  height: 300px;
  overflow-y: scroll;
  border: 1px solid rgb(221, 221, 221) !important;
  background: rgb(255, 255, 255) !important;
  border-radius: 0px;
}

.chat_view .chat-content .chat-item .chat_time {
  width: 100%;
  text-align: center;
  font-size: 16px;
  color: rgb(153, 153, 153);
  padding: 4px 0px;
  position: absolute;
  top: 0;
}

.chat_view .chat-content .chat-item .left-content {
  margin: 0px 0px 10px;
  padding: 10px;
  display: inline-flex;
  max-width: 80%;
}

.chat_view .chat-content .chat-item .left-content .text-content {
  background-color: rgb(240, 249, 235);
  color: rgb(103, 194, 58);
}

.chat_view .chat-content .chat-item .chat_img {
  width: 120px;
  margin: 0 10px;
}

.chat_view .chat-content .chat-item .right-content {
  margin: 0px 0px 10px;
  padding: 10px;
  display: inline-flex;
  margin-left: auto;
  max-width: 80%;
}

.chat_view .chat-content .chat-item .right-content .text-content {
  background-color: rgb(253, 246, 236);
  color: rgb(230, 162, 60);
}

.chat_view .input_box {
  display: flex;
  align-items: center;
}

.chat_view .input_box .el-textarea {
  position: relative;
  display: inline-block;
  width: 100%;
  vertical-align: bottom;
  font-size: 14px;
}

.chat_view .save_box {
  width: 100%;
  display: flex;
  margin: 10px 0px 0px;
}

.chat_view .save_box .el-button--primary {
  margin: 0px 10px 0px 0px;
  padding: 0px 24px;
  width: auto;
  height: 36px;
  font-size: 14px;
  color: rgb(255, 255, 255);
  border-radius: 4px;
  border: 0px solid rgb(252, 203, 130);
  background: var(--theme);
  cursor: pointer;
  min-width: 110px;
}

.chat_view .input_box {
  display: flex;
  flex-wrap: wrap;
}

.chat_view .actionBar {
  width: 100%;
  display: flex;
  align-items: center;
  gap: 10px;
}
.chat_view .upload {
  display: flex;
}

.chat_view .input-row {
  width: 100%;
}

.chat_view .send-box {
  margin-left: auto;
}

.chat_view .input_box {
  background: #fff;
  padding: 14px 20px;
  border: 1px solid #ddd;
}
.chat_view .el-textarea__inner {
  border: none !important;
  box-shadow: none !important;
  resize: none !important;
}
.chat_view .el-textarea__inner:focus {
  outline: none !important;
  box-shadow: none !important;
}

.chat-item {
  display: flex;
  padding-top: 24px;
  position: relative;
}

.right-content .user {
  order: 2;
  margin-left: 10px;
}
.left-content .user {
  order: 0;
  margin-right: 10px;
}
.user span {
  display: none;
}

.user img {
  width: 40px !important;
  height: 40px !important;
}

/* 日历图标样式 */
.calendar-icon-wrapper {
  cursor: pointer;
  display: flex;
  align-items: center;
  padding: 10px;
  margin-right: 20px;
  border-radius: 4px;
  transition: all 0.3s;
}

.calendar-icon-wrapper:hover {
  background-color: rgba(0, 0, 0, 0.05);
}

.user {
  display: flex;
  align-items: center;
}

.calendar-wrapper .calendar-header {
  display: flex;
  justify-content: center;
  align-items: center;
  gap: 10px;
  margin-bottom: 20px;
}

.calendar-wrapper .calendar-header .current-date {
  font-size: 16px;
  font-weight: bold;
  min-width: 120px;
  text-align: center;
}

/* 自定义日历表格样式 */
.custom-calendar {
  width: 100%;
  border-collapse: collapse;
  user-select: none;
}

.custom-calendar thead th {
  padding: 12px;
  text-align: center;
  font-weight: bold;
  color: #333;
  border-bottom: 2px solid #e0e0e0;
}

.custom-calendar tbody td {
  padding: 8px;
  text-align: center;
  border: 1px solid #e0e0e0;
  cursor: pointer;
  transition: all 0.3s;
  height: 80px;
  vertical-align: top;
}

.custom-calendar tbody td:hover {
  background-color: #f5f5f5;
}

.custom-calendar tbody td.today {
  background-color: #e3f2fd;
}

.custom-calendar tbody td.other-month {
  color: #999;
}

.custom-calendar tbody td.has-schedule {
  background-color: #fff3e0;
}

.custom-calendar tbody td.has-schedule:hover {
  background-color: #ffe0b2;
}

.calendar-day {
  display: flex;
  flex-direction: column;
  align-items: center;
  position: relative;
}

.day-number {
  font-size: 18px;
  font-weight: bold;
  margin-bottom: 4px;
}

.day-lunar {
  font-size: 12px;
  color: #666;
}

.schedule-dot {
  position: absolute;
  bottom: -4px;
  width: 6px;
  height: 6px;
  background-color: #f56c6c;
  border-radius: 50%;
}

/* 日程详情样式 */
.no-schedule {
  text-align: center;
  padding: 40px;
  color: #999;
  font-size: 14px;
}

.schedule-item {
  padding: 16px;
  margin-bottom: 12px;
  background: #f5f5f5;
  border-radius: 8px;
  border-left: 4px solid var(--theme);
}

.schedule-title {
  font-size: 16px;
  font-weight: bold;
  color: #333;
  margin-bottom: 8px;
}

.schedule-content {
  font-size: 14px;
  color: #666;
  margin-bottom: 8px;
  line-height: 1.6;
}

.schedule-meta {
  display: flex;
  justify-content: space-between;
  align-items: center;
  font-size: 12px;
}

.type-tag {
  background: var(--theme);
  color: white;
  padding: 2px 8px;
  border-radius: 4px;
}

.schedule-date {
  color: #999;
}
</style>
