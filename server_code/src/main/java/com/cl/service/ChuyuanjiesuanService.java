package com.cl.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.cl.utils.PageUtils;
import com.cl.entity.ChuyuanjiesuanEntity;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.ChuyuanjiesuanView;


/**
 * 出院结算
 *
 * @author 
 * @email 
 * @date 2026-02-25 16:06:39
 */
public interface ChuyuanjiesuanService extends IService<ChuyuanjiesuanEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<ChuyuanjiesuanView> selectListView(Wrapper<ChuyuanjiesuanEntity> wrapper);
   	
   	ChuyuanjiesuanView selectView(@Param("ew") Wrapper<ChuyuanjiesuanEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<ChuyuanjiesuanEntity> wrapper);
   	
   
    List<Map<String, Object>> selectValue(Map<String, Object> params,Wrapper<ChuyuanjiesuanEntity> wrapper);

    List<Map<String, Object>> selectTimeStatValue(Map<String, Object> params,Wrapper<ChuyuanjiesuanEntity> wrapper);

    List<Map<String, Object>> selectGroup(Map<String, Object> params,Wrapper<ChuyuanjiesuanEntity> wrapper);



}

