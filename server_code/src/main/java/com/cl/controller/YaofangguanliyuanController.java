package com.cl.controller;

import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.text.ParseException;
import java.util.*;
import java.lang.*;
import java.math.*;
import java.util.stream.Collectors;
import javax.servlet.http.HttpServletRequest;
import java.io.IOException;

import com.cl.entity.TokenEntity;
import com.cl.utils.*;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.cl.annotation.IgnoreAuth;
import com.cl.annotation.SysLog;

import com.cl.entity.YaofangguanliyuanEntity;
import com.cl.entity.view.YaofangguanliyuanView;

import com.cl.service.YaofangguanliyuanService;
import com.cl.service.TokenService;

/**
 * 药房管理员
 * 后端接口
 * @author 
 * @email 
 * @date 2026-02-25 16:06:40
 */
@RestController
@RequestMapping("/yaofangguanliyuan")
public class YaofangguanliyuanController {
    @Autowired
    private YaofangguanliyuanService yaofangguanliyuanService;



	@Autowired
	private TokenService tokenService;

	
	/**
	 * 登录
	 */
	@IgnoreAuth
	@RequestMapping(value = "/login")
	public R login(String username, String password, String captcha, HttpServletRequest request) {
		YaofangguanliyuanEntity u = yaofangguanliyuanService.selectOne(new EntityWrapper<YaofangguanliyuanEntity>().eq("guanlizhanghao", username));
        if(u==null || !u.getMima().equals(password)) {
            return R.error("账号或密码不正确");
        }
    		String token = tokenService.generateToken(u.getId(), username,"yaofangguanliyuan",  "药房管理员" );
		return R.ok().put("token", token);
	}


	
	/**
     * 注册
     */
	@IgnoreAuth
    @RequestMapping("/register")
    public R register(@RequestBody YaofangguanliyuanEntity yaofangguanliyuan){
    	//ValidatorUtils.validateEntity(yaofangguanliyuan);
                            YaofangguanliyuanEntity u = yaofangguanliyuanService.selectOne(new EntityWrapper<YaofangguanliyuanEntity>().eq("guanlizhanghao", yaofangguanliyuan.getGuanlizhanghao()));
                                                                        		if(u!=null) {
			return R.error("注册用户已存在");
		}
		Long uId = new Date().getTime();
		yaofangguanliyuan.setId(uId);
        yaofangguanliyuanService.insert(yaofangguanliyuan);
        return R.ok();
    }

	
	/**
	 * 退出
	 */
	@RequestMapping("/logout")
	public R logout(HttpServletRequest request) {
		request.getSession().invalidate();
		return R.ok("退出成功");
	}
	
	/**
     * 获取用户的session用户信息
     */
    @RequestMapping("/session")
    public R getCurrUser(HttpServletRequest request){
    	Long id = (Long)request.getSession().getAttribute("userId");
        return R.ok().put("data", yaofangguanliyuanService.selectView(new EntityWrapper<YaofangguanliyuanEntity>().eq("id", id)));
    }
    
    /**
     * 密码重置
     */
    @IgnoreAuth
	@RequestMapping(value = "/resetPass")
    public R resetPass(String username, HttpServletRequest request){
    	YaofangguanliyuanEntity u = yaofangguanliyuanService.selectOne(new EntityWrapper<YaofangguanliyuanEntity>().eq("guanlizhanghao", username));
    	if(u==null) {
    		return R.error("账号不存在");
    	}
        u.setMima("123456");
        yaofangguanliyuanService.updateById(u);
        return R.ok("密码已重置为：123456");
    }






    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,YaofangguanliyuanEntity yaofangguanliyuan,
                                                                                                                            HttpServletRequest request){
                                    EntityWrapper<YaofangguanliyuanEntity> ew = new EntityWrapper<YaofangguanliyuanEntity>();
                                                                                                                                                                                        
        
        
        PageUtils page = yaofangguanliyuanService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, yaofangguanliyuan), params), params));
        Map<String, String> deSens = new HashMap<>();
                                                                                                                                        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }







    /**
     * 前端列表
     */
	@IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,YaofangguanliyuanEntity yaofangguanliyuan,
		HttpServletRequest request){
        EntityWrapper<YaofangguanliyuanEntity> ew = new EntityWrapper<YaofangguanliyuanEntity>();

		PageUtils page = yaofangguanliyuanService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, yaofangguanliyuan), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }

	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( YaofangguanliyuanEntity yaofangguanliyuan){
       	EntityWrapper<YaofangguanliyuanEntity> ew = new EntityWrapper<YaofangguanliyuanEntity>();
      	ew.allEq(MPUtil.allEQMapPre( yaofangguanliyuan, MPUtil.camelToSnake("yaofangguanliyuan")));
        return R.ok().put("data", yaofangguanliyuanService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(YaofangguanliyuanEntity yaofangguanliyuan){
        EntityWrapper< YaofangguanliyuanEntity> ew = new EntityWrapper< YaofangguanliyuanEntity>();
 		ew.allEq(MPUtil.allEQMapPre( yaofangguanliyuan, MPUtil.camelToSnake("yaofangguanliyuan")));
		YaofangguanliyuanView yaofangguanliyuanView =  yaofangguanliyuanService.selectView(ew);
		return R.ok("查询药房管理员成功").put("data", yaofangguanliyuanView);
    }
	
    /**
     * 后端详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        YaofangguanliyuanEntity yaofangguanliyuan = yaofangguanliyuanService.selectById(id);
		yaofangguanliyuan = yaofangguanliyuanService.selectView(new EntityWrapper<YaofangguanliyuanEntity>().eq("id", id));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(yaofangguanliyuan,deSens);
        return R.ok().put("data", yaofangguanliyuan);
    }

    /**
     * 前端详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        YaofangguanliyuanEntity yaofangguanliyuan = yaofangguanliyuanService.selectById(id);
		yaofangguanliyuan = yaofangguanliyuanService.selectView(new EntityWrapper<YaofangguanliyuanEntity>().eq("id", id));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(yaofangguanliyuan,deSens);
        return R.ok().put("data", yaofangguanliyuan);
    }
    



    /**
     * 后端保存
     */
    @RequestMapping("/save")
    @SysLog("新增药房管理员")
    public R save(@RequestBody YaofangguanliyuanEntity yaofangguanliyuan, HttpServletRequest request){
        if(yaofangguanliyuanService.selectCount(new EntityWrapper<YaofangguanliyuanEntity>().eq("guanlizhanghao", yaofangguanliyuan.getGuanlizhanghao()))>0) {
            return R.error("管理账号已存在");
        }
    	yaofangguanliyuan.setId(new Date().getTime()+new Double(Math.floor(Math.random()*1000)).longValue());
    	//ValidatorUtils.validateEntity(yaofangguanliyuan);
        YaofangguanliyuanEntity u = yaofangguanliyuanService.selectOne(new EntityWrapper<YaofangguanliyuanEntity>().eq("guanlizhanghao", yaofangguanliyuan.getGuanlizhanghao()));
		if(u!=null) {
			return R.error("用户已存在");
		}
		yaofangguanliyuan.setId(new Date().getTime());
        yaofangguanliyuanService.insert(yaofangguanliyuan);
        return R.ok().put("data",yaofangguanliyuan.getId());
    }
    
    /**
     * 前端保存
     */
    @SysLog("新增药房管理员")
    @RequestMapping("/add")
    public R add(@RequestBody YaofangguanliyuanEntity yaofangguanliyuan, HttpServletRequest request){
        if(yaofangguanliyuanService.selectCount(new EntityWrapper<YaofangguanliyuanEntity>().eq("guanlizhanghao", yaofangguanliyuan.getGuanlizhanghao()))>0) {
            return R.error("管理账号已存在");
        }
    	yaofangguanliyuan.setId(new Date().getTime()+new Double(Math.floor(Math.random()*1000)).longValue());
    	//ValidatorUtils.validateEntity(yaofangguanliyuan);
        YaofangguanliyuanEntity u = yaofangguanliyuanService.selectOne(new EntityWrapper<YaofangguanliyuanEntity>().eq("guanlizhanghao", yaofangguanliyuan.getGuanlizhanghao()));
		if(u!=null) {
			return R.error("用户已存在");
		}
		yaofangguanliyuan.setId(new Date().getTime());
        yaofangguanliyuanService.insert(yaofangguanliyuan);
        return R.ok();
    }


    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    @SysLog("修改药房管理员")
    public R update(@RequestBody YaofangguanliyuanEntity yaofangguanliyuan, HttpServletRequest request){
        //ValidatorUtils.validateEntity(yaofangguanliyuan);
        yaofangguanliyuanService.updateById(yaofangguanliyuan);//全部更新
        if(null!=yaofangguanliyuan.getGuanlizhanghao())
        {
            // 修改token
            TokenEntity tokenEntity = new TokenEntity();
            tokenEntity.setUsername(yaofangguanliyuan.getGuanlizhanghao());
                            tokenEntity.setUsername(yaofangguanliyuan.getGuanlizhanghao());
                        tokenService.update(tokenEntity, new EntityWrapper<TokenEntity>().eq("userid", yaofangguanliyuan.getId()));
        }
        return R.ok();
    }



    

    /**
     * 删除
     */
    @RequestMapping("/delete")
    @SysLog("删除药房管理员")
    public R delete(@RequestBody Long[] ids){
        yaofangguanliyuanService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }

    	








}
