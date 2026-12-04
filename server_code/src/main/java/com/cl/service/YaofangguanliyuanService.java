package com.cl.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.cl.utils.PageUtils;
import com.cl.entity.YaofangguanliyuanEntity;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.YaofangguanliyuanView;


/**
 * 药房管理员
 *
 * @author 
 * @email 
 * @date 2026-02-25 16:06:40
 */
public interface YaofangguanliyuanService extends IService<YaofangguanliyuanEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<YaofangguanliyuanView> selectListView(Wrapper<YaofangguanliyuanEntity> wrapper);
   	
   	YaofangguanliyuanView selectView(@Param("ew") Wrapper<YaofangguanliyuanEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<YaofangguanliyuanEntity> wrapper);
   	
   
}

