import {
	createRouter,
	createWebHashHistory
} from 'vue-router'
import login from '@/views/login.vue'
import index from '@/views/index.vue'
import HomeView from '@/views/HomeView.vue'
export const routes = [{
		path: '/login',
		name: 'login',
        meta: { title: '登录' },
		component: login
	},{
		path: '/',
		name: '首页',
        meta: { title: '首页' },
		component: index,
		children: [{
			path: '/',
			name: 'home',
			component: HomeView,
			meta: {
				affix: true,
                title: '首页'
			}
		}, {
			path: '/updatepassword',
			name: 'updatepassword',
            meta: { title: '修改密码' },
			component: () => import('../views/updatepassword.vue')
		}

		,{
			path: '/usersCenter',
			name: 'usersCenter',
            meta: { title: '管理员个人中心' },
			component: ()=>import('@/views/users/center')
		}
		,{
			path: '/yishengCenter',
			name: 'yishengCenter',
            meta: { title: '医生个人中心' },
			component: ()=>import('@/views/yisheng/center')
		}
		,{
			path: '/yaofangguanliyuanCenter',
			name: 'yaofangguanliyuanCenter',
            meta: { title: '药房管理员个人中心' },
			component: ()=>import('@/views/yaofangguanliyuan/center')
		}
		,{
			path: '/ruyuandengji',
			name: 'ruyuandengji',
            meta: { title: '入院登记' },
			component: ()=>import('@/views/ruyuandengji/list')
		}
		,{
			path: '/chukujilu',
			name: 'chukujilu',
            meta: { title: '出库记录' },
			component: ()=>import('@/views/chukujilu/list')
		}
		,{
			path: '/yishengyuyue',
			name: 'yishengyuyue',
            meta: { title: '医生预约' },
			component: ()=>import('@/views/yishengyuyue/list')
		}
		,{
			path: '/yaopinxinxi',
			name: 'yaopinxinxi',
            meta: { title: '药品信息' },
			component: ()=>import('@/views/yaopinxinxi/list')
		}
		,{
			path: '/syslog',
			name: 'syslog',
            meta: { title: '操作日志' },
			component: ()=>import('@/views/syslog/list')
		}
		,{
			path: '/storeup',
			name: 'storeup',
            meta: { title: '我的关注' },
			component: ()=>import('@/views/storeup/list')
		}
		,{
			path: '/rukujilu',
			name: 'rukujilu',
            meta: { title: '入库记录' },
			component: ()=>import('@/views/rukujilu/list')
		}
		,{
			path: '/jiuzhenqiandao',
			name: 'jiuzhenqiandao',
            meta: { title: '就诊签到' },
			component: ()=>import('@/views/jiuzhenqiandao/list')
		}
		,{
			path: '/jianchaxiangmu',
			name: 'jianchaxiangmu',
            meta: { title: '检查项目' },
			component: ()=>import('@/views/jianchaxiangmu/list')
		}
		,{
			path: '/yaofangguanliyuan',
			name: 'yaofangguanliyuan',
            meta: { title: '药房管理员' },
			component: ()=>import('@/views/yaofangguanliyuan/list')
		}
		,{
			path: '/sensitiveWord',
			name: 'sensitiveWord',
            meta: { title: '敏感词' },
			component: ()=>import('@/views/sensitiveWord/list')
		}
		,{
			path: '/paibanxinxi',
			name: 'paibanxinxi',
            meta: { title: '排班信息' },
			component: ()=>import('@/views/paibanxinxi/list')
		}
		,{
			path: '/chufangxinxi',
			name: 'chufangxinxi',
            meta: { title: '处方信息' },
			component: ()=>import('@/views/chufangxinxi/list')
		}
		,{
			path: '/yonghu',
			name: 'yonghu',
            meta: { title: '用户' },
			component: ()=>import('@/views/yonghu/list')
		}
		,{
			path: '/yongyaojilu',
			name: 'yongyaojilu',
            meta: { title: '用药记录' },
			component: ()=>import('@/views/yongyaojilu/list')
		}
		,{
			path: '/yisheng',
			name: 'yisheng',
            meta: { title: '医生' },
			component: ()=>import('@/views/yisheng/list')
		}
		,{
			path: '/jianchaanpai',
			name: 'jianchaanpai',
            meta: { title: '检查安排' },
			component: ()=>import('@/views/jianchaanpai/list')
		}
		,{
			path: '/news',
			name: 'news',
            meta: { title: '公告资讯' },
			component: ()=>import('@/views/news/list')
		}
		,{
			path: '/zhenduanbingli',
			name: 'zhenduanbingli',
            meta: { title: '诊断病历' },
			component: ()=>import('@/views/zhenduanbingli/list')
		}
        ,{
            path: '/menu',
            name: 'menu',
            meta: { title: '菜单权限管理' },
            component: ()=>import('@/views/menu_manage/list')
        }
		,{
			path: '/users',
			name: 'users',
            meta: { title: '管理员' },
			component: ()=>import('@/views/users/list')
		}
		,{
			path: '/calendarSchedule',
			name: 'calendarSchedule',
            meta: { title: '日历日程' },
			component: ()=>import('@/views/calendarSchedule/list')
		}
		,{
			path: '/jianchajilu',
			name: 'jianchajilu',
            meta: { title: '检查记录' },
			component: ()=>import('@/views/jianchajilu/list')
		}
		,{
			path: '/chuyuanjiesuan',
			name: 'chuyuanjiesuan',
            meta: { title: '出院结算' },
			component: ()=>import('@/views/chuyuanjiesuan/list')
		}
		,{
			path: '/messages',
			name: 'messages',
            meta: { title: '反馈建议' },
			component: ()=>import('@/views/messages/list')
		}
		,{
			path: '/popupRemind',
			name: 'popupRemind',
            meta: { title: '弹窗提醒' },
			component: ()=>import('@/views/popupRemind/list')
		}
		,{
			path: '/config',
			name: 'config',
            meta: { title: '轮播图' },
			component: ()=>import('@/views/config/list')
		}
		]
	},
	{
		path: '/yishengRegister',
		name: 'yishengRegister',
        meta: { title: '医生注册' },
		component: ()=>import('@/views/yisheng/register')
	},
]

const router = createRouter({
	history: createWebHashHistory(process.env.BASE_URL),
	routes
})

export default router
