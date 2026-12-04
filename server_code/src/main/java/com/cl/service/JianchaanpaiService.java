package com.cl.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.cl.utils.PageUtils;
import com.cl.entity.JianchaanpaiEntity;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.JianchaanpaiView;


/**
 * 检查安排
 *
 * @author 
 * @email 
 * @date 2026-02-25 16:06:39
 */
public interface JianchaanpaiService extends IService<JianchaanpaiEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<JianchaanpaiView> selectListView(Wrapper<JianchaanpaiEntity> wrapper);
   	
   	JianchaanpaiView selectView(@Param("ew") Wrapper<JianchaanpaiEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<JianchaanpaiEntity> wrapper);
   	
   
}

