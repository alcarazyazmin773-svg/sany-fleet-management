package com.sany.fleet.service.impl;

import com.sany.fleet.entity.DrivingBehavior;
import com.sany.fleet.service.DrivingBehaviorRepository;
import com.sany.fleet.service.DrivingBehaviorService;
import jakarta.annotation.PostConstruct;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 驾驶行为监控服务实现类
 */
@Service
public class DrivingBehaviorServiceImpl implements DrivingBehaviorService {

    private static final Logger log = LoggerFactory.getLogger(DrivingBehaviorServiceImpl.class);

    private final DrivingBehaviorRepository behaviorRepository;

    public DrivingBehaviorServiceImpl(DrivingBehaviorRepository behaviorRepository) {
        this.behaviorRepository = behaviorRepository;
    }

    /**
     * 系统初始化：为 driverId=1（张师傅）插入两条模拟行车数据
     */
    @PostConstruct
    public void initSeedData() {
        if (behaviorRepository.count() > 0) {
            log.info("驾驶行为表中已有 {} 条记录，跳过初始化", behaviorRepository.count());
            return;
        }

        // ====== 模拟记录 1：正常行驶 ======
        DrivingBehavior normal = new DrivingBehavior();
        normal.setDriverId(1L);                                // 张师傅
        normal.setLatitude(28.2282);                           // 长沙市中心纬度
        normal.setLongitude(112.9388);                         // 长沙市中心经度
        normal.setSpeed(55.0);                                 // 车速 55 km/h（正常）
        normal.setHarshBrakingCount(0);                        // 无急刹车
        normal.setFatigueDrivingMinutes(0);                    // 无疲劳驾驶
        normal.setRecordTime(LocalDateTime.of(2026, 7, 14, 8, 30, 0));

        // ====== 模拟记录 2：超速 + 急刹车 ======
        DrivingBehavior dangerous = new DrivingBehavior();
        dangerous.setDriverId(1L);                             // 张师傅
        dangerous.setLatitude(28.2350);
        dangerous.setLongitude(112.9500);
        dangerous.setSpeed(95.0);                              // 车速 95 km/h（超速）
        dangerous.setHarshBrakingCount(2);                     // 2 次急刹车
        dangerous.setFatigueDrivingMinutes(15);                // 疲劳驾驶 15 分钟
        dangerous.setRecordTime(LocalDateTime.of(2026, 7, 14, 14, 15, 0));

        behaviorRepository.save(normal);
        behaviorRepository.save(dangerous);

        log.info("驾驶行为种子数据初始化完成：为 driverId=1（张师傅）插入了 2 条模拟记录");
    }

    // ==================== 业务方法 ====================

    @Override
    public DrivingBehavior saveBehavior(DrivingBehavior behavior) {
        // 如果上报时没有填记录时间，自动补上当前时间
        if (behavior.getRecordTime() == null) {
            behavior.setRecordTime(LocalDateTime.now());
        }
        DrivingBehavior saved = behaviorRepository.save(behavior);
        log.info("驾驶行为数据上报成功：behaviorId={}, driverId={}, 速度={} km/h",
                saved.getBehaviorId(), saved.getDriverId(), saved.getSpeed());
        return saved;
    }

    @Override
    public List<DrivingBehavior> getBehaviorsByDriverId(Long driverId) {
        List<DrivingBehavior> list = behaviorRepository.findByDriverId(driverId);
        log.info("查询 driverId={} 的行车记录，共 {} 条", driverId, list.size());
        return list;
    }

}
