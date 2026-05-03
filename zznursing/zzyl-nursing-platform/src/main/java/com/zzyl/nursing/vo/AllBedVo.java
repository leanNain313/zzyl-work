package com.zzyl.nursing.vo;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import org.apache.xmlbeans.impl.xb.xsdschema.All;

import java.util.List;

@Data
@ApiModel("所有床位vo")
public class AllBedVo {

    @ApiModelProperty("值")
    private String value;

    @ApiModelProperty("标签")
    private String label;

    @ApiModelProperty("床位状态")
    private List<AllBedVo> children;

}
