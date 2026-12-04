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


import com.cl.dao.YaofangguanliyuanDao;
import com.cl.entity.YaofangguanliyuanEntity;
import com.cl.service.YaofangguanliyuanService;
import com.cl.entity.view.YaofangguanliyuanView;

@Service("yaofangguanliyuanService")
public class YaofangguanliyuanServiceImpl extends ServiceImpl<YaofangguanliyuanDao, YaofangguanliyuanEntity> implements YaofangguanliyuanService {

    	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<YaofangguanliyuanEntity> page = this.selectPage(
                new Query<YaofangguanliyuanEntity>(params).getPage(),
                new EntityWrapper<YaofangguanliyuanEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<YaofangguanliyuanEntity> wrapper) {
		  Page<YaofangguanliyuanView> page =new Query<YaofangguanliyuanView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}
    
	@Override
	public List<YaofangguanliyuanView> selectListView(Wrapper<YaofangguanliyuanEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public YaofangguanliyuanView selectView(Wrapper<YaofangguanliyuanEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}
	
	


}
