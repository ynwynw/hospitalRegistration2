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

import com.cl.entity.JianchaanpaiEntity;
import com.cl.entity.view.JianchaanpaiView;

import com.cl.service.JianchaanpaiService;
import com.cl.service.TokenService;

/**
 * 检查安排
 * 后端接口
 * @author 
 * @email 
 * @date 2026-02-25 16:06:39
 */
@RestController
@RequestMapping("/jianchaanpai")
public class JianchaanpaiController {
    @Autowired
    private JianchaanpaiService jianchaanpaiService;









    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,JianchaanpaiEntity jianchaanpai,
                                                                                                                                                                                            HttpServletRequest request){
                    String tableName = request.getSession().getAttribute("tableName").toString();
                                                                                                                                                            if(tableName.equals("yisheng")) {
                    jianchaanpai.setYishengzhanghao((String)request.getSession().getAttribute("username"));
                                    }
                                                                                                                                        if(tableName.equals("yonghu")) {
                    jianchaanpai.setZhanghao((String)request.getSession().getAttribute("username"));
                                    }
                                                                                                                                                                                                            EntityWrapper<JianchaanpaiEntity> ew = new EntityWrapper<JianchaanpaiEntity>();
                                                                                                                                                                                                                                                                                                        
        
        
        PageUtils page = jianchaanpaiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, jianchaanpai), params), params));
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
    public R list(@RequestParam Map<String, Object> params,JianchaanpaiEntity jianchaanpai,
		HttpServletRequest request){
        EntityWrapper<JianchaanpaiEntity> ew = new EntityWrapper<JianchaanpaiEntity>();

		PageUtils page = jianchaanpaiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, jianchaanpai), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }

	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( JianchaanpaiEntity jianchaanpai){
       	EntityWrapper<JianchaanpaiEntity> ew = new EntityWrapper<JianchaanpaiEntity>();
      	ew.allEq(MPUtil.allEQMapPre( jianchaanpai, MPUtil.camelToSnake("jianchaanpai")));
        return R.ok().put("data", jianchaanpaiService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(JianchaanpaiEntity jianchaanpai){
        EntityWrapper< JianchaanpaiEntity> ew = new EntityWrapper< JianchaanpaiEntity>();
 		ew.allEq(MPUtil.allEQMapPre( jianchaanpai, MPUtil.camelToSnake("jianchaanpai")));
		JianchaanpaiView jianchaanpaiView =  jianchaanpaiService.selectView(ew);
		return R.ok("查询检查安排成功").put("data", jianchaanpaiView);
    }
	
    /**
     * 后端详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        JianchaanpaiEntity jianchaanpai = jianchaanpaiService.selectById(id);
		jianchaanpai = jianchaanpaiService.selectView(new EntityWrapper<JianchaanpaiEntity>().eq("id", id));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(jianchaanpai,deSens);
        return R.ok().put("data", jianchaanpai);
    }

    /**
     * 前端详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        JianchaanpaiEntity jianchaanpai = jianchaanpaiService.selectById(id);
		jianchaanpai = jianchaanpaiService.selectView(new EntityWrapper<JianchaanpaiEntity>().eq("id", id));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(jianchaanpai,deSens);
        return R.ok().put("data", jianchaanpai);
    }
    



    /**
     * 后端保存
     */
    @RequestMapping("/save")
    @SysLog("新增检查安排")
    public R save(@RequestBody JianchaanpaiEntity jianchaanpai, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(jianchaanpai);
        jianchaanpaiService.insert(jianchaanpai);
        return R.ok().put("data",jianchaanpai.getId());
    }
    
    /**
     * 前端保存
     */
    @SysLog("新增检查安排")
    @RequestMapping("/add")
    public R add(@RequestBody JianchaanpaiEntity jianchaanpai, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(jianchaanpai);
        jianchaanpaiService.insert(jianchaanpai);
        return R.ok();
    }


    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    @SysLog("修改检查安排")
    public R update(@RequestBody JianchaanpaiEntity jianchaanpai, HttpServletRequest request){
        //ValidatorUtils.validateEntity(jianchaanpai);
        jianchaanpaiService.updateById(jianchaanpai);//全部更新
        return R.ok();
    }



    

    /**
     * 删除
     */
    @RequestMapping("/delete")
    @SysLog("删除检查安排")
    public R delete(@RequestBody Long[] ids){
        jianchaanpaiService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }

    	








}
