import { createRouter, createWebHashHistory } from 'vue-router'
import index from '../views'
import home from '../views/pages/home.vue'

const routes = [{
		path: '/',
		redirect: '/index/home'
	},
	{
		path: '/index',
		component: index,
		children: [{
			path: 'home',
			component: home
		}
		, {
			path: 'newsList',
			component: ()=>import('@/views/pages/news/list')
		}
		, {
			path: 'syslogList',
			component: ()=>import('@/views/pages/syslog/list')
		}, {
			path: 'syslogDetail',
			component: ()=>import('@/views/pages/syslog/formModel')
		}, {
			path: 'syslogAdd',
			component: ()=>import('@/views/pages/syslog/formAdd')
		}
		, {
			path: 'yonghuList',
			component: ()=>import('@/views/pages/yonghu/list')
		}, {
			path: 'yonghuDetail',
			component: ()=>import('@/views/pages/yonghu/formModel')
		}, {
			path: 'yonghuAdd',
			component: ()=>import('@/views/pages/yonghu/formAdd')
		}
		, {
			path: 'yonghuCenter',
			component: ()=>import('@/views/pages/yonghu/center')
		}
		, {
			path: 'yishengList',
			component: ()=>import('@/views/pages/yisheng/list')
		}, {
			path: 'yishengDetail',
			component: ()=>import('@/views/pages/yisheng/formModel')
		}, {
			path: 'yishengAdd',
			component: ()=>import('@/views/pages/yisheng/formAdd')
		}
		, {
			path: 'yaopinxinxiList',
			component: ()=>import('@/views/pages/yaopinxinxi/list')
		}, {
			path: 'yaopinxinxiDetail',
			component: ()=>import('@/views/pages/yaopinxinxi/formModel')
		}, {
			path: 'yaopinxinxiAdd',
			component: ()=>import('@/views/pages/yaopinxinxi/formAdd')
		}
		, {
			path: 'rukujiluList',
			component: ()=>import('@/views/pages/rukujilu/list')
		}, {
			path: 'rukujiluDetail',
			component: ()=>import('@/views/pages/rukujilu/formModel')
		}, {
			path: 'rukujiluAdd',
			component: ()=>import('@/views/pages/rukujilu/formAdd')
		}
		, {
			path: 'yishengyuyueList',
			component: ()=>import('@/views/pages/yishengyuyue/list')
		}, {
			path: 'yishengyuyueDetail',
			component: ()=>import('@/views/pages/yishengyuyue/formModel')
		}, {
			path: 'yishengyuyueAdd',
			component: ()=>import('@/views/pages/yishengyuyue/formAdd')
		}
		, {
			path: 'jiuzhenqiandaoList',
			component: ()=>import('@/views/pages/jiuzhenqiandao/list')
		}, {
			path: 'jiuzhenqiandaoDetail',
			component: ()=>import('@/views/pages/jiuzhenqiandao/formModel')
		}, {
			path: 'jiuzhenqiandaoAdd',
			component: ()=>import('@/views/pages/jiuzhenqiandao/formAdd')
		}
		, {
			path: 'zhenduanbingliList',
			component: ()=>import('@/views/pages/zhenduanbingli/list')
		}, {
			path: 'zhenduanbingliDetail',
			component: ()=>import('@/views/pages/zhenduanbingli/formModel')
		}, {
			path: 'zhenduanbingliAdd',
			component: ()=>import('@/views/pages/zhenduanbingli/formAdd')
		}
		, {
			path: 'chufangxinxiList',
			component: ()=>import('@/views/pages/chufangxinxi/list')
		}, {
			path: 'chufangxinxiDetail',
			component: ()=>import('@/views/pages/chufangxinxi/formModel')
		}, {
			path: 'chufangxinxiAdd',
			component: ()=>import('@/views/pages/chufangxinxi/formAdd')
		}
		, {
			path: 'chukujiluList',
			component: ()=>import('@/views/pages/chukujilu/list')
		}, {
			path: 'chukujiluDetail',
			component: ()=>import('@/views/pages/chukujilu/formModel')
		}, {
			path: 'chukujiluAdd',
			component: ()=>import('@/views/pages/chukujilu/formAdd')
		}
		, {
			path: 'paibanxinxiList',
			component: ()=>import('@/views/pages/paibanxinxi/list')
		}, {
			path: 'paibanxinxiDetail',
			component: ()=>import('@/views/pages/paibanxinxi/formModel')
		}, {
			path: 'paibanxinxiAdd',
			component: ()=>import('@/views/pages/paibanxinxi/formAdd')
		}
		, {
			path: 'chatMessageList',
			component: ()=>import('@/views/pages/chatMessage/list')
		}, {
			path: 'chatMessageDetail',
			component: ()=>import('@/views/pages/chatMessage/formModel')
		}, {
			path: 'chatMessageAdd',
			component: ()=>import('@/views/pages/chatMessage/formAdd')
		}
		, {
			path: 'chatFriendList',
			component: ()=>import('@/views/pages/chatFriend/list')
		}, {
			path: 'chatFriendDetail',
			component: ()=>import('@/views/pages/chatFriend/formModel')
		}, {
			path: 'chatFriendAdd',
			component: ()=>import('@/views/pages/chatFriend/formAdd')
		}
		, {
			path: 'messagesList',
			component: ()=>import('@/views/pages/messages/list')
		}
		, {
			path: 'popupRemindList',
			component: ()=>import('@/views/pages/popupRemind/list')
		}, {
			path: 'popupRemindDetail',
			component: ()=>import('@/views/pages/popupRemind/formModel')
		}, {
			path: 'popupRemindAdd',
			component: ()=>import('@/views/pages/popupRemind/formAdd')
		}
        , {
            path: 'storeupList',
            component: ()=>import('@/views/pages/storeup/list')
        }
		, {
			path: 'sensitiveWordList',
			component: ()=>import('@/views/pages/sensitiveWord/list')
		}, {
			path: 'sensitiveWordDetail',
			component: ()=>import('@/views/pages/sensitiveWord/formModel')
		}, {
			path: 'sensitiveWordAdd',
			component: ()=>import('@/views/pages/sensitiveWord/formAdd')
		}
		, {
			path: 'jianchaxiangmuList',
			component: ()=>import('@/views/pages/jianchaxiangmu/list')
		}, {
			path: 'jianchaxiangmuDetail',
			component: ()=>import('@/views/pages/jianchaxiangmu/formModel')
		}, {
			path: 'jianchaxiangmuAdd',
			component: ()=>import('@/views/pages/jianchaxiangmu/formAdd')
		}
		, {
			path: 'jianchaanpaiList',
			component: ()=>import('@/views/pages/jianchaanpai/list')
		}, {
			path: 'jianchaanpaiDetail',
			component: ()=>import('@/views/pages/jianchaanpai/formModel')
		}, {
			path: 'jianchaanpaiAdd',
			component: ()=>import('@/views/pages/jianchaanpai/formAdd')
		}
		, {
			path: 'ruyuandengjiList',
			component: ()=>import('@/views/pages/ruyuandengji/list')
		}, {
			path: 'ruyuandengjiDetail',
			component: ()=>import('@/views/pages/ruyuandengji/formModel')
		}, {
			path: 'ruyuandengjiAdd',
			component: ()=>import('@/views/pages/ruyuandengji/formAdd')
		}
		, {
			path: 'yongyaojiluList',
			component: ()=>import('@/views/pages/yongyaojilu/list')
		}, {
			path: 'yongyaojiluDetail',
			component: ()=>import('@/views/pages/yongyaojilu/formModel')
		}, {
			path: 'yongyaojiluAdd',
			component: ()=>import('@/views/pages/yongyaojilu/formAdd')
		}
		, {
			path: 'chuyuanjiesuanList',
			component: ()=>import('@/views/pages/chuyuanjiesuan/list')
		}, {
			path: 'chuyuanjiesuanDetail',
			component: ()=>import('@/views/pages/chuyuanjiesuan/formModel')
		}, {
			path: 'chuyuanjiesuanAdd',
			component: ()=>import('@/views/pages/chuyuanjiesuan/formAdd')
		}
		, {
			path: 'jianchajiluList',
			component: ()=>import('@/views/pages/jianchajilu/list')
		}, {
			path: 'jianchajiluDetail',
			component: ()=>import('@/views/pages/jianchajilu/formModel')
		}, {
			path: 'jianchajiluAdd',
			component: ()=>import('@/views/pages/jianchajilu/formAdd')
		}
		, {
			path: 'yaofangguanliyuanList',
			component: ()=>import('@/views/pages/yaofangguanliyuan/list')
		}, {
			path: 'yaofangguanliyuanDetail',
			component: ()=>import('@/views/pages/yaofangguanliyuan/formModel')
		}, {
			path: 'yaofangguanliyuanAdd',
			component: ()=>import('@/views/pages/yaofangguanliyuan/formAdd')
		}
		, {
			path: 'calendarScheduleList',
			component: ()=>import('@/views/pages/calendarSchedule/list')
		}, {
			path: 'calendarScheduleDetail',
			component: ()=>import('@/views/pages/calendarSchedule/formModel')
		}, {
			path: 'calendarScheduleAdd',
			component: ()=>import('@/views/pages/calendarSchedule/formAdd')
		}
		]
	},
	{
		path: '/login',
		component: ()=>import('../views/pages/login.vue')
	}
	,{
		path: '/yonghuRegister',
		component: ()=>import('@/views/pages/yonghu/register')
	}
]

const router = createRouter({
  history: createWebHashHistory(process.env.BASE_URL),
  routes
})
// 全局后置钩子，路由跳转后执行
router.afterEach(() => {
    // 滚动到顶部
    window.scrollTo(0, 0)
})

export default router
