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


import com.cl.dao.RuyuandengjiDao;
import com.cl.entity.RuyuandengjiEntity;
import com.cl.service.RuyuandengjiService;
import com.cl.entity.view.RuyuandengjiView;

@Service("ruyuandengjiService")
public class RuyuandengjiServiceImpl extends ServiceImpl<RuyuandengjiDao, RuyuandengjiEntity> implements RuyuandengjiService {

    	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<RuyuandengjiEntity> page = this.selectPage(
                new Query<RuyuandengjiEntity>(params).getPage(),
                new EntityWrapper<RuyuandengjiEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<RuyuandengjiEntity> wrapper) {
		  Page<RuyuandengjiView> page =new Query<RuyuandengjiView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}
    
	@Override
	public List<RuyuandengjiView> selectListView(Wrapper<RuyuandengjiEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public RuyuandengjiView selectView(Wrapper<RuyuandengjiEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}
	
	


}
