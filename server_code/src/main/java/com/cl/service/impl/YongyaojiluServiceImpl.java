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


import com.cl.dao.YongyaojiluDao;
import com.cl.entity.YongyaojiluEntity;
import com.cl.service.YongyaojiluService;
import com.cl.entity.view.YongyaojiluView;

@Service("yongyaojiluService")
public class YongyaojiluServiceImpl extends ServiceImpl<YongyaojiluDao, YongyaojiluEntity> implements YongyaojiluService {

    	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<YongyaojiluEntity> page = this.selectPage(
                new Query<YongyaojiluEntity>(params).getPage(),
                new EntityWrapper<YongyaojiluEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<YongyaojiluEntity> wrapper) {
		  Page<YongyaojiluView> page =new Query<YongyaojiluView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}
    
	@Override
	public List<YongyaojiluView> selectListView(Wrapper<YongyaojiluEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public YongyaojiluView selectView(Wrapper<YongyaojiluEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}
	
	


}
