package com.cl.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.cl.utils.PageUtils;
import com.cl.entity.CalendarScheduleEntity;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.CalendarScheduleView;


/**
 * 日历日程
 *
 * @author 
 * @email 
 * @date 2026-02-25 16:06:40
 */
public interface CalendarScheduleService extends IService<CalendarScheduleEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<CalendarScheduleView> selectListView(Wrapper<CalendarScheduleEntity> wrapper);
   	
   	CalendarScheduleView selectView(@Param("ew") Wrapper<CalendarScheduleEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<CalendarScheduleEntity> wrapper);
   	
   
}

