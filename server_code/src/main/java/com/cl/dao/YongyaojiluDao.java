package com.cl.dao;

import com.cl.entity.YongyaojiluEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.YongyaojiluView;


/**
 * 用药记录
 * 
 * @author 
 * @email 
 * @date 2026-02-25 16:06:39
 */
public interface YongyaojiluDao extends BaseMapper<YongyaojiluEntity> {
	
	List<YongyaojiluView> selectListView(@Param("ew") Wrapper<YongyaojiluEntity> wrapper);

	List<YongyaojiluView> selectListView(Pagination page,@Param("ew") Wrapper<YongyaojiluEntity> wrapper);
	
	YongyaojiluView selectView(@Param("ew") Wrapper<YongyaojiluEntity> wrapper);


}
