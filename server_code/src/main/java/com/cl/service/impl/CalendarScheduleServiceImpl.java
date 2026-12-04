package com.cl.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.baomidou.mybatisplus.plugins.Page;
import com.baomidou.mybatisplus.service.impl.ServiceImpl;
import com.cl.utils.PageUtils;
import com.cl.utils.Query;


import com.cl.dao.CalendarScheduleDao;
import com.cl.entity.CalendarScheduleEntity;
import com.cl.service.CalendarScheduleService;
import com.cl.entity.view.CalendarScheduleView;

@Service("calendarScheduleService")
public class CalendarScheduleServiceImpl extends ServiceImpl<CalendarScheduleDao, CalendarScheduleEntity> implements CalendarScheduleService {

    	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<CalendarScheduleEntity> page = this.selectPage(
                new Query<CalendarScheduleEntity>(params).getPage(),
                new EntityWrapper<CalendarScheduleEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<CalendarScheduleEntity> wrapper) {
		  Page<CalendarScheduleView> page =new Query<CalendarScheduleView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}
    
	@Override
	public List<CalendarScheduleView> selectListView(Wrapper<CalendarScheduleEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public CalendarScheduleView selectView(Wrapper<CalendarScheduleEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}
	
	


}
