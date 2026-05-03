package com.zzyl.nursing.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 入住老人信息DTO
 *
 * @author lingma
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@ApiModel(value = "CheckInElderDto", description = "入住老人信息")
public class CheckInElderDto {

    @ApiModelProperty("姓名")
    private String name;

    @ApiModelProperty("头像")
    private String image;

    @ApiModelProperty("身份证号")
    private String idCardNo;

    @ApiModelProperty("性别（0:女 1:男）")
    private Integer sex;

    @ApiModelProperty("年龄")
    private String age;

    @ApiModelProperty("手机号")
    private String phone;

    @ApiModelProperty("生日")
    private String birthday;

    @ApiModelProperty("地址")
    private String address;

    @ApiModelProperty("身份证国徽面图片")
    private String idCardNationalEmblemImg;

    @ApiModelProperty("身份证人像面图片")
    private String idCardPortraitImg;
}