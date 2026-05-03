package com.zzyl.nursing.controller.member;

import com.zzyl.common.annotation.Log;
import com.zzyl.common.core.domain.AjaxResult;
import com.zzyl.common.core.page.TableDataInfo;
import com.zzyl.common.enums.BusinessType;
import com.zzyl.nursing.domain.NursingProject;
import com.zzyl.nursing.dto.NursingProjectPageDto;
import com.zzyl.nursing.service.INursingProjectService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@Tag(name = "护理项目信息")
@RequestMapping("/member/orders")
public class MemberNursingProjectController {

    @Autowired
    private INursingProjectService nursingProjectService;

    @GetMapping("/project/page")
    @ApiOperation("分页查询护理项目")
    public TableDataInfo<NursingProject> page(NursingProjectPageDto nursingProjectPageDto){
        return nursingProjectService.getPage(nursingProjectPageDto);
    }

    @GetMapping("/project/{id}")
    @ApiOperation("根据id查询护理项目")
    public NursingProject getById(@PathVariable Long id){
        return nursingProjectService.selectNursingProjectById(id);
    }

}
