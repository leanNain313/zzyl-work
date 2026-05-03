package com.zzyl.nursing.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.fasterxml.jackson.annotation.JsonFormat;

/**
 * 入住配置信息DTO
 *
 * @author lingma
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@ApiModel(value = "CheckInConfigDto", description = "入住配置信息")
public class CheckInConfigDto {

    @ApiModelProperty("床位ID")
    private Long bedId;

    @ApiModelProperty("楼层ID")
    private Long floorId;

    @ApiModelProperty("房间ID")
    private Long roomId;

    @ApiModelProperty("护理等级ID")
    private Long nursingLevelId;

    @ApiModelProperty("床位编号")
    private String code;

    @ApiModelProperty("楼层名称")
    private String floorName;

    @ApiModelProperty("护理等级名称")
    private String nursingLevelName;

    @ApiModelProperty("押金（元）")
    private BigDecimal deposit;

    @ApiModelProperty("护理费（元/月）")
    private BigDecimal nursingFee;

    @ApiModelProperty("床位费（元/月）")
    private BigDecimal bedFee;

    @ApiModelProperty("其他费用（元/月）")
    private BigDecimal otherFees;

    @ApiModelProperty("医保支付（元/月）")
    private BigDecimal insurancePayment;

    @ApiModelProperty("政府补贴（元/月）")
    private BigDecimal governmentSubsidy;

    @ApiModelProperty("费用开始时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime feeStartDate;

    @ApiModelProperty("费用结束时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime feeEndDate;

    @ApiModelProperty("开始时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime startDate;

    @ApiModelProperty("结束时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime endDate;
}