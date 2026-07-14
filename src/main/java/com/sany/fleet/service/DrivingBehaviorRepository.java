package com.sany.fleet.service;

import com.sany.fleet.entity.DrivingBehavior;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * 驾驶行为数据访问层
 * 继承 JpaRepository，自动获得 CRUD 能力
 */
@Repository
public interface DrivingBehaviorRepository extends JpaRepository<DrivingBehavior, Long> {

    /**
     * 根据驾驶员 ID 查询其所有行车监控记录
     *
     * @param driverId 驾驶员自增 ID
     * @return 该驾驶员的所有行车记录
     */
    List<DrivingBehavior> findByDriverId(Long driverId);

}
