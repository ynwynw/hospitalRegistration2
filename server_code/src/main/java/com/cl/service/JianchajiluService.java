package com.cl.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.cl.utils.PageUtils;
import com.cl.entity.JianchajiluEntity;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.JianchajiluView;


/**
 * 检查记录
 *
 * @author 
 * @email 
 * @date 2026-02-25 16:06:39
 */
public interface JianchajiluService extends IService<JianchajiluEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<JianchajiluView> selectListView(Wrapper<JianchajiluEntity> wrapper);
   	
   	JianchajiluView selectView(@Param("ew") Wrapper<JianchajiluEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<JianchajiluEntity> wrapper);
   	
   
}

