package com.cl.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.cl.utils.PageUtils;
import com.cl.entity.YongyaojiluEntity;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.YongyaojiluView;


/**
 * 用药记录
 *
 * @author 
 * @email 
 * @date 2026-02-25 16:06:39
 */
public interface YongyaojiluService extends IService<YongyaojiluEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<YongyaojiluView> selectListView(Wrapper<YongyaojiluEntity> wrapper);
   	
   	YongyaojiluView selectView(@Param("ew") Wrapper<YongyaojiluEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<YongyaojiluEntity> wrapper);
   	
   
}

