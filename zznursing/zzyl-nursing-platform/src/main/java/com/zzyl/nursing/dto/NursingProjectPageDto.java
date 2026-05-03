package com.zzyl.nursing.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@ApiModel(value = "护理项目分页参数")
@Data
public class NursingProjectPageDto {

    @ApiModelProperty(value = "项目名称")
    private String name;

    @ApiModelProperty(value = "页码")
    private String pageNum;

    @ApiModelProperty(value = "分页大小")
    private String pageSize;

    @ApiModelProperty(value = "项目状态，0：正常，1：禁用")
    private String status;
}
