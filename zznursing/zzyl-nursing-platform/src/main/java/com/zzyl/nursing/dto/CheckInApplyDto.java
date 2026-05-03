package com.zzyl.nursing.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * 入住完整数据传输对象
 *
 * @author lingma
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@ApiModel(value = "CheckInDataDto", description = "入住完整数据传输对象")
public class CheckInApplyDto {

    @ApiModelProperty("入住老人信息")
    private CheckInElderDto checkInElderDto;

    @ApiModelProperty("老人家庭成员列表")
    private List<ElderFamilyDto> elderFamilyDtoList;

    @ApiModelProperty("入住配置信息")
    private CheckInConfigDto checkInConfigDto;

    @ApiModelProperty("入住合同信息")
    private CheckInContractDto checkInContractDto;
}