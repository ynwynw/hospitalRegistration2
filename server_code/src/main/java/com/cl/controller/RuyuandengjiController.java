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

import com.cl.entity.RuyuandengjiEntity;
import com.cl.entity.view.RuyuandengjiView;

import com.cl.service.RuyuandengjiService;
import com.cl.service.TokenService;

/**
 * 入院登记
 * 后端接口
 * @author 
 * @email 
 * @date 2026-02-25 16:06:39
 */
@RestController
@RequestMapping("/ruyuandengji")
public class RuyuandengjiController {
    @Autowired
    private RuyuandengjiService ruyuandengjiService;









    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,RuyuandengjiEntity ruyuandengji,
                                                                    @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss") Date dengjishijianStart,
                    @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss") Date dengjishijianEnd,
                                                        HttpServletRequest request){
                    String tableName = request.getSession().getAttribute("tableName").toString();
                                                                        if(tableName.equals("yisheng")) {
                    ruyuandengji.setYishengzhanghao((String)request.getSession().getAttribute("username"));
                                    }
                                                                                                            if(tableName.equals("yonghu")) {
                    ruyuandengji.setZhanghao((String)request.getSession().getAttribute("username"));
                                    }
                                                                                            EntityWrapper<RuyuandengjiEntity> ew = new EntityWrapper<RuyuandengjiEntity>();
                                                                                                if(dengjishijianStart!=null) ew.ge("dengjishijian", dengjishijianStart);
                    if(dengjishijianEnd!=null) ew.le("dengjishijian", dengjishijianEnd);
                                                                            
        
        
        PageUtils page = ruyuandengjiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, ruyuandengji), params), params));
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
    public R list(@RequestParam Map<String, Object> params,RuyuandengjiEntity ruyuandengji,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss") Date dengjishijianStart,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss") Date dengjishijianEnd,
		HttpServletRequest request){
        EntityWrapper<RuyuandengjiEntity> ew = new EntityWrapper<RuyuandengjiEntity>();
                if(dengjishijianStart!=null) ew.ge("dengjishijian", dengjishijianStart);
                if(dengjishijianEnd!=null) ew.le("dengjishijian", dengjishijianEnd);

		PageUtils page = ruyuandengjiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, ruyuandengji), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }

	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( RuyuandengjiEntity ruyuandengji){
       	EntityWrapper<RuyuandengjiEntity> ew = new EntityWrapper<RuyuandengjiEntity>();
      	ew.allEq(MPUtil.allEQMapPre( ruyuandengji, MPUtil.camelToSnake("ruyuandengji")));
        return R.ok().put("data", ruyuandengjiService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(RuyuandengjiEntity ruyuandengji){
        EntityWrapper< RuyuandengjiEntity> ew = new EntityWrapper< RuyuandengjiEntity>();
 		ew.allEq(MPUtil.allEQMapPre( ruyuandengji, MPUtil.camelToSnake("ruyuandengji")));
		RuyuandengjiView ruyuandengjiView =  ruyuandengjiService.selectView(ew);
		return R.ok("查询入院登记成功").put("data", ruyuandengjiView);
    }
	
    /**
     * 后端详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        RuyuandengjiEntity ruyuandengji = ruyuandengjiService.selectById(id);
		ruyuandengji = ruyuandengjiService.selectView(new EntityWrapper<RuyuandengjiEntity>().eq("id", id));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(ruyuandengji,deSens);
        return R.ok().put("data", ruyuandengji);
    }

    /**
     * 前端详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        RuyuandengjiEntity ruyuandengji = ruyuandengjiService.selectById(id);
		ruyuandengji = ruyuandengjiService.selectView(new EntityWrapper<RuyuandengjiEntity>().eq("id", id));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(ruyuandengji,deSens);
        return R.ok().put("data", ruyuandengji);
    }
    



    /**
     * 后端保存
     */
    @RequestMapping("/save")
    @SysLog("新增入院登记")
    public R save(@RequestBody RuyuandengjiEntity ruyuandengji, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(ruyuandengji);
        ruyuandengjiService.insert(ruyuandengji);
        return R.ok().put("data",ruyuandengji.getId());
    }
    
    /**
     * 前端保存
     */
    @SysLog("新增入院登记")
    @RequestMapping("/add")
    public R add(@RequestBody RuyuandengjiEntity ruyuandengji, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(ruyuandengji);
        ruyuandengjiService.insert(ruyuandengji);
        return R.ok();
    }


    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    @SysLog("修改入院登记")
    public R update(@RequestBody RuyuandengjiEntity ruyuandengji, HttpServletRequest request){
        //ValidatorUtils.validateEntity(ruyuandengji);
        ruyuandengjiService.updateById(ruyuandengji);//全部更新
        return R.ok();
    }



    

    /**
     * 删除
     */
    @RequestMapping("/delete")
    @SysLog("删除入院登记")
    public R delete(@RequestBody Long[] ids){
        ruyuandengjiService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }

    	








}
