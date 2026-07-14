package com.sany.fleet.controller;

import com.sany.fleet.entity.DrivingBehavior;
import com.sany.fleet.service.DrivingBehaviorService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * 驾驶行为监控控制器
 * 接收车载设备上报的实时行车数据，提供行车记录查询
 */
@RestController
@RequestMapping("/api/behavior")
public class DrivingBehaviorController {

    private final DrivingBehaviorService behaviorService;

    public DrivingBehaviorController(DrivingBehaviorService behaviorService) {
        this.behaviorService = behaviorService;
    }

    /**
     * 【上报数据】车载设备实时上报行车数据
     * 请求方式：POST /api/behavior
     * 请求体：JSON 格式的驾驶行为数据
     *
     * 示例请求体：
     * {
     *   "driverId": 1,
     *   "latitude": 28.2282,
     *   "longitude": 112.9388,
     *   "speed": 85.0,
     *   "harshBrakingCount": 1,
     *   "fatigueDrivingMinutes": 10
     * }
     */
    @PostMapping
    public DrivingBehavior reportBehavior(@RequestBody DrivingBehavior behavior) {
        return behaviorService.saveBehavior(behavior);
    }

    /**
     * 【查询记录】根据驾驶员 ID 查询其所有行车轨迹与违章记录
     * 请求方式：GET /api/behavior/{driverId}
     *
     * 示例：GET /api/behavior/1  查询张师傅的所有行车记录
     */
    @GetMapping("/{driverId}")
    public ResponseEntity<List<DrivingBehavior>> getBehaviorsByDriver(@PathVariable Long driverId) {
        List<DrivingBehavior> list = behaviorService.getBehaviorsByDriverId(driverId);
        if (list.isEmpty()) {
            return ResponseEntity.noContent().build();   // 204：该司机暂无行车记录
        }
        return ResponseEntity.ok(list);                  // 200
    }

}
