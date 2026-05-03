package com.zzyl.nursing.service;

import java.util.List;

import com.zzyl.common.core.page.TableDataInfo;
import com.zzyl.nursing.domain.DeviceData;
import com.baomidou.mybatisplus.extension.service.IService;
import com.zzyl.nursing.domain.IotMsgNotifyData;
import com.zzyl.nursing.dto.DeviceDataPageReqDto;

/**
 * 设备上报数据Service接口
 * 
 * @author alexis
 * @date 2026-01-30
 */
public interface IDeviceDataService extends IService<DeviceData>
{
    /**
     * 查询设备上报数据
     * 
     * @param id 设备上报数据主键
     * @return 设备上报数据
     */
    public DeviceData selectDeviceDataById(Long id);

    /**
     * 查询设备上报数据列表
     * 
     * @param deviceDataPageReqDto 设备上报数据
     * @return 设备上报数据集合
     */
    public TableDataInfo selectDeviceDataList(DeviceDataPageReqDto deviceDataPageReqDto);

    /**
     * 新增设备上报数据
     * 
     * @param deviceData 设备上报数据
     * @return 结果
     */
    public int insertDeviceData(DeviceData deviceData);

    /**
     * 修改设备上报数据
     * 
     * @param deviceData 设备上报数据
     * @return 结果
     */
    public int updateDeviceData(DeviceData deviceData);

    /**
     * 批量删除设备上报数据
     * 
     * @param ids 需要删除的设备上报数据主键集合
     * @return 结果
     */
    public int deleteDeviceDataByIds(Long[] ids);

    /**
     * 删除设备上报数据信息
     * 
     * @param id 设备上报数据主键
     * @return 结果
     */
    public int deleteDeviceDataById(Long id);

    void batchInsertDeviceData(IotMsgNotifyData iotMsgNotifyData);

}
