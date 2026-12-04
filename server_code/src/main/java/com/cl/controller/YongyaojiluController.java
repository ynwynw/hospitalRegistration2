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

import com.cl.entity.YongyaojiluEntity;
import com.cl.entity.view.YongyaojiluView;

import com.cl.service.YongyaojiluService;
import com.cl.service.TokenService;

/**
 * 用药记录
 * 后端接口
 * @author 
 * @email 
 * @date 2026-02-25 16:06:39
 */
@RestController
@RequestMapping("/yongyaojilu")
public class YongyaojiluController {
    @Autowired
    private YongyaojiluService yongyaojiluService;









    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,YongyaojiluEntity yongyaojilu,
                                                                    @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss") Date jilushijianStart,
                    @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss") Date jilushijianEnd,
                                                                                                        HttpServletRequest request){
                    String tableName = request.getSession().getAttribute("tableName").toString();
                                                                        if(tableName.equals("yisheng")) {
                    yongyaojilu.setYishengzhanghao((String)request.getSession().getAttribute("username"));
                                    }
                                                                                                            if(tableName.equals("yonghu")) {
                    yongyaojilu.setZhanghao((String)request.getSession().getAttribute("username"));
                                    }
                                                                                                                                                                                                            EntityWrapper<YongyaojiluEntity> ew = new EntityWrapper<YongyaojiluEntity>();
                                                                                                if(jilushijianStart!=null) ew.ge("jilushijian", jilushijianStart);
                    if(jilushijianEnd!=null) ew.le("jilushijian", jilushijianEnd);
                                                                                                                                                            
        
        
        PageUtils page = yongyaojiluService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, yongyaojilu), params), params));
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
    public R list(@RequestParam Map<String, Object> params,YongyaojiluEntity yongyaojilu,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss") Date jilushijianStart,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss") Date jilushijianEnd,
		HttpServletRequest request){
        EntityWrapper<YongyaojiluEntity> ew = new EntityWrapper<YongyaojiluEntity>();
                if(jilushijianStart!=null) ew.ge("jilushijian", jilushijianStart);
                if(jilushijianEnd!=null) ew.le("jilushijian", jilushijianEnd);

		PageUtils page = yongyaojiluService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, yongyaojilu), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }

	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( YongyaojiluEntity yongyaojilu){
       	EntityWrapper<YongyaojiluEntity> ew = new EntityWrapper<YongyaojiluEntity>();
      	ew.allEq(MPUtil.allEQMapPre( yongyaojilu, MPUtil.camelToSnake("yongyaojilu")));
        return R.ok().put("data", yongyaojiluService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(YongyaojiluEntity yongyaojilu){
        EntityWrapper< YongyaojiluEntity> ew = new EntityWrapper< YongyaojiluEntity>();
 		ew.allEq(MPUtil.allEQMapPre( yongyaojilu, MPUtil.camelToSnake("yongyaojilu")));
		YongyaojiluView yongyaojiluView =  yongyaojiluService.selectView(ew);
		return R.ok("查询用药记录成功").put("data", yongyaojiluView);
    }
	
    /**
     * 后端详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        YongyaojiluEntity yongyaojilu = yongyaojiluService.selectById(id);
		yongyaojilu = yongyaojiluService.selectView(new EntityWrapper<YongyaojiluEntity>().eq("id", id));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(yongyaojilu,deSens);
        return R.ok().put("data", yongyaojilu);
    }

    /**
     * 前端详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        YongyaojiluEntity yongyaojilu = yongyaojiluService.selectById(id);
		yongyaojilu = yongyaojiluService.selectView(new EntityWrapper<YongyaojiluEntity>().eq("id", id));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(yongyaojilu,deSens);
        return R.ok().put("data", yongyaojilu);
    }
    



    /**
     * 后端保存
     */
    @RequestMapping("/save")
    @SysLog("新增用药记录")
    public R save(@RequestBody YongyaojiluEntity yongyaojilu, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(yongyaojilu);
        yongyaojiluService.insert(yongyaojilu);
        return R.ok().put("data",yongyaojilu.getId());
    }
    
    /**
     * 前端保存
     */
    @SysLog("新增用药记录")
    @RequestMapping("/add")
    public R add(@RequestBody YongyaojiluEntity yongyaojilu, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(yongyaojilu);
        yongyaojiluService.insert(yongyaojilu);
        return R.ok();
    }


    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    @SysLog("修改用药记录")
    public R update(@RequestBody YongyaojiluEntity yongyaojilu, HttpServletRequest request){
        //ValidatorUtils.validateEntity(yongyaojilu);
        yongyaojiluService.updateById(yongyaojilu);//全部更新
        return R.ok();
    }



    

    /**
     * 删除
     */
    @RequestMapping("/delete")
    @SysLog("删除用药记录")
    public R delete(@RequestBody Long[] ids){
        yongyaojiluService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }

    	








}
