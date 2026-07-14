package com.sany.fleet.service;

import com.sany.fleet.entity.DriverProfile;

import java.util.List;

/**
 * 驾驶员服务接口
 */
public interface DriverService {

    /**
     * 根据工号（业务编号）获取驾驶员档案
     *
     * @param id 工号
     * @return 驾驶员档案数据
     */
    DriverProfile getDriverById(String id);

    // ==================== 标准 CRUD 方法 ====================

    /**
     * 新增驾驶员
     *
     * @param driver 前端传入的驾驶员 JSON 对象
     * @return 保存到数据库后的驾驶员对象（含自增主键 driverId）
     */
    DriverProfile createDriver(DriverProfile driver);

    /**
     * 查询所有驾驶员
     *
     * @return 驾驶员列表
     */
    List<DriverProfile> getAllDrivers();

    /**
     * 根据数据库主键 driverId 查询单个驾驶员
     *
     * @param driverId 数据库主键 ID
     * @return 驾驶员档案，找不到返回 null
     */
    DriverProfile getDriverByDriverId(Long driverId);

    /**
     * 修改驾驶员信息
     *
     * @param driverId  数据库主键 ID
     * @param newData   需要更新的字段数据
     * @return 更新后的驾驶员对象，找不到返回 null
     */
    DriverProfile updateDriver(Long driverId, DriverProfile newData);

    /**
     * 删除驾驶员
     *
     * @param driverId 数据库主键 ID
     * @return true=删除成功，false=找不到该驾驶员
     */
    boolean deleteDriver(Long driverId);

}
