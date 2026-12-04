<template>
  <div class="home_view">
    <div class="projectTitle">欢迎使用 {{ projectName }}</div>

    <div class="countList">
      <el-collapse-transition v-if="btnAuth('yaopinxinxi', '首页总数')">
        <el-card
          v-show="countTypeList.closeyaopinxinxiCountType"
          class="count-item"
        >
          <template #header>
            <div class="card_head_title">药品信息</div>
            <div class="card_head_right">
              <el-icon
                @click="countTypeClick('hiddenyaopinxinxiCountType')"
                class="showIcons"
                :class="
                  countTypeList.hiddenyaopinxinxiCountType ? 'showIcons1' : ''
                "
              >
                <ArrowUpBold />
              </el-icon>
              <el-icon
                @click="countTypeClick('closeyaopinxinxiCountType')"
                class="closeIcons"
              >
                <CloseBold />
              </el-icon>
            </div>
          </template>
          <el-collapse-transition>
            <div
              class="count_item"
              v-show="countTypeList.hiddenyaopinxinxiCountType"
            >
              <div class="count_title"><span>药品信息总数</span></div>
              <div class="count_num">
                <countTo
                  :startVal="0"
                  :endVal="yaopinxinxiCount"
                  :duration="1000"
                ></countTo>
              </div>
            </div>
          </el-collapse-transition>
        </el-card>
      </el-collapse-transition>
      <el-collapse-transition v-if="btnAuth('yishengyuyue', '首页总数')">
        <el-card
          v-show="countTypeList.closeyishengyuyueCountType"
          class="count-item"
        >
          <template #header>
            <div class="card_head_title">医生预约</div>
            <div class="card_head_right">
              <el-icon
                @click="countTypeClick('hiddenyishengyuyueCountType')"
                class="showIcons"
                :class="
                  countTypeList.hiddenyishengyuyueCountType ? 'showIcons1' : ''
                "
              >
                <ArrowUpBold />
              </el-icon>
              <el-icon
                @click="countTypeClick('closeyishengyuyueCountType')"
                class="closeIcons"
              >
                <CloseBold />
              </el-icon>
            </div>
          </template>
          <el-collapse-transition>
            <div
              class="count_item"
              v-show="countTypeList.hiddenyishengyuyueCountType"
            >
              <div class="count_title"><span>医生预约总数</span></div>
              <div class="count_num">
                <countTo
                  :startVal="0"
                  :endVal="yishengyuyueCount"
                  :duration="1000"
                ></countTo>
              </div>
            </div>
          </el-collapse-transition>
        </el-card>
      </el-collapse-transition>
      <el-collapse-transition v-if="btnAuth('chufangxinxi', '首页总数')">
        <el-card
          v-show="countTypeList.closechufangxinxiCountType"
          class="count-item"
        >
          <template #header>
            <div class="card_head_title">处方信息</div>
            <div class="card_head_right">
              <el-icon
                @click="countTypeClick('hiddenchufangxinxiCountType')"
                class="showIcons"
                :class="
                  countTypeList.hiddenchufangxinxiCountType ? 'showIcons1' : ''
                "
              >
                <ArrowUpBold />
              </el-icon>
              <el-icon
                @click="countTypeClick('closechufangxinxiCountType')"
                class="closeIcons"
              >
                <CloseBold />
              </el-icon>
            </div>
          </template>
          <el-collapse-transition>
            <div
              class="count_item"
              v-show="countTypeList.hiddenchufangxinxiCountType"
            >
              <div class="count_title"><span>处方信息总数</span></div>
              <div class="count_num">
                <countTo
                  :startVal="0"
                  :endVal="chufangxinxiCount"
                  :duration="1000"
                ></countTo>
              </div>
            </div>
          </el-collapse-transition>
        </el-card>
      </el-collapse-transition>
      <el-collapse-transition v-if="btnAuth('chuyuanjiesuan', '首页总数')">
        <el-card
          v-show="countTypeList.closechuyuanjiesuanCountType"
          class="count-item"
        >
          <template #header>
            <div class="card_head_title">出院结算</div>
            <div class="card_head_right">
              <el-icon
                @click="countTypeClick('hiddenchuyuanjiesuanCountType')"
                class="showIcons"
                :class="
                  countTypeList.hiddenchuyuanjiesuanCountType
                    ? 'showIcons1'
                    : ''
                "
              >
                <ArrowUpBold />
              </el-icon>
              <el-icon
                @click="countTypeClick('closechuyuanjiesuanCountType')"
                class="closeIcons"
              >
                <CloseBold />
              </el-icon>
            </div>
          </template>
          <el-collapse-transition>
            <div
              class="count_item"
              v-show="countTypeList.hiddenchuyuanjiesuanCountType"
            >
              <div class="count_title"><span>出院结算总数</span></div>
              <div class="count_num">
                <countTo
                  :startVal="0"
                  :endVal="chuyuanjiesuanCount"
                  :duration="1000"
                ></countTo>
              </div>
            </div>
          </el-collapse-transition>
        </el-card>
      </el-collapse-transition>
    </div>

    <div class="chartList">
      <el-collapse-transition v-if="btnAuth('yaopinxinxi', '首页统计')">
        <el-card
          v-show="cardTypeList.closeyaopinxinxiChartType1"
          class="chart-item"
        >
          <template #header>
            <div class="card_head_title">药品信息</div>
            <div class="card_head_right">
              <el-icon
                @click="cardTypeClick('hiddenyaopinxinxiChartType1')"
                class="showIcons"
                :class="
                  cardTypeList.hiddenyaopinxinxiChartType1 ? 'showIcons1' : ''
                "
              >
                <ArrowUpBold />
              </el-icon>
              <el-icon
                @click="cardTypeClick('closeyaopinxinxiChartType1')"
                class="closeIcons"
              >
                <CloseBold />
              </el-icon>
            </div>
          </template>
          <el-collapse-transition>
            <div
              class="card_item"
              v-show="cardTypeList.hiddenyaopinxinxiChartType1"
            >
              <div class="chart-title"><span>药品库存统计</span></div>
              <div
                id="yaopinxinxikucunEchart1"
                class="Echart"
                style="width: 100%; height: 400px"
              ></div>
            </div>
          </el-collapse-transition>
        </el-card>
      </el-collapse-transition>
      <el-collapse-transition v-if="btnAuth('yishengyuyue', '首页统计')">
        <el-card
          v-show="cardTypeList.closeyishengyuyueChartType1"
          class="chart-item"
        >
          <template #header>
            <div class="card_head_title">医生预约</div>
            <div class="card_head_right">
              <el-icon
                @click="cardTypeClick('hiddenyishengyuyueChartType1')"
                class="showIcons"
                :class="
                  cardTypeList.hiddenyishengyuyueChartType1 ? 'showIcons1' : ''
                "
              >
                <ArrowUpBold />
              </el-icon>
              <el-icon
                @click="cardTypeClick('closeyishengyuyueChartType1')"
                class="closeIcons"
              >
                <CloseBold />
              </el-icon>
            </div>
          </template>
          <el-collapse-transition>
            <div
              class="card_item"
              v-show="cardTypeList.hiddenyishengyuyueChartType1"
            >
              <div class="chart-title"><span>医生预约统计</span></div>
              <div
                id="yishengyuyueyishengzhanghaoEchart1"
                class="Echart"
                style="width: 100%; height: 400px"
              ></div>
            </div>
          </el-collapse-transition>
        </el-card>
      </el-collapse-transition>
      <el-collapse-transition v-if="btnAuth('chufangxinxi', '首页统计')">
        <el-card
          v-show="cardTypeList.closechufangxinxiChartType1"
          class="chart-item"
        >
          <template #header>
            <div class="card_head_title">处方信息</div>
            <div class="card_head_right">
              <el-icon
                @click="cardTypeClick('hiddenchufangxinxiChartType1')"
                class="showIcons"
                :class="
                  cardTypeList.hiddenchufangxinxiChartType1 ? 'showIcons1' : ''
                "
              >
                <ArrowUpBold />
              </el-icon>
              <el-icon
                @click="cardTypeClick('closechufangxinxiChartType1')"
                class="closeIcons"
              >
                <CloseBold />
              </el-icon>
            </div>
          </template>
          <el-collapse-transition>
            <div
              class="card_item"
              v-show="cardTypeList.hiddenchufangxinxiChartType1"
            >
              <div class="chart-title"><span>处方金额统计</span></div>
              <div
                id="chufangxinxixujiaojineEchart1"
                class="Echart"
                style="width: 100%; height: 400px"
              ></div>
            </div>
          </el-collapse-transition>
        </el-card>
      </el-collapse-transition>
      <el-collapse-transition v-if="btnAuth('chuyuanjiesuan', '首页统计')">
        <el-card
          v-show="cardTypeList.closechuyuanjiesuanChartType1"
          class="chart-item"
        >
          <template #header>
            <div class="card_head_title">出院结算</div>
            <div class="card_head_right">
              <el-icon
                @click="cardTypeClick('hiddenchuyuanjiesuanChartType1')"
                class="showIcons"
                :class="
                  cardTypeList.hiddenchuyuanjiesuanChartType1
                    ? 'showIcons1'
                    : ''
                "
              >
                <ArrowUpBold />
              </el-icon>
              <el-icon
                @click="cardTypeClick('closechuyuanjiesuanChartType1')"
                class="closeIcons"
              >
                <CloseBold />
              </el-icon>
            </div>
          </template>
          <el-collapse-transition>
            <div
              class="card_item"
              v-show="cardTypeList.hiddenchuyuanjiesuanChartType1"
            >
              <div class="chart-title"><span>住院缴费统计</span></div>
              <div
                id="chuyuanjiesuanxufujineEchart1"
                class="Echart"
                style="width: 100%; height: 400px"
              ></div>
            </div>
          </el-collapse-transition>
        </el-card>
      </el-collapse-transition>
    </div>

    <div class="row3">
      <div class="home_news">
        <div class="title">公告资讯</div>
        <div class="list">
          <div
            class="item"
            v-for="(item, index) in newsList"
            :key="index"
            @click="newsDetailClick(item)"
          >
            <div class="row1">
              <div class="t1">{{ item.title }}</div>
              <div class="time">
                {{ moment(item.addtime).format('YYYY-MM-DD') }}
              </div>
            </div>
            <div class="row2">
              <div>{{ item.introduction }}</div>
            </div>
          </div>
        </div>
      </div>
      <el-dialog
        v-model="newsDialog.visible"
        title="公告资讯"
        :append-to-body="true"
        width="60%"
        class="home_newsDialog"
      >
        <div
          class="newsTitle"
          style="
            text-align: center;
            font-size: 20px;
            padding: 0 0 20px;
            color: #000;
            font-weight: bold;
          "
        >
          {{ newsDialog.detail.title }}
        </div>
        <div class="newImg" v-if="newsDialog.detail.picture">
          <img
            :src="newsDialog.detail.imgUrl"
            style="
              width: 100%;
              height: 100%;
              object-fit: cover;
              max-height: 200px;
            "
          />
        </div>
        <div class="newContent">
          <span v-html="newsDialog.detail.content"></span>
        </div>
      </el-dialog>
    </div>

    <el-dialog v-model="scheduleDialogVisible" title="日程详情" width="600px">
      <div v-if="selectedDateSchedules.length === 0" class="no-schedule">
        该日期暂无日程安排
      </div>
      <div v-else>
        <div
          v-for="schedule in selectedDateSchedules"
          :key="schedule.id"
          class="schedule-item"
        >
          <div
            class="schedule-delete"
            v-if="btnAuth('calendar_schedule', '删除')"
            @click.stop="handleDeleteSchedule(schedule)"
          >
            ×
          </div>
          <div class="schedule-title">{{ schedule.title }}</div>
          <div class="schedule-content">{{ schedule.content }}</div>
          <div class="schedule-meta">
            <span :class="['type-tag']">{{ schedule.type }}</span>
            <span class="schedule-date">{{ schedule.date }}</span>
          </div>
        </div>
      </div>
    </el-dialog>
  </div>
</template>

<script setup>
import {
  inject,
  nextTick,
  ref,
  getCurrentInstance,
  computed,
  onMounted,
} from 'vue'
import { useStore } from 'vuex'
const moment = window.moment
const store = useStore()
const context = getCurrentInstance()?.appContext.config.globalProperties
const projectName = context.$project.projectName
const user = computed(() => store.getters['user/session'])
//权限验证
const btnAuth = (e, a) => {
  return context?.$toolUtil.isAuth(e, a)
}
const newsList = ref([])
const newsDialog = ref({
  visible: false,
  detail: {},
})
const getNewsList = () => {
  context
    .$http({
      url: 'news/list',
      method: 'get',
      params: {
        page: 1,
        limit: 4,
        sort: 'id',
        order: 'desc',
      },
    })
    .then((res) => {
      newsList.value = res.data.data.list
      newsList.value.forEach((item) => {
        item.imgUrl = context.$config.url + item.picture.split(',')[0]
      })
    })
}
const newsDetailClick = (item) => {
  newsDialog.value.detail = item
  newsDialog.value.visible = true
}
//获取列表数据
getNewsList()
import countTo from '@/components/count-to/vue-countTo.vue'
const countTypeList = ref({})
const getCountList = () => {
  countTypeList.value.closeyaopinxinxiCountType = true
  countTypeList.value.hiddenyaopinxinxiCountType = true
  if (btnAuth('yaopinxinxi', '首页总数')) {
    getyaopinxinxiCount()
  }
  countTypeList.value.closeyishengyuyueCountType = true
  countTypeList.value.hiddenyishengyuyueCountType = true
  if (btnAuth('yishengyuyue', '首页总数')) {
    getyishengyuyueCount()
  }
  countTypeList.value.closechufangxinxiCountType = true
  countTypeList.value.hiddenchufangxinxiCountType = true
  if (btnAuth('chufangxinxi', '首页总数')) {
    getchufangxinxiCount()
  }
  countTypeList.value.closechuyuanjiesuanCountType = true
  countTypeList.value.hiddenchuyuanjiesuanCountType = true
  if (btnAuth('chuyuanjiesuan', '首页总数')) {
    getchuyuanjiesuanCount()
  }
}
const yaopinxinxiCount = ref(0)
const getyaopinxinxiCount = () => {
  context
    ?.$http({
      url: 'yaopinxinxi/count',
      method: 'get',
    })
    .then((res) => {
      yaopinxinxiCount.value = res.data.data
    })
}
const yishengyuyueCount = ref(0)
const getyishengyuyueCount = () => {
  context
    ?.$http({
      url: 'yishengyuyue/count',
      method: 'get',
    })
    .then((res) => {
      yishengyuyueCount.value = res.data.data
    })
}
const chufangxinxiCount = ref(0)
const getchufangxinxiCount = () => {
  context
    ?.$http({
      url: 'chufangxinxi/count',
      method: 'get',
    })
    .then((res) => {
      chufangxinxiCount.value = res.data.data
    })
}
const chuyuanjiesuanCount = ref(0)
const getchuyuanjiesuanCount = () => {
  context
    ?.$http({
      url: 'chuyuanjiesuan/count',
      method: 'get',
    })
    .then((res) => {
      chuyuanjiesuanCount.value = res.data.data
    })
}
const countTypeClick = (e) => {
  countTypeList.value[e] = !countTypeList.value[e]
}
//获取总数
getCountList()
const cardTypeClick = (e) => {
  cardTypeList.value[e] = !cardTypeList.value[e]
  setTimeout(() => {
    getChartList()
  }, 1000)
}
const cardTypeList = ref({
  closeyaopinxinxiChartType1: true,
  hiddenyaopinxinxiChartType1: true,
  closeyishengyuyueChartType1: true,
  hiddenyishengyuyueChartType1: true,
  closechufangxinxiChartType1: true,
  hiddenchufangxinxiChartType1: true,
  closechuyuanjiesuanChartType1: true,
  hiddenchuyuanjiesuanChartType1: true,
})
//判断是否有统计图筛选权限
const changeStatQuery = (arr) => {
  if (!arr) {
    //不传限制条件，默认都可见
    return true
  }
  let role = localStorage.getItem('role')
  for (let x in arr) {
    if (arr[x] == role) {
      return true
    }
  }
  return false
}
import '@/assets/js/echarts-theme'
const getyaopinxinxiChart1 = () => {
  nextTick(async () => {
    var kucunEchart1 = echarts.init(
      document.getElementById('yaopinxinxikucunEchart1'),
      'theme',
    )
    let params = {}
    context
      ?.$http({
        url: `yaopinxinxi/value/yaopinmingcheng/kucun?order=desc`,
        method: 'get',
        params,
      })
      .then((obj) => {
        let res = obj.data.data
        let xAxis = []
        let yAxis = []
        let dataList = []
        for (let i = 0; i < res.length; i++) {
          xAxis.push(res[i].yaopinmingcheng)
          yAxis.push(parseFloat(res[i].total))
          dataList.push({
            value: parseFloat(res[i].total),
            name: res[i].yaopinmingcheng,
          })
        }
        var option = {}
        option = {
          title: {
            show: false,
            text: '药品库存统计',
            left: 'center',
          },
          grid: {
            containLabel: true,
          },
          tooltip: {
            trigger: 'item',
            formatter: '{b} : {c}',
          },
          xAxis: {
            data: xAxis.slice(0, 12),
            type: 'category',
            axisLabel: {
              interval: 0,
              rotate: 30,
            },
          },
          yAxis: {
            type: 'value',
            minInterval: 1,
          },
          series: {
            data: yAxis,
            type: 'bar',
            colorBy: 'data',
            barWidth: 40,
          },
        }
        kucunEchart1.clear()
        // 使用刚指定的配置项和数据显示图表。
        kucunEchart1.setOption(option)
        //根据窗口的大小变动图表
        kucunEchart1.resize()
      })
  })
}
const getyishengyuyueChart1 = () => {
  nextTick(async () => {
    var yishengzhanghaoEchart1 = echarts.init(
      document.getElementById('yishengyuyueyishengzhanghaoEchart1'),
      'theme',
    )
    let params = {}
    if (params.conditionColumn) {
      params.conditionColumn += ';' + 'sfsh'
      params.conditionValue += ';' + '是'
    } else {
      params.conditionColumn = 'sfsh'
      params.conditionValue = '是'
    }
    context
      ?.$http({
        url: 'yishengyuyue/group/yishengzhanghao?order=desc',
        method: 'get',
        params,
      })
      .then((obj) => {
        let res = obj.data.data
        let xAxis = []
        let yAxis = []
        let dataList = []
        for (let i = 0; i < res.length; i++) {
          xAxis.push(res[i].yishengzhanghao)
          yAxis.push(parseFloat(res[i].total))
          dataList.push({
            value: parseFloat(res[i].total),
            name: res[i].yishengzhanghao,
          })
        }
        var option = {}
        option = {
          title: {
            show: false,
            text: '医生预约统计',
            left: 'center',
          },
          grid: {
            containLabel: true,
          },
          tooltip: {
            trigger: 'item',
            formatter: '{b} : {c}',
          },
          xAxis: {
            data: xAxis.slice(0, 12),
            type: 'category',
            axisLabel: {
              interval: 0,
              rotate: 30,
            },
          },
          yAxis: {
            type: 'value',
            minInterval: 1,
          },
          series: {
            data: yAxis,
            type: 'bar',
            colorBy: 'data',
            barWidth: 40,
          },
        }
        let middle = option.xAxis
        option.xAxis = option.yAxis
        option.yAxis = middle
        yishengzhanghaoEchart1.clear()
        // 使用刚指定的配置项和数据显示图表。
        yishengzhanghaoEchart1.setOption(option)
        //根据窗口的大小变动图表
        yishengzhanghaoEchart1.resize()
      })
  })
}
const getchufangxinxiChart1 = () => {
  nextTick(async () => {
    var xujiaojineEchart1 = echarts.init(
      document.getElementById('chufangxinxixujiaojineEchart1'),
      'theme',
    )
    let params = {}
    context
      ?.$http({
        url: `chufangxinxi/value/yaopinmingcheng/xujiaojine?order=desc`,
        method: 'get',
        params,
      })
      .then((obj) => {
        let res = obj.data.data
        let xAxis = []
        let yAxis = []
        let dataList = []
        for (let i = 0; i < res.length; i++) {
          xAxis.push(res[i].yaopinmingcheng)
          yAxis.push(parseFloat(res[i].total))
          dataList.push({
            value: parseFloat(res[i].total),
            name: res[i].yaopinmingcheng,
          })
        }
        var option = {}
        option = {
          title: {
            show: false,
            text: '处方金额统计',
            left: 'center',
          },
          grid: {
            containLabel: true,
          },
          tooltip: {
            trigger: 'item',
            formatter: '{b} : {c}',
          },
          xAxis: {
            data: xAxis.slice(0, 12),
            type: 'category',
            axisLabel: {
              interval: 0,
              rotate: 30,
            },
          },
          yAxis: {
            type: 'value',
            minInterval: 1,
          },
          series: {
            data: yAxis,
            type: 'line',
          },
        }
        xujiaojineEchart1.clear()
        // 使用刚指定的配置项和数据显示图表。
        xujiaojineEchart1.setOption(option)
        //根据窗口的大小变动图表
        xujiaojineEchart1.resize()
      })
  })
}
const getchuyuanjiesuanChart1 = () => {
  nextTick(async () => {
    var xufujineEchart1 = echarts.init(
      document.getElementById('chuyuanjiesuanxufujineEchart1'),
      'theme',
    )
    let params = {}
    context
      ?.$http({
        url: `chuyuanjiesuan/value/zhanghao/xufujine?order=desc`,
        method: 'get',
        params,
      })
      .then((obj) => {
        let res = obj.data.data
        let xAxis = []
        let yAxis = []
        let dataList = []
        for (let i = 0; i < res.length; i++) {
          xAxis.push(res[i].zhanghao)
          yAxis.push(parseFloat(res[i].total))
          dataList.push({
            value: parseFloat(res[i].total),
            name: res[i].zhanghao,
          })
        }
        var option = {}
        option = {
          title: {
            show: false,
            text: '住院缴费统计',
            left: 'center',
          },
          grid: {
            containLabel: true,
          },
          tooltip: {
            trigger: 'item',
            formatter: '{b} : {c}',
          },
          xAxis: {
            data: xAxis.slice(0, 12),
            type: 'category',
            axisLabel: {
              interval: 0,
              rotate: 30,
            },
          },
          yAxis: {
            type: 'value',
            minInterval: 1,
          },
          series: {
            data: yAxis,
            type: 'line',
          },
        }
        Object.assign(option.series, { smooth: true })
        xufujineEchart1.clear()
        // 使用刚指定的配置项和数据显示图表。
        xufujineEchart1.setOption(option)
        //根据窗口的大小变动图表
        xufujineEchart1.resize()
      })
  })
}
const getChartList = () => {
  if (btnAuth('yaopinxinxi', '首页统计')) {
    getyaopinxinxiChart1()
  }
  if (btnAuth('yishengyuyue', '首页统计')) {
    getyishengyuyueChart1()
  }
  if (btnAuth('chufangxinxi', '首页统计')) {
    getchufangxinxiChart1()
  }
  if (btnAuth('chuyuanjiesuan', '首页统计')) {
    getchuyuanjiesuanChart1()
  }
}
//获取统计图数据
getChartList()
</script>
<style lang="scss" scoped>
// 首页盒子
.home_view {
  background-image: url('http://localhost:9080/hospitalRegistration/file/efa8c4527e0d4b5fa31b9fa123463b16.webp') !important;
}

.showIcons {
  transition: transform 0.3s;
  margin-right: 10px;
}

.showIcons1 {
  transform: rotate(-180deg);
}
.home-calendar td {
  position: relative;
}

.schedule-dot {
  position: absolute;
  top: 6px;
  right: 6px;
  width: 8px;
  height: 8px;
  border-radius: 50%;
  z-index: 1;
  background-color: var(--el-color-primary);
}
.hasSchedule:hover {
  background-color: rgba(var(--el-color-primary-rgb), 0.1);
}
.schedule-type0:hover {
  background-color: #e6f7ff;
}
.schedule-type1:hover {
  background-color: #fef0f0;
}
.schedule-type2:hover {
  background-color: #f0f9ec;
}
.schedule-type3:hover {
  background-color: #fdf6ec;
}
.schedule-type4:hover {
  background-color: #f4f4f5;
}
.schedule-type0 .schedule-dot {
  background-color: #409eff;
}
.schedule-type1 .schedule-dot {
  background-color: #f56c6c;
}
.schedule-type2 .schedule-dot {
  background-color: #67c23a;
}
.schedule-type3 .schedule-dot {
  background-color: #e6a23c;
}
.schedule-type4 .schedule-dot {
  background-color: #909399;
}

.schedule-item {
  position: relative;
  padding: 15px;
  margin-bottom: 15px;
  border: 1px solid #e4e7ed;
  border-radius: 8px;
  background-color: #f9fafc;
}
.schedule-item:last-child {
  margin-bottom: 0;
}
.schedule-delete {
  position: absolute;
  top: 10px;
  right: 10px;
  width: 24px;
  height: 24px;
  line-height: 24px;
  text-align: center;
  font-size: 20px;
  color: #909399;
  cursor: pointer;
  border-radius: 50%;
  transition: all 0.3s;
}
.schedule-delete:hover {
  background-color: #f56c6c;
  color: #fff;
}
.schedule-title {
  font-size: 16px;
  font-weight: 600;
  color: #303133;
  margin-bottom: 8px;
}
.schedule-content {
  font-size: 14px;
  color: #606266;
  margin-bottom: 10px;
  line-height: 1.6;
}
.schedule-user {
  text-align: right;
  margin: 10px 0;
}
.schedule-meta {
  display: flex;
  justify-content: space-between;
  align-items: center;
  font-size: 12px;
  color: #909399;
}
.type-tag {
  padding: 2px 8px;
  color: #fff;
  border-radius: 4px;
  background-color: var(--el-color-primary);
}
.type-tag.type0 {
  background-color: #409eff;
}
.type-tag.type1 {
  background-color: #f56c6c;
}
.type-tag.type2 {
  background-color: #67c23a;
}
.type-tag.type3 {
  background-color: #e6a23c;
}
.type-tag.type4 {
  background-color: #909399;
}

.no-schedule {
  text-align: center;
  padding: 40px;
  color: #909399;
  font-size: 14px;
}
</style>
<style>
.condition-box {
  display: flex;
  gap: 10px;
  justify-content: center;
}

.condition-box > * {
  max-width: 300px;
}
.home_view {
  padding: 30px;
  background: #fff !important;
}
/* 轮播图 */
.home_view .el-carousel {
  width: 100%;
  display: block;
  margin: 0 0 30px !important;
}
.home_view .el-carousel .el-carousel__container {
  height: 360px !important;
}
.home_view .el-carousel .el-carousel__container .el-carousel__item img {
  border-radius: 10px;
}

.home_view .projectTitle {
  font-size: 24px;
  color: #333;
  margin-bottom: 30px;
  text-align: center;
}

.home_view .countList {
  display: flex;
  flex-wrap: wrap;
  gap: 30px;
}
.home_view .count-item {
  flex: 1;
  min-width: 20%;
  position: relative;
  border-radius: 14px;
  border: none;
  box-shadow: none;
  box-shadow: 0 4px 6px -1px rgba(0, 0, 0, 0.1),
    0 2px 4px -1px rgba(0, 0, 0, 0.06);
  transition: transform 0.3s ease, box-shadow 0.3s ease;
  border-width: 0 0 0 4px;
  border-style: solid;
  border-color: #c12a31;
}
.home_view .count-item:nth-child(2) {
  border-color: #f46036;
}
.home_view .count-item:nth-child(3) {
  border-color: #2b2d42;
}

.home_view .el-card__header {
  display: none;
}

.home_view .count_title {
  color: #999;
}

.home_view .count_num {
  font-size: 26px;
  font-weight: 700;
  line-height: 60px;
}

.home_view .count-item:before {
  content: '';
  width: 48px;
  height: 48px;
  background-size: 100% 100%;
  position: absolute;
  top: 30px;
  right: 20px;
  background-image: url(http://localhost:9080/hospitalRegistration/file/004520e80a4f4929a6c96655c4668077.png);
}
.home_view .count-item:nth-child(4n + 2):before {
  background-image: url(http://localhost:9080/hospitalRegistration/file/d59df5ccff18404ea1b63c57c844fa44.png);
}
.home_view .count-item:nth-child(4n + 3):before {
  background-image: url(http://localhost:9080/hospitalRegistration/file/66466d80f3d04a09a2cc7283d09a186d.png);
}
.home_view .count-item:nth-child(4n + 4):before {
  background-image: url(http://localhost:9080/hospitalRegistration/file/279a7dbbf7264690883c9a2cc39a6461.png);
}

.home_view {
  padding: 30px;
  background: #fef7db;
}

.home_view .chartList {
  display: flex;
  flex-wrap: wrap;
  gap: 30px;
  margin-top: 30px;
}

.home_view .chartList .chart-item {
  flex: 1;
  min-width: 40%;
  background: #fff;
  border-radius: 16px;
  border: none !important;
  border: 2px solid var(--theme30) !important;
  box-shadow: 0 4px 6px -1px rgba(0, 0, 0, 0.1),
    0 2px 4px -1px rgba(0, 0, 0, 0.06) !important;
}
.home_view .chartList .chart-item .chart-title {
  font-size: 18px;
  color: #333;
  font-weight: 600;
  margin-bottom: 10px;
}

.home_view .row3 {
  display: flex;
  margin-top: 30px;
  gap: 30px;
}
.home_view .el-carousel img {
  object-fit: cover;
}

.home_view .el-carousel {
  margin-bottom: 20px;
}

.home_newsDialog .newImg {
  text-align: center;
}
.home_newsDialog .newImg img {
  width: auto;
  height: auto;
  max-width: 100%;
  max-height: auto;
}

.home-calendar {
  border: 0px solid #ddd;
  margin: 0px auto 30px;
  width: 30%;
  min-width: 480px;
  height: auto;
  background: #fff;
  border-radius: 16px;
  padding: 20px;
  border: 2px solid var(--theme30) !important;
  box-shadow: 0 4px 6px -1px rgba(0, 0, 0, 0.1),
    0 2px 4px -1px rgba(0, 0, 0, 0.06);
}
.home-calendar .header {
  width: 100%;
  height: auto;
  background: #e6e2d9;
  padding: 10px 20px;
  display: flex;
  flex-wrap: wrap;
  justify-content: space-between;
  border-radius: 6px;
  border-width: 0px 0px 0px;
  border-style: solid;
  border-color: rgba(126, 96, 16, 0.1);
}
.home-calendar .header .btn {
  cursor: pointer;
  border: 0px solid rgb(153, 153, 153);
  padding: 0px 0px 0px 12px;
  align-items: center;
  color: rgb(102, 102, 102);
  border-radius: 4px;
  display: flex;
  width: auto;
  font-size: inherit;
  justify-content: center;
  order: 2;
}
.home-calendar .header .title {
  padding: 0px 10px;
  font-size: 24px;
  align-items: center;
  justify-content: center;
  display: flex;
  color: rgb(51, 51, 51);
}
.home-calendar table {
  width: 100%;
  padding: 0px 0px 0px;
  height: auto;
  background: #fff;
}
.home-calendar tbody,
.home-calendar thead {
  width: 100%;
}
.home-calendar tr {
  width: 100%;
  align-items: center;
  justify-content: center;
  display: flex;
}
.home-calendar th {
  align-items: center;
  flex: 1;
  display: flex;
  line-height: 50px;
  justify-content: center;
}
.home-calendar td {
  cursor: pointer;
  padding: 12px 12px 12px;
  flex: 1;
  display: flex;
  justify-content: center;
  text-align: center;
}

.home-calendar .header .btn.lastYear,
.home-calendar .header .btn.nextYear {
  display: none;
}

.home-calendar .btn.lastMonth {
  margin-left: auto;
}

.home-calendar:before {
  content: '系统日历';
  font-size: 20px;
  color: #333;
  line-height: 60px;
}

.home-calendar .header .btn .text {
  display: none;
}

.home-calendar .lastMonth .iconfont {
  transform: rotate(180deg);
}

.home-calendar .iconfont {
  font-size: 16px;
  background: none;
  border-radius: 50%;
}
.home-calendar table .today {
  background: #c12a31;
  color: #fff;
  border-radius: 6px;
}

.home_news {
  padding: 0 30px 10px;
  background: #fff;
  border-radius: 16px;
  height: auto;
}

.home_news .title {
  font-size: 22px;
  line-height: 60px;
}

.home_news .list {
  width: 100%;
  margin: 10px 0 0;
}

.home_news .item {
  background: #e6e2d9;
  margin-bottom: 20px;
  padding: 20px;
  border-radius: 10px;
}
.home_news .item:hover {
  background: #f9e9ea;
  cursor: pointer;
}

.home_news .row1 {
  display: flex;
  justify-content: space-between;
}

.home_news .t1 {
  font-size: 16px;
}

.home_news .time {
  font-size: 14px;
  color: #999;
}

.home_news .row2 {
  color: #666;
  margin-top: 10px;
}
</style>
