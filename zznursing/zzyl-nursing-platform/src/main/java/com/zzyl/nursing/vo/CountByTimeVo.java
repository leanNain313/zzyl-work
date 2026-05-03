package com.zzyl.nursing.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel("预约次数")
public class CountByTimeVo {

    @ApiModelProperty("时间")
    private String time;

    @ApiModelProperty("预约次数")
    private Long count;

}
