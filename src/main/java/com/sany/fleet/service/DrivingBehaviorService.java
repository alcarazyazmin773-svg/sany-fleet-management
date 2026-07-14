package com.sany.fleet.service;

import com.sany.fleet.entity.DrivingBehavior;

import java.util.List;

/**
 * 驾驶行为监控服务接口
 */
public interface DrivingBehaviorService {

    /**
     * 保存 / 上报一条驾驶行为数据
     *
     * @param behavior 车载设备发来的行车数据
     * @return 保存后的记录（含自增主键 behaviorId）
     */
    DrivingBehavior saveBehavior(DrivingBehavior behavior);

    /**
     * 查询某个驾驶员的所有行车监控记录
     *
     * @param driverId 驾驶员自增 ID
     * @return 行车记录列表
     */
    List<DrivingBehavior> getBehaviorsByDriverId(Long driverId);

}
