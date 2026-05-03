package com.zzyl.nursing.service.impl;

import java.util.Arrays;
import java.util.List;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.zzyl.common.core.page.TableDataInfo;
import com.zzyl.common.utils.DateUtils;
import com.zzyl.nursing.dto.NursingProjectPageDto;
import com.zzyl.nursing.vo.NursingProjectVo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;
import com.zzyl.nursing.mapper.NursingProjectMapper;
import com.zzyl.nursing.domain.NursingProject;
import com.zzyl.nursing.service.INursingProjectService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

import static com.zzyl.common.constant.CacheConstants.NURSING_PROJECT_CACHE_KEY;

/**
 * 护理项目Service业务层处理
 * 
 * @author alexis
 * @date 2025-06-02
 */
@Service
public class NursingProjectServiceImpl extends ServiceImpl<NursingProjectMapper, NursingProject> implements INursingProjectService
{
    @Autowired
    private NursingProjectMapper nursingProjectMapper;

    @Autowired
    private RedisTemplate<Object, Object> redisTemplate;

    /**
     * 查询护理项目
     * 
     * @param id 护理项目主键
     * @return 护理项目
     */
    @Override
    public NursingProject selectNursingProjectById(Long id)
    {
        return getById(id);
    }

    /**
     * 查询护理项目列表
     * 
     * @param nursingProject 护理项目
     * @return 护理项目
     */
    @Override
    public List<NursingProject> selectNursingProjectList(NursingProject nursingProject)
    {
        return nursingProjectMapper.selectNursingProjectList(nursingProject);
    }

    /**
     * 新增护理项目
     * 
     * @param nursingProject 护理项目
     * @return 结果
     */
    @Override
    public int insertNursingProject(NursingProject nursingProject)
    {
        redisTemplate.delete(NURSING_PROJECT_CACHE_KEY);
        return save(nursingProject) ? 1 : 0;
    }

    /**
     * 修改护理项目
     * 
     * @param nursingProject 护理项目
     * @return 结果
     */
    @Override
    public int updateNursingProject(NursingProject nursingProject)
    {
        redisTemplate.delete(NURSING_PROJECT_CACHE_KEY);
        return updateById(nursingProject) ? 1 : 0;
    }

    /**
     * 批量删除护理项目
     * 
     * @param ids 需要删除的护理项目主键
     * @return 结果
     */
    @Override
    public int deleteNursingProjectByIds(Long[] ids)
    {
        redisTemplate.delete(NURSING_PROJECT_CACHE_KEY);
        return removeByIds(Arrays.asList(ids)) ? 1 : 0;
    }

    /**
     * 删除护理项目信息
     * 
     * @param id 护理项目主键
     * @return 结果
     */
    @Override
    public int deleteNursingProjectById(Long id)
    {
        redisTemplate.delete(NURSING_PROJECT_CACHE_KEY);
        return removeById(id) ? 1 : 0;
    }

    /**
     * 查询所有护理项目
     *
     * @return 护理项目列表
     */
    @Override
    public List<NursingProjectVo> getAll() {
        // 先查询缓存
        List<NursingProjectVo> nursingProjects = (List<NursingProjectVo>) redisTemplate.opsForValue().get(NURSING_PROJECT_CACHE_KEY);
        if(CollUtil.isNotEmpty(nursingProjects)) {
            return nursingProjects;
        }
        // 缓存不存在， 查询数据库
        nursingProjects = nursingProjectMapper.getAll();
        // 添加缓存
        redisTemplate.opsForValue().set(NURSING_PROJECT_CACHE_KEY, nursingProjects);
        return nursingProjects;
    }

    @Override
    public TableDataInfo<NursingProject> getPage(NursingProjectPageDto nursingProjectPageDto) {
        Page<NursingProject> page = new Page<>(Long.parseLong(nursingProjectPageDto.getPageNum()), Long.parseLong(nursingProjectPageDto.getPageSize()));
        Page<NursingProject> list = lambdaQuery()
                .eq(nursingProjectPageDto.getStatus() != null, NursingProject::getStatus, nursingProjectPageDto.getStatus())
                .like(StrUtil.isNotEmpty(nursingProjectPageDto.getName()), NursingProject::getName, nursingProjectPageDto.getName())
                .page(page);
        TableDataInfo<NursingProject> tableDataInfo = new TableDataInfo<>();
        tableDataInfo.setCode(200);
        tableDataInfo.setMsg("查询成功");
        tableDataInfo.setRows(list.getRecords());
        tableDataInfo.setTotal(list.getTotal());
        return tableDataInfo;
    }
}
