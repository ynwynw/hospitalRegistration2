package com.cl.controller;

import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.text.ParseException;
import java.util.*;
import java.lang.*;
import java.math.*;
import java.util.stream.Collectors;
import javax.servlet.http.HttpServletRequest;
import java.io.IOException;

import com.cl.utils.*;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.cl.annotation.IgnoreAuth;
import com.cl.annotation.SysLog;

import com.cl.entity.JianchajiluEntity;
import com.cl.entity.view.JianchajiluView;

import com.cl.service.JianchajiluService;
import com.cl.service.TokenService;

/**
 * 检查记录
 * 后端接口
 * @author 
 * @email 
 * @date 2026-02-25 16:06:39
 */
@RestController
@RequestMapping("/jianchajilu")
public class JianchajiluController {
    @Autowired
    private JianchajiluService jianchajiluService;









    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,JianchajiluEntity jianchajilu,
                                                                    @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss") Date jilushijianStart,
                    @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss") Date jilushijianEnd,
                                                                                HttpServletRequest request){
                    String tableName = request.getSession().getAttribute("tableName").toString();
                                                                        if(tableName.equals("yisheng")) {
                    jianchajilu.setYishengzhanghao((String)request.getSession().getAttribute("username"));
                                    }
                                                                                                            if(tableName.equals("yonghu")) {
                    jianchajilu.setZhanghao((String)request.getSession().getAttribute("username"));
                                    }
                                                                                                                                                    EntityWrapper<JianchajiluEntity> ew = new EntityWrapper<JianchajiluEntity>();
                                                                                                if(jilushijianStart!=null) ew.ge("jilushijian", jilushijianStart);
                    if(jilushijianEnd!=null) ew.le("jilushijian", jilushijianEnd);
                                                                                                                    
        
        
        PageUtils page = jianchajiluService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, jianchajilu), params), params));
        Map<String, String> deSens = new HashMap<>();
                                                                                                                                                            //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }







    /**
     * 前端列表
     */
	@IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,JianchajiluEntity jianchajilu,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss") Date jilushijianStart,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss") Date jilushijianEnd,
		HttpServletRequest request){
        EntityWrapper<JianchajiluEntity> ew = new EntityWrapper<JianchajiluEntity>();
                if(jilushijianStart!=null) ew.ge("jilushijian", jilushijianStart);
                if(jilushijianEnd!=null) ew.le("jilushijian", jilushijianEnd);

		PageUtils page = jianchajiluService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, jianchajilu), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }

	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( JianchajiluEntity jianchajilu){
       	EntityWrapper<JianchajiluEntity> ew = new EntityWrapper<JianchajiluEntity>();
      	ew.allEq(MPUtil.allEQMapPre( jianchajilu, MPUtil.camelToSnake("jianchajilu")));
        return R.ok().put("data", jianchajiluService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(JianchajiluEntity jianchajilu){
        EntityWrapper< JianchajiluEntity> ew = new EntityWrapper< JianchajiluEntity>();
 		ew.allEq(MPUtil.allEQMapPre( jianchajilu, MPUtil.camelToSnake("jianchajilu")));
		JianchajiluView jianchajiluView =  jianchajiluService.selectView(ew);
		return R.ok("查询检查记录成功").put("data", jianchajiluView);
    }
	
    /**
     * 后端详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        JianchajiluEntity jianchajilu = jianchajiluService.selectById(id);
		jianchajilu = jianchajiluService.selectView(new EntityWrapper<JianchajiluEntity>().eq("id", id));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(jianchajilu,deSens);
        return R.ok().put("data", jianchajilu);
    }

    /**
     * 前端详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        JianchajiluEntity jianchajilu = jianchajiluService.selectById(id);
		jianchajilu = jianchajiluService.selectView(new EntityWrapper<JianchajiluEntity>().eq("id", id));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(jianchajilu,deSens);
        return R.ok().put("data", jianchajilu);
    }
    



    /**
     * 后端保存
     */
    @RequestMapping("/save")
    @SysLog("新增检查记录")
    public R save(@RequestBody JianchajiluEntity jianchajilu, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(jianchajilu);
        jianchajiluService.insert(jianchajilu);
        return R.ok().put("data",jianchajilu.getId());
    }
    
    /**
     * 前端保存
     */
    @SysLog("新增检查记录")
    @RequestMapping("/add")
    public R add(@RequestBody JianchajiluEntity jianchajilu, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(jianchajilu);
        jianchajiluService.insert(jianchajilu);
        return R.ok();
    }


    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    @SysLog("修改检查记录")
    public R update(@RequestBody JianchajiluEntity jianchajilu, HttpServletRequest request){
        //ValidatorUtils.validateEntity(jianchajilu);
        jianchajiluService.updateById(jianchajilu);//全部更新
        return R.ok();
    }



    

    /**
     * 删除
     */
    @RequestMapping("/delete")
    @SysLog("删除检查记录")
    public R delete(@RequestBody Long[] ids){
        jianchajiluService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }

    	








}
