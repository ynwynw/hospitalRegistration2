<template>
	<div class="edit_view">
        <div class="breadcrumb-wrapper" style="width: 100%;">
            <div class="bread_view">
                <el-breadcrumb separator="Ξ" class="breadcrumb">
                    <el-breadcrumb-item class="first_breadcrumb" :to="{ path: '/' }">首页</el-breadcrumb-item>
                    <el-breadcrumb-item class="second_breadcrumb" v-for="(item,index) in breadList" :key="index">{{item.name}}</el-breadcrumb-item>
                </el-breadcrumb>
            </div>
        </div>
		<el-form ref="formRef" :model="form" class="add_form" label-width="120px" :rules="rules">
			<el-row>
				<el-col :span="8">
					<el-form-item label="记录编号" prop="jilubianhao">
						<el-input class="list_inp" v-model="form.jilubianhao" placeholder="请输入记录编号" readonly></el-input>
					</el-form-item>
				</el-col>
				<el-col :span="8">
					<el-form-item label="医生账号" prop="yishengzhanghao">
						<el-input class="list_inp"
                                  v-model="form.yishengzhanghao"
                                  placeholder="医生账号"
                                  type="text"
							      :readonly="!isAdd||disabledForm.yishengzhanghao?true:false" />
					</el-form-item>
				</el-col>

				<el-col :span="8">
					<el-form-item label="记录时间" prop="jilushijian">
						<el-date-picker
							class="list_date"
							v-model="form.jilushijian"
							format="YYYY-MM-DD HH:mm:ss"
							value-format="YYYY-MM-DD HH:mm:ss"
							type="datetime"
							style="width:100%;"
							:readonly="!isAdd||disabledForm.jilushijian?true:false"
							placeholder="请选择记录时间" />
					</el-form-item>
				</el-col>
				<el-col :span="8">
					<el-form-item label="账号" prop="zhanghao">
						<el-input class="list_inp"
                                  v-model="form.zhanghao"
                                  placeholder="账号"
                                  type="text"
							      :readonly="!isAdd||disabledForm.zhanghao?true:false" />
					</el-form-item>
				</el-col>

				<el-col :span="8">
					<el-form-item label="药品名称" prop="yaopinmingcheng">
						<el-select
							class="list_sel"
							:disabled="!isAdd||disabledForm.yaopinmingcheng?true:false"
							v-model="form.yaopinmingcheng" 
							placeholder="请选择药品名称"
							style="width:100%;"
							@change="yaopinmingchengChange">
							<el-option v-for="(item,index) in yaopinmingchengLists" :label="item" :value="item">
							</el-option>
						</el-select>
					</el-form-item>
				</el-col>
				<el-col :span="8">
					<el-form-item label="单价" prop="danjia">
						<el-input class="list_inp"
                                  v-model.number="form.danjia"
                                  placeholder="单价"
                                  type="number"
							      :readonly="!isAdd||disabledForm.danjia?true:false" />
					</el-form-item>
				</el-col>

				<el-col :span="8">
					<el-form-item label="数量" prop="shuliang">
						<el-input class="list_inp"
                                  v-model.number="form.shuliang"
                                  placeholder="数量"
                                  type="text"
							      :readonly="!isAdd||disabledForm.shuliang?true:false" />
					</el-form-item>
				</el-col>

				<el-col :span="8">
					<el-form-item label="用药金额" prop="yongyaojine">
						<el-input class="list_inp" v-model="yongyaojine" placeholder="用药金额" readonly></el-input>
					</el-form-item>
				</el-col>
				<el-col :span="8">
					<el-form-item label="其他" prop="qita">
						<el-input class="list_inp"
                                  v-model="form.qita"
                                  placeholder="其他"
                                  type="text"
							      :readonly="!isAdd||disabledForm.qita?true:false" />
					</el-form-item>
				</el-col>

			</el-row>
			<div class="formModel_btn_box">
				<el-button class="formModel_cancel" @click="backClick">取消</el-button>
				<el-button class="formModel_confirm"
                           @click="save"
                           type="success"
				>
					保存
				</el-button>
			</div>
		</el-form>
	</div>
</template>
<script setup>
	import {
		ref,
		getCurrentInstance,
		watch,
		onUnmounted,
		onMounted,
		nextTick,
		computed
	} from 'vue';
	import {
		useRoute,
		useRouter
	} from 'vue-router';
    import {
        useStore
    } from 'vuex';
    const store = useStore()
    const user = computed(()=>store.getters['user/session'])
    const moment = window.moment
	const context = getCurrentInstance()?.appContext.config.globalProperties;
	const route = useRoute()
	const router = useRouter()
	//基础信息
	const tableName = 'yongyaojilu'
	const formName = '用药记录'
	//基础信息
	const breadList = ref([{
		name: formName
	}])
	//获取唯一标识
	const getUUID =()=> {
      return new Date().getTime();
    }
	//form表单
	const form = ref({
		jilubianhao: getUUID(),
		yishengzhanghao: '',
		jilushijian: '',
		zhanghao: '',
		yaopinmingcheng: '',
		danjia: 0,
		shuliang: 0,
		yongyaojine: 0,
		qita: '',
	})
	const formRef = ref(null)
	const id = ref(0)
	const type = ref('')
	const disabledForm = ref({
		jilubianhao : false,
		yishengzhanghao : false,
		jilushijian : false,
		zhanghao : false,
		yaopinmingcheng : false,
		danjia : false,
		shuliang : false,
		yongyaojine : false,
		qita : false,
	})
	const isAdd = ref(false)
	//表单验证
	const rules = ref({
		jilubianhao: [
		],
		yishengzhanghao: [
		],
		jilushijian: [
		],
		zhanghao: [
		],
		yaopinmingcheng: [
		],
		danjia: [
			{ validator: context.$toolUtil.validator.number, trigger: 'blur' },
		],
		shuliang: [
			{ validator: context.$toolUtil.validator.intNumber, trigger: 'blur' },
		],
		yongyaojine: [
			{ validator: context.$toolUtil.validator.number, trigger: 'blur' },
		],
		qita: [
		],
	})
	//药品名称列表
	const yaopinmingchengLists = ref([])
	const yongyaojine =computed(()=>{
		let c = form.value
        let a = Number(c.danjia)*Number(c.shuliang)
        form.value.yongyaojine = Number(a)?Number(parseFloat(a).toFixed(2)) : 0
        return Number(a)?Number(parseFloat(a).toFixed(2)) : 0
	})
	//获取info
	const getInfo = ()=>{
		context?.$http({
			url: `${tableName}/info/${id.value}`,
			method: 'get'
		}).then(res => {
			let reg=new RegExp('../../../file','g')
			form.value = res.data.data
		})
	}
	const crossRow = ref('')
	const crossTable = ref('')
	const crossTips = ref('')
	const crossColumnName = ref('')
	const crossColumnValue = ref('')
	//初始化
	const init = (formId=null,formType='add',formNames='',row=null,table=null,statusColumnName=null,tips=null,statusColumnValue=null) => {
        form.value.jilushijian = context?.$toolUtil.getCurDateTime()
		if(formId){
			id.value = formId
			type.value = formType
		}
		if(formType == 'add'){
			isAdd.value = true
		}else if(formType == 'info'){
			isAdd.value = false
			getInfo()
		}else if(formType == 'edit'){
			isAdd.value = true
			getInfo()
		}
		else if(formType == 'cross'){
			isAdd.value = true
			// getInfo()
			for(let x in row){
				if(x=='jilubianhao'){
					form.value.jilubianhao = row[x];
					disabledForm.value.jilubianhao = true;
					continue;
				}
				if(x=='yishengzhanghao'){
					form.value.yishengzhanghao = row[x];
					disabledForm.value.yishengzhanghao = true;
					continue;
				}
				if(x=='jilushijian'){
					form.value.jilushijian = row[x];
					disabledForm.value.jilushijian = true;
					continue;
				}
				if(x=='zhanghao'){
					form.value.zhanghao = row[x];
					disabledForm.value.zhanghao = true;
					continue;
				}
				if(x=='yaopinmingcheng'){
					form.value.yaopinmingcheng = row[x];
					disabledForm.value.yaopinmingcheng = true;
					continue;
				}
				if(x=='danjia'){
					form.value.danjia = row[x];
					disabledForm.value.danjia = true;
					continue;
				}
				if(x=='shuliang'){
					form.value.shuliang = row[x];
					disabledForm.value.shuliang = true;
					continue;
				}
				if(x=='yongyaojine'){
					form.value.yongyaojine = row[x];
					disabledForm.value.yongyaojine = true;
					continue;
				}
				if(x=='qita'){
					form.value.qita = row[x];
					disabledForm.value.qita = true;
					continue;
				}
			}
			if(row){
				crossRow.value = row
			}
			if(table){
				crossTable.value = table
			}
			if(tips){
				crossTips.value = tips
			}
			if(statusColumnName){
				crossColumnName.value = statusColumnName
			}
			if(statusColumnValue){
				crossColumnValue.value = statusColumnValue
			}
		}
		context?.$http({
			url: `${context?.$toolUtil.storageGet('frontSessionTable')}/session`,
			method: 'get'
		}).then(res => {
			var json = res.data.data
            if (localStorage.getItem('autoSave')) {
                localStorage.removeItem('autoSave')
                save()
            }
		})
		context?.$http({
			url: `option/yaopinxinxi/yaopinmingcheng`,
			method: 'get',
		}).then(res=>{
			yaopinmingchengLists.value = res.data.data
		})
		//由上级字段带出不可改
		disabledForm.value.danjia = true;
	}
	//初始化
	//取消
	const backClick = () => {
		history.back()
	}
	//药品名称回调
	const yaopinmingchengChange=()=>{
		context?.$http({
			url: `follow/yaopinxinxi/yaopinmingcheng?columnValue=` + form.value.yaopinmingcheng,
			method: 'get'
		}).then(res=>{
			//带出单价字段
			if(res.data.data.danjia){
				form.value.danjia = res.data.data.danjia
			}
		})
	}
	//提交
	const save=()=>{
		var table = crossTable.value
		var objcross = JSON.parse(JSON.stringify(crossRow.value))
		let crossUserId = ''
		let crossRefId = ''
		let crossOptNum = ''
		formRef.value.validate(async (valid)=>{
			if(valid){
                if(type.value == 'cross'){
                    if(crossColumnName.value!=''){
                        if(!crossColumnName.value.startsWith('[')){
                            for(let o in objcross){
                                if(o == crossColumnName.value){
                                    objcross[o] = crossColumnValue.value
                                }
                            }
                            //修改跨表数据
                            await changeCrossData(objcross)
                        }else{
                            crossUserId = context?.$toolUtil.storageGet('userid')
                            crossRefId = objcross['id']
                            crossOptNum = crossColumnName.value.replace(/\[/,"").replace(/\]/,"")
                        }
                    }
                }
				if(crossUserId&&crossRefId){    //限制用户操作次数
					form.value.crossuserid = crossUserId
					form.value.crossrefid = crossRefId
					let params = {
						page: 1,
						limit: 1000, 
						crossuserid:form.value.crossuserid,
						crossrefid:form.value.crossrefid,
					}
					context?.$http({
						url: `${tableName}/page`,
						method: 'get', 
						params: params 
					}).then(async (res)=>{
						if(res.data.data.total>=crossOptNum){
							context?.$toolUtil.message(`${crossTips.value}`,'error')
							return false
						}else{
							context?.$http({
								url: `${tableName}/${!form.value.id ? "save" : "update"}`,
								method: 'post', 
								data: form.value 
							}).then(async (res)=>{
                                context?.$toolUtil.message(`操作成功`,'success')
                                history.back()
							})
						}
					})
				}else{
					context?.$http({
						url: `${tableName}/${!form.value.id ? "save" : "update"}`,
						method: 'post', 
						data: form.value 
					}).then(async (res)=>{
                        context?.$toolUtil.message(`操作成功`,'success')
                        history.back()
					})
				}
			}
		})
	}
	//修改跨表数据
	const changeCrossData=(row,key)=>{
        if(type.value == 'cross'){
            let data = row
            if(key){	//如果有指定key，则只更新key属性
                data = {
                    id:row.id,
                }
                data[key] = row[key]
            }
            context?.$http({
                url: `${crossTable.value}/update`,
                method: 'post',
                data: data
            }).then(res=>{})
        }
	}
	onMounted(()=>{
		type.value = route.query.type?route.query.type:'add'
		let row = null
		let table = null
		let statusColumnName = null
		let tips = null
		let statusColumnValue = null
		if(type.value == 'cross'){
			row = context?.$toolUtil.storageGet('crossObj')?JSON.parse(context?.$toolUtil.storageGet('crossObj')):{}
			table = context?.$toolUtil.storageGet('crossTable')
			statusColumnName = context?.$toolUtil.storageGet('crossStatusColumnName')
			tips = context?.$toolUtil.storageGet('crossTips')
			statusColumnValue = context?.$toolUtil.storageGet('crossStatusColumnValue')
		}
		init(route.query.id?route.query.id:null, type.value,'', row, table, statusColumnName, tips, statusColumnValue)
	})
    onUnmounted(()=>{
        Object.keys(localStorage).map(item=>{
            if(item.startsWith('cross')){
                localStorage.removeItem(item)
            }
        })
    })
</script>
<style lang="scss" scoped>
</style>
<style lang="scss">
.edit_view {
    width: 100%;
    margin: 20px auto;
    padding: 0 7%;
    position: relative;
    font-size:16px;
    color:#666;
}
.edit_view .add_form{
    width: 100%;
    background: rgb(255, 255, 255);
    padding: 30px;
    border:0px solid #eee;
    border-radius: 4px;
    box-shadow:0px 4px 6px -3px #999;
}
.edit_view .add_form .el-form-item{
    margin: 0px 0px 20px;
    display: flex;
}
.edit_view .add_form .el-form-item .el-form-item__label{
    width: 150px;
    background: none;
    text-align: right;
    display: block;
    font-size: 16px;
    color: rgb(51, 51, 51);
    font-weight: 500;
}
.edit_view .add_form .el-form-item .el-form-item__content{
    display: flex;
    justify-content: flex-start;
    align-items: center;
    flex-wrap: wrap;
    width: calc(100% - 120px);
}
.edit_view .list_inp .el-input__wrapper{
    height: 36px;
}

.edit_view .add_form .el-form-item .el-form-item__content .list_sel{
    line-height: 36px;
    
    box-sizing: border-box;
    width: calc(100% - 120px);
    padding: 0px 10px;
    border-radius: 0px;
    background: rgb(255, 255, 255);
    font-size: 16px;
}

.edit_view .list_date{
    line-height: 36px;
}








</style>