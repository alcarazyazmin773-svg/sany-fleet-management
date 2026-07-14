package com.sany.fleet.controller;

import com.sany.fleet.entity.DriverProfile;
import com.sany.fleet.service.DriverService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * 驾驶员管理控制器
 * 对外暴露驾驶员相关的 RESTful API
 */
@RestController
@RequestMapping("/api/driver")
public class DriverController {

    private final DriverService driverService;

    public DriverController(DriverService driverService) {
        this.driverService = driverService;
    }

    // ==================== 测试接口（保留） ====================

    /**
     * 测试接口：获取工号 1001 的驾驶员完整档案
     * GET /api/driver/test
     */
    @GetMapping("/test")
    public DriverProfile getTestDriver() {
        return driverService.getDriverById("1001");
    }

    // ==================== 标准 CRUD 接口 ====================

    /**
     * 【新增】创建驾驶员档案
     * 请求方式：POST /api/driver
     * 请求体：JSON 格式的驾驶员信息
     */
    @PostMapping
    public DriverProfile createDriver(@RequestBody DriverProfile driver) {
        return driverService.createDriver(driver);
    }

    /**
     * 【列表】查询所有驾驶员
     * 请求方式：GET /api/driver
     */
    @GetMapping
    public List<DriverProfile> getAllDrivers() {
        return driverService.getAllDrivers();
    }

    /**
     * 【单查】根据数据库主键 driverId 查询单个驾驶员
     * 请求方式：GET /api/driver/{driverId}
     */
    @GetMapping("/{driverId}")
    public ResponseEntity<DriverProfile> getDriverById(@PathVariable Long driverId) {
        DriverProfile driver = driverService.getDriverByDriverId(driverId);
        if (driver == null) {
            return ResponseEntity.notFound().build();   // 404
        }
        return ResponseEntity.ok(driver);               // 200
    }

    /**
     * 【修改】根据数据库主键 driverId 更新驾驶员信息
     * 请求方式：PUT /api/driver/{driverId}
     * 请求体：JSON 格式的要修改的字段
     */
    @PutMapping("/{driverId}")
    public ResponseEntity<DriverProfile> updateDriver(@PathVariable Long driverId,
                                                       @RequestBody DriverProfile newData) {
        DriverProfile updated = driverService.updateDriver(driverId, newData);
        if (updated == null) {
            return ResponseEntity.notFound().build();   // 404
        }
        return ResponseEntity.ok(updated);              // 200
    }

    /**
     * 【删除】根据数据库主键 driverId 删除驾驶员
     * 请求方式：DELETE /api/driver/{driverId}
     */
    @DeleteMapping("/{driverId}")
    public ResponseEntity<String> deleteDriver(@PathVariable Long driverId) {
        boolean deleted = driverService.deleteDriver(driverId);
        if (!deleted) {
            return ResponseEntity.notFound().build();   // 404
        }
        return ResponseEntity.ok("删除成功：driverId=" + driverId);  // 200
    }

}
