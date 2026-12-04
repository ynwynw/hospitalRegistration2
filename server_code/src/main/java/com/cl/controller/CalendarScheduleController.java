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

import com.cl.entity.CalendarScheduleEntity;
import com.cl.entity.view.CalendarScheduleView;

import com.cl.service.CalendarScheduleService;
import com.cl.service.TokenService;

/**
 * 日历日程
 * 后端接口
 * @author 
 * @email 
 * @date 2026-02-25 16:06:40
 */
@RestController
@RequestMapping("/calendarschedule")
public class CalendarScheduleController {
    @Autowired
    private CalendarScheduleService calendarScheduleService;









    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,CalendarScheduleEntity calendarSchedule,
                                                                                            HttpServletRequest request){
                    String tableName = request.getSession().getAttribute("tableName").toString();
                                                                                                                                                            if(tableName.equals("yonghu")) {
                    calendarSchedule.setZhanghao((String)request.getSession().getAttribute("username"));
                                    }
                                                                EntityWrapper<CalendarScheduleEntity> ew = new EntityWrapper<CalendarScheduleEntity>();
                                                                                                                                        
        
        
        PageUtils page = calendarScheduleService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, calendarSchedule), params), params));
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
    public R list(@RequestParam Map<String, Object> params,CalendarScheduleEntity calendarSchedule,
		HttpServletRequest request){
        EntityWrapper<CalendarScheduleEntity> ew = new EntityWrapper<CalendarScheduleEntity>();

		PageUtils page = calendarScheduleService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, calendarSchedule), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }

	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( CalendarScheduleEntity calendarSchedule){
       	EntityWrapper<CalendarScheduleEntity> ew = new EntityWrapper<CalendarScheduleEntity>();
      	ew.allEq(MPUtil.allEQMapPre( calendarSchedule, MPUtil.camelToSnake("calendarSchedule")));
        return R.ok().put("data", calendarScheduleService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(CalendarScheduleEntity calendarSchedule){
        EntityWrapper< CalendarScheduleEntity> ew = new EntityWrapper< CalendarScheduleEntity>();
 		ew.allEq(MPUtil.allEQMapPre( calendarSchedule, MPUtil.camelToSnake("calendarSchedule")));
		CalendarScheduleView calendarScheduleView =  calendarScheduleService.selectView(ew);
		return R.ok("查询日历日程成功").put("data", calendarScheduleView);
    }
	
    /**
     * 后端详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        CalendarScheduleEntity calendarSchedule = calendarScheduleService.selectById(id);
		calendarSchedule = calendarScheduleService.selectView(new EntityWrapper<CalendarScheduleEntity>().eq("id", id));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(calendarSchedule,deSens);
        return R.ok().put("data", calendarSchedule);
    }

    /**
     * 前端详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        CalendarScheduleEntity calendarSchedule = calendarScheduleService.selectById(id);
		calendarSchedule = calendarScheduleService.selectView(new EntityWrapper<CalendarScheduleEntity>().eq("id", id));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(calendarSchedule,deSens);
        return R.ok().put("data", calendarSchedule);
    }
    



    /**
     * 后端保存
     */
    @RequestMapping("/save")
    @SysLog("新增日历日程")
    public R save(@RequestBody CalendarScheduleEntity calendarSchedule, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(calendarSchedule);
        calendarScheduleService.insert(calendarSchedule);
        return R.ok().put("data",calendarSchedule.getId());
    }
    
    /**
     * 前端保存
     */
    @SysLog("新增日历日程")
    @RequestMapping("/add")
    public R add(@RequestBody CalendarScheduleEntity calendarSchedule, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(calendarSchedule);
        calendarScheduleService.insert(calendarSchedule);
        return R.ok();
    }


    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    @SysLog("修改日历日程")
    public R update(@RequestBody CalendarScheduleEntity calendarSchedule, HttpServletRequest request){
        //ValidatorUtils.validateEntity(calendarSchedule);
        calendarScheduleService.updateById(calendarSchedule);//全部更新
        return R.ok();
    }



    

    /**
     * 删除
     */
    @RequestMapping("/delete")
    @SysLog("删除日历日程")
    public R delete(@RequestBody Long[] ids){
        calendarScheduleService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }

    	








}
