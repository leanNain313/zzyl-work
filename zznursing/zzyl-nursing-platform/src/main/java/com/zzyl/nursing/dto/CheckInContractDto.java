package com.zzyl.nursing.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.fasterxml.jackson.annotation.JsonFormat;

import java.time.LocalDateTime;

/**
 * 入住合同信息DTO
 *
 * @author lingma
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@ApiModel(value = "CheckInContractDto", description = "入住合同信息")
public class CheckInContractDto {

    @ApiModelProperty("合同名称")
    private String contractName;

    @ApiModelProperty("第三方联系人姓名")
    private String thirdPartyName;

    @ApiModelProperty("第三方联系人电话")
    private String thirdPartyPhone;

    @ApiModelProperty("协议路径")
    private String agreementPath;

    @ApiModelProperty("签约日期")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime signDate;
}