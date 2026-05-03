package com.zzyl.nursing.controller.member;

import java.util.List;
import javax.servlet.http.HttpServletResponse;

import com.zzyl.common.core.domain.R;
import com.zzyl.nursing.domain.Reservation;
import com.zzyl.nursing.dto.UserLoginRequestDto;
import com.zzyl.nursing.service.IReservationService;
import com.zzyl.nursing.vo.LoginVo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.zzyl.common.annotation.Log;
import com.zzyl.common.core.controller.BaseController;
import com.zzyl.common.core.domain.AjaxResult;
import com.zzyl.common.enums.BusinessType;
import com.zzyl.nursing.domain.FamilyMember;
import com.zzyl.nursing.service.IFamilyMemberService;
import com.zzyl.common.utils.poi.ExcelUtil;
import com.zzyl.common.core.page.TableDataInfo;

/**
 * 老人家属Controller
 * 
 * @author alexis
 * @date 2026-01-27
 */
@Api("老人家属管理")
@RestController
@RequestMapping("/member/user")
public class FamilyMemberController extends BaseController
{
    @Autowired
    private IFamilyMemberService familyMemberService;

    @Autowired
    private IReservationService reservationService;

    @ApiOperation("我的预约")
    @GetMapping("/my")
    public R<List<Reservation>> myReservation() {
        return R.ok(reservationService.myReservation());
    }

    /**
     * 查询老人家属列表
     */
    @ApiOperation("查询老人家属列表")
    @GetMapping("/list")
    public TableDataInfo<List<FamilyMember>> list(@ApiParam("查询条件对象") FamilyMember familyMember)
    {
        startPage();
        List<FamilyMember> list = familyMemberService.selectFamilyMemberList(familyMember);
        return getDataTable(list);
    }

    /**
     * 导出老人家属列表
     */
    @ApiOperation("导出老人家属列表")
    @PostMapping("/export")
    public void export(@ApiParam("导出的查询条件") HttpServletResponse response, FamilyMember familyMember)
    {
        List<FamilyMember> list = familyMemberService.selectFamilyMemberList(familyMember);
        ExcelUtil<FamilyMember> util = new ExcelUtil<FamilyMember>(FamilyMember.class);
        util.exportExcel(response, list, "老人家属数据");
    }

    /**
     * 获取老人家属详细信息
     */
    @ApiOperation("获取老人家属详细信息")
    @GetMapping(value = "/{id}")
    public R<FamilyMember> getInfo(@PathVariable("id") @ApiParam("老人家属ID") Long id)
    {
        return R.ok(familyMemberService.selectFamilyMemberById(id));
    }

    /**
     * 新增老人家属
     */
    @ApiOperation("新增老人家属")
    @PostMapping
    public AjaxResult add(@RequestBody @ApiParam("新增的老人家属对象") FamilyMember familyMember)
    {
        return toAjax(familyMemberService.insertFamilyMember(familyMember));
    }

    /**
     * 修改老人家属
     */
    @ApiOperation("修改老人家属")
    @PutMapping
    public AjaxResult edit(@RequestBody @ApiParam("修改的老人家属对象") FamilyMember familyMember)
    {
        return toAjax(familyMemberService.updateFamilyMember(familyMember));
    }

    /**
     * 删除老人家属
     */
    @ApiOperation("删除老人家属")
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable @ApiParam("要删除的老人家属ID") Long[] ids)
    {
        return toAjax(familyMemberService.deleteFamilyMemberByIds(ids));
    }

    @PostMapping("/login")
    @ApiOperation("小程序登录")
    public AjaxResult login(@RequestBody UserLoginRequestDto userLoginRequestDto) {
        LoginVo loginVo = familyMemberService.login(userLoginRequestDto);
        return success(loginVo);
    }
}
