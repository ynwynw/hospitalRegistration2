package com.cl.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.cl.utils.PageUtils;
import com.cl.entity.RuyuandengjiEntity;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.RuyuandengjiView;


/**
 * 入院登记
 *
 * @author 
 * @email 
 * @date 2026-02-25 16:06:39
 */
public interface RuyuandengjiService extends IService<RuyuandengjiEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<RuyuandengjiView> selectListView(Wrapper<RuyuandengjiEntity> wrapper);
   	
   	RuyuandengjiView selectView(@Param("ew") Wrapper<RuyuandengjiEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<RuyuandengjiEntity> wrapper);
   	
   
}

