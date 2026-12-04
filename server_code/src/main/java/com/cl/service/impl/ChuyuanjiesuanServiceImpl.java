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


import com.cl.dao.ChuyuanjiesuanDao;
import com.cl.entity.ChuyuanjiesuanEntity;
import com.cl.service.ChuyuanjiesuanService;
import com.cl.entity.view.ChuyuanjiesuanView;

@Service("chuyuanjiesuanService")
public class ChuyuanjiesuanServiceImpl extends ServiceImpl<ChuyuanjiesuanDao, ChuyuanjiesuanEntity> implements ChuyuanjiesuanService {

    	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<ChuyuanjiesuanEntity> page = this.selectPage(
                new Query<ChuyuanjiesuanEntity>(params).getPage(),
                new EntityWrapper<ChuyuanjiesuanEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<ChuyuanjiesuanEntity> wrapper) {
		  Page<ChuyuanjiesuanView> page =new Query<ChuyuanjiesuanView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}
    
	@Override
	public List<ChuyuanjiesuanView> selectListView(Wrapper<ChuyuanjiesuanEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public ChuyuanjiesuanView selectView(Wrapper<ChuyuanjiesuanEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}
	
	

    @Override
    public List<Map<String, Object>> selectValue(Map<String, Object> params, Wrapper<ChuyuanjiesuanEntity> wrapper) {
        return baseMapper.selectValue(params, wrapper);
    }

    @Override
    public List<Map<String, Object>> selectTimeStatValue(Map<String, Object> params, Wrapper<ChuyuanjiesuanEntity> wrapper) {
        return baseMapper.selectTimeStatValue(params, wrapper);
    }

    @Override
    public List<Map<String, Object>> selectGroup(Map<String, Object> params, Wrapper<ChuyuanjiesuanEntity> wrapper) {
        return baseMapper.selectGroup(params, wrapper);
    }




}
