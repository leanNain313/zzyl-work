package com.zzyl.nursing.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 老人家庭成员信息DTO
 *
 * @author lingma
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@ApiModel(value = "ElderFamilyDto", description = "老人家庭成员信息")
public class ElderFamilyDto {

    @ApiModelProperty("姓名")
    private String name;

    @ApiModelProperty("联系电话")
    private String phone;

    @ApiModelProperty("关系（1:配偶 2:子女 3:亲属 4:朋友）")
    private String kinship;
}