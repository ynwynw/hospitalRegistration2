<template>
    <div class="list-page">
        <div class="breadcrumb-wrapper" style="width: 100%;">
            <div class="back_view" v-if="centerType">
                <el-button class="back_btn" @click="backClick">返回</el-button>
            </div>
            <div class="bread_view">
                <el-breadcrumb separator="Ξ" class="breadcrumb">
                    <el-breadcrumb-item class="first_breadcrumb" :to="{ path: '/' }">首页</el-breadcrumb-item>
                    <el-breadcrumb-item class="second_breadcrumb" v-for="(item,index) in breadList" :key="index">{{item.name}}</el-breadcrumb-item>
                </el-breadcrumb>
            </div>
        </div>
		<div class="list_search">
			<div class="search_view">
				<div class="search_label">
					记录时间：
				</div>
				<div class="search_box">
					<el-date-picker
						class="search_date"
						clearable
						v-model="searchQuery.jilushijianTimes"
						type="daterange"
						format="YYYY-MM-DD HH:mm:ss"
						value-format="YYYY-MM-DD HH:mm:ss"
						range-separator="至"
						start-placeholder="记录时间开始时间"
						end-placeholder="记录时间结束时间"
						/>
				</div>
			</div>
			<div class="search_btn_view">
				<el-button class="search_btn" @click="searchClick">搜索</el-button>
				<el-button class="add_btn" v-if="btnAuth('yongyaojilu','新增')" @click="addClick">新增</el-button>
			</div>
            <div class="selects-box">
            </div>
		</div>



                <div class="table_view">
					<el-table v-loading="listLoading" class="data_table" :data="list" :row-style="{'cursor':'pointer'}"
						@row-click="tableDetailClick" :stripe='false'>
						<el-table-column :resizable='true' align="center" header-align="center" type="selection" width="55" />
						<el-table-column label="序号" width="120" :resizable='true' align="center" header-align="center">
							<template #default="scope">{{ (listQuery.page-1)*listQuery.limit+scope.$index + 1}}</template>
						</el-table-column>
						<el-table-column label="记录编号" :resizable='true' align="center" header-align="center">
							<template #default="scope">
								{{scope.row.jilubianhao}}
							</template>
						</el-table-column>
						<el-table-column label="医生账号" :resizable='true' align="center" header-align="center">
							<template #default="scope">
								{{scope.row.yishengzhanghao}}
							</template>
						</el-table-column>
						<el-table-column label="记录时间" :resizable='true' align="center" header-align="center">
							<template #default="scope">
								{{scope.row.jilushijian}}
							</template>
						</el-table-column>
						<el-table-column label="账号" :resizable='true' align="center" header-align="center">
							<template #default="scope">
								{{scope.row.zhanghao}}
							</template>
						</el-table-column>
						<el-table-column label="药品名称" :resizable='true' align="center" header-align="center">
							<template #default="scope">
								{{scope.row.yaopinmingcheng}}
							</template>
						</el-table-column>
						<el-table-column label="单价" :resizable='true' align="center" header-align="center">
							<template #default="scope">
								{{scope.row.danjia}}
							</template>
						</el-table-column>
						<el-table-column label="数量" :resizable='true' align="center" header-align="center">
							<template #default="scope">
								{{scope.row.shuliang}}
							</template>
						</el-table-column>
						<el-table-column label="用药金额" :resizable='true' align="center" header-align="center">
							<template #default="scope">
								{{scope.row.yongyaojine}}
							</template>
						</el-table-column>
						<el-table-column label="其他" :resizable='true' align="center" header-align="center">
							<template #default="scope">
								{{scope.row.qita}}
							</template>
						</el-table-column>
					</el-table>
                </div>

				<el-pagination
					background
					:layout="layouts.join(',')"
					:total="total"
					:page-size="listQuery.limit"
                    v-model:current-page="listQuery.page"
					prev-text="<"
					next-text=">"
					:hide-on-single-page="false"
					@size-change="sizeChange"
					@current-change="currentChange"/>


    </div>

    <el-dialog v-model="preViewVisible" :title="'查看大图'" width="40%" destroy-on-close>
        <div style="text-align:center">
            <img :src="preViewUrl" style="max-width: 100%;" alt="">
        </div>
    </el-dialog>
</template>

<script setup>
	import {
		ref,
		getCurrentInstance,
		nextTick,
        computed,
        inject,
	} from 'vue';
    const moment = window.moment
	import {
		useRoute,
		useRouter
	} from 'vue-router';
    import {
        useStore
    } from 'vuex';
    const store = useStore()
    const user = computed(()=>store.getters['user/session'])
	const context = getCurrentInstance()?.appContext.config.globalProperties;
	const router = useRouter()
	const route = useRoute()
    const baseUrl = ref(context.$config.url)
	//基础信息
	const tableName = 'yongyaojilu'
	const formName = '用药记录'
	//基础信息
	const breadList = ref([{
		name: formName
	}])
	const list = ref([])
	const listQuery = ref({
		page: 1,
		limit: 20,
	})
	const total = ref(0)
	const listLoading = ref(false)
	//权限验证
	const btnAuth = (e,a)=>{
		if(centerType.value){
			return context?.$toolUtil.isBackAuth(e,a)
		}else{
			return context?.$toolUtil.isAuth(e,a)
		}
	}
	const addClick = () => {
		router.push('/index/yongyaojiluAdd')
	}
	//判断是否从个人中心跳转
	const centerType = ref(false)
	//返回
	const backClick = () => {
		router.push(`/index/${context?.$toolUtil.storageGet('frontSessionTable')}Center`)
	}
	//搜索
	const searchQuery = ref({})
	//下拉列表
	const searchClick = async() => {
		listQuery.value.page = 1
		getList()
	}
	//分页
	const layouts = ref(["total","prev","pager","next","sizes"])
	const sizeChange = (size) => {
		listQuery.value.limit = size
		getList()
	}
	const currentChange = (page) => {
		listQuery.value.page = page
		getList()
	}
	//分页
	//列表
	const getList = (obj) => {
		listLoading.value = true
		let params = JSON.parse(JSON.stringify(listQuery.value))
		if (searchQuery.value.jilushijianTimes&&searchQuery.value.jilushijianTimes.length) {
			params.jilushijianStart = searchQuery.value.jilushijianTimes[0]
			params.jilushijianEnd = searchQuery.value.jilushijianTimes[1]
		}
		context?.$http({
			url: `${tableName}/${centerType.value?'page':'list'}`,
			method: 'get',
			params: params
		}).then(res => {
			listLoading.value = false
			list.value = res.data.data.list
			total.value = Number(res.data.data.total)
		})
	}
	const tableDetailClick = (row) => {
		router.push(`${tableName}Detail?id=` + row.id + (centerType.value?'&&centerType=1':''))
	}
	//下载文件
	const download = (file) =>{
		if(!file){
			context?.$toolUtil.message('文件不存在','error')
		}
		const a = document.createElement('a');
		a.style.display = 'none';
		a.setAttribute('target', '_blank');
		file && a.setAttribute('download', file);
		a.href = context?.$config.url + file;
		document.body.appendChild(a);
		a.click();
		document.body.removeChild(a);
	}
	// 查看大图
	const preViewUrl = ref('')
	const preViewVisible = ref(false)
	const preViewClick = (url) =>{
		preViewUrl.value = url
		preViewVisible.value = true
	}
	const init = async() => {
		if(route.query.centerType){
			centerType.value = true
		}
        if(context.$toolUtil.storageGet('frontToken') && !user.value.id){
            await store.dispatch("user/getSession")
        }
		getList()
	}
	init()
</script>
<style lang="scss" scoped>
</style>