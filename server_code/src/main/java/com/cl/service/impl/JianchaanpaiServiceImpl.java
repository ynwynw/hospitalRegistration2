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


import com.cl.dao.JianchaanpaiDao;
import com.cl.entity.JianchaanpaiEntity;
import com.cl.service.JianchaanpaiService;
import com.cl.entity.view.JianchaanpaiView;

@Service("jianchaanpaiService")
public class JianchaanpaiServiceImpl extends ServiceImpl<JianchaanpaiDao, JianchaanpaiEntity> implements JianchaanpaiService {

    	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<JianchaanpaiEntity> page = this.selectPage(
                new Query<JianchaanpaiEntity>(params).getPage(),
                new EntityWrapper<JianchaanpaiEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<JianchaanpaiEntity> wrapper) {
		  Page<JianchaanpaiView> page =new Query<JianchaanpaiView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}
    
	@Override
	public List<JianchaanpaiView> selectListView(Wrapper<JianchaanpaiEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public JianchaanpaiView selectView(Wrapper<JianchaanpaiEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}
	
	


}
