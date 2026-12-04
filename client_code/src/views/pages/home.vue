<template>
    <div class="home_box">



			<!-- 医生推荐 -->
            <div class="recomList_view">
<div class="tableName"><span>医生推荐</span></div>
<div class="list">
    <div v-for="(item,index) in yishengRecomList" @click="detailClick('yisheng',item.id)" class="item" style="cursor: pointer;">
        <img v-if="item.imgUrls" :src="item.imgUrls[0]" alt="">
        <div class="content">

<div class="title">医生账号：{{item.yishengzhanghao}}</div>
<div class="title">医生姓名：{{item.yishengxingming}}</div>

            <div class="num-row">

<div class="storeupnum">
	<span class="iconfont icon-likeline4"></span>
	<div class="num">{{item.storeupNumber}}</div>
</div>


            </div>
        </div>
    </div>
</div>
<div class="more" @click="moreClick('yisheng')" style="cursor: pointer;"><span>查看更多 ></span></div>
            </div>


			<!-- 公告资讯 -->
			<div class="newsList_view">
<div class="tableName"><span>公告资讯</span></div>
<div class="list">
        <template v-for="(item,index) in newsList">
            <div v-if="index>=0" class="item" @click="newsDetailClick(item)" style="cursor: pointer;">
                <div class="imgbox" v-if="item.imgUrls">
                   <img :src="item.imgUrls[0]" >
                </div>
                <div class="infobox">
                   <div class="title">{{item.title}}</div>
                   <div class="intro text-two-row">{{item.introduction}}</div>
                   <div class="date">{{moment(item.addtime).format('YYYY-MM-DD')}}<span>阅读全文</span></div>
                </div>
            </div>
        </template>
        <div class="more" @click="moreClick('news')" style="cursor: pointer"><span>查看更多 ></span></div>
</div>

			</div>



    </div>
    <formModel ref="newsFormModelRef"></formModel>
</template>

<script setup>
	import {
		ref,
        computed,
		getCurrentInstance
	} from 'vue';
    const moment = window.moment
	import {
		useRouter
	} from 'vue-router';
    import {
        useStore
    } from 'vuex';
    const store = useStore()
    const user = computed(()=>store.getters['user/session'])
	const context = getCurrentInstance()?.appContext.config.globalProperties;
	const router = useRouter()
    const baseUrl = ref(context.$config.url)
	//医生推荐
	const yishengRecomList = ref([])
	const getyishengRecomList = () => {
		let autoSortUrl = 'yisheng/autoSort'
		if(context?.$toolUtil.storageGet('frontToken')){
			autoSortUrl = "yisheng/autoSort2"
		}
		let params = {
			page: 1,
			limit: 4,
		}
		context?.$http({
			url: autoSortUrl,
			method: 'get',
			params: params
		}).then(res => {
			yishengRecomList.value = res.data.data.list
			yishengRecomList.value.forEach(item=>{
				if(item.touxiang!=null){
					item.imgUrls = item.touxiang.split(',').map(item=>(isHttp(item)?'':context.$config.url)+item)
				}else{
                    item.imgUrls = []
                }
			})
		})
	}
	//公告资讯弹窗
	import formModel from './news/formModel'
	const newsFormModelRef = ref(null)
	//公告资讯
	const newsList = ref([])
	const getNewsList = () => {
		context?.$http({
			url: 'news/list',
			method: 'get',
			params:{
				page:1,
				limit: 4,
                sort:'id',
                order:'desc',
			}
		}).then(res=>{
			newsList.value = res.data.data.list
			newsList.value.forEach(item=>{
                let urls = item.picture.split(',')
                item.imgUrls = urls.map(url=>{
                    if(isHttp(url)){
                        return url
                    }else{
                        return baseUrl.value+url
                    }
                })
			})
		})
	}
	const newsDetailClick = (item) => {
		if (item && item.id){
			newsFormModelRef.value.init(item.id)
		}
	}
	//判断图片链接是否带http
	const isHttp = (str) => {
        return str && str.substr(0,4)=='http';
    }
	//跳转详情
	const detailClick = (table,id) => {
		router.push(`/index/${table}Detail?id=${id}`)
	}
	const moreClick = (table) => {
		router.push(`/index/${table}List`)
	}
	const init = () => {
		//医生推荐
		getyishengRecomList()
		//公告资讯
		getNewsList()
	}
	init()
</script>

<style lang="scss">
.home_box {
    width: 100%;
    margin: 0 auto;
    padding: 10px 7%;
    display: flex;
    flex-wrap: wrap;
}
.recomList_view {
    width: 100%;
    margin-top: 30px;
    position: relative;
}
.recomList_view .tableName {
    text-align: left;
    font-size: 26px;
    letter-spacing: 1px;
}
.recomList_view .tableName span{
    padding:0 0 6px;
    border-bottom: 2px solid var(--theme);
}

.recomList_view .list {
    width: 100%;
    display: flex;
    gap: 30px;
    flex-wrap: wrap;
    margin-top: 30px;
}

.recomList_view .list .item {
    flex: 1;
    max-width: 25%;
    min-width: 20%;
    border-radius: 10px;
    overflow: hidden;
    background: #fff;
    box-shadow:0px 4px 6px -3px #999;
}

.recomList_view .item img {
    width: 100%;
    height: 242px;
    object-fit: cover;
}

.recomList_view .thumbsupnum,.recomList_view  .storeupnum,.recomList_view .clicknum {
    display: flex;
    align-items: center;
    gap: 6px;
}

.recomList_view .categoryList .item {
    background: #f0f0f0;
    padding: 10px 20px;
    text-align: center;
    min-width: 100px;
}

.recomList_view .el-carousel {
    height: 100%;
}

.recomList_view .el-carousel img {
    height: 100%;
}

.recomList_view .el-carousel__container {
    height: 100%;
}

.recomList_view .content {
    width: 100%;
    padding: 14px;
    display: flex;
    flex-wrap: wrap;
}
.recomList_view .content .title{
    width: 100%;  
}
.recomList_view .price {
    width: 100%;
    text-align: left;
    color: #b4102c;
    font-weight: 600;
    line-height: 1.5;
    margin: 5px 0 0 0;
    order: 5;
}
.recomList_view .price .number {
    font-size: 16px;
}


.recomList_view .num-row {
    display: flex;
    flex-wrap: wrap;
    margin-top: 10px;
    order:8;
}

.recomList_view .thumbsupnum {
    color: var(--theme);
    margin-right: 10px;
}

.recomList_view .storeupnum {
    color: #ff8400;
    margin-right: 10px;
}

.recomList_view .clicknum {
    color: #ff0015;
    margin-right: 10px;
}

.recomList_view .more {
    width: auto;
    position: absolute;
    top:20px;
    right:0;
}
.recomList_view .more span{
    color: var(--theme);
}

.newsList_view {
    width: 100%;
    margin-top: 30px;
    position: relative;
}
.newsList_view .tableName {
    text-align: left;
    font-size: 26px;
    letter-spacing: 1px;
}
.newsList_view .tableName span{
    padding:0 0 6px;
    border-bottom: 2px solid var(--theme);
}

.newsList_view .list {
    width: 100%;
    margin-top: 30px;
    display: flex;
    flex-wrap: wrap;
    justify-content: space-between;
}

.newsList_view .item {
    width: 49%;  
    background:#fff;
    padding:10px;
    margin:0 0 20px 0;
    border-radius: 4px;
    box-shadow:0px 4px 6px -3px #999;
    display: flex;
    flex-wrap: wrap;
    justify-content: space-between;  
}
.newsList_view .item .imgbox {
    margin: 0 20px 0 0;
}
.newsList_view .item .imgbox img{
    width: 200px;
    height: 135px;
    object-fit: cover;
    border-radius: 4px;
}
.newsList_view .item .infobox {
    flex:1;
}
.newsList_view .item .infobox .title {
    width: 100%;
    font-size: 16px;
    color: #000;
    font-weight: 600;
    overflow: hidden;
    white-space: nowrap;
    text-overflow: ellipsis;
}
.newsList_view .item .infobox .intro{
    margin-top:5px;
    font-size: 14px;
    color: #999;
    line-height: 24px;
    padding-right: 10px;
}
.newsList_view .item .infobox .date {
    margin-top:5px;
    text-align: left;
    color: #999;
}
.newsList_view .item .infobox .date span{
    display: block;
    float: right;
    color: var(--theme);
    padding-right: 10px;
}
.newsList_view .el-carousel {
    height: 100%;
}
.newsList_view .el-carousel__container {
    height: 100%;
}

.newsList_view .more {
    width: auto;
    position: absolute;
    top:20px;
    right:0;
}
.newsList_view .more span{
    color: var(--theme);
}
</style>