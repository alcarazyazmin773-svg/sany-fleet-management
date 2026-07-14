package com.sany.fleet.service.impl;

import com.sany.fleet.entity.DriverProfile;
import com.sany.fleet.service.DriverRepository;
import com.sany.fleet.service.DriverService;
import jakarta.annotation.PostConstruct;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

/**
 * 驾驶员服务实现类
 * 通过 JPA Repository 操作数据库，首次启动自动初始化测试数据
 */
@Service
public class DriverServiceImpl implements DriverService {

    private static final Logger log = LoggerFactory.getLogger(DriverServiceImpl.class);

    private final DriverRepository driverRepository;

    public DriverServiceImpl(DriverRepository driverRepository) {
        this.driverRepository = driverRepository;
    }

    // ==================== 启动初始化种子数据 ====================

    /**
     * 应用启动后自动执行：如果数据库中没有记录，则自动插入工号 1001 的测试数据
     */
    @PostConstruct
    public void initSeedData() {
        if (driverRepository.count() == 0) {
            DriverProfile seed = new DriverProfile();
            seed.setId("1001");
            seed.setName("张师傅(三一重卡)");
            seed.setPhone("13888888888");
            seed.setLicenseNo("CQ888888888888");
            seed.setQualificationNo("ZY2024SANY001");
            seed.setMedicalCertificate("已通过 — 2026-06-15 体检合格");
            seed.setCleanRecordCertificate("已开具 — 近三年无重大交通事故");
            seed.setResidencyCertificate("已提交 — 长沙市经济技术开发区三一工业城");
            seed.setBackgroundCheckResult("通过 — 无违法犯罪记录，信用良好");
            seed.setCreateTime(LocalDateTime.of(2024, 1, 15, 9, 30, 0));

            driverRepository.save(seed);
            log.info("初始化测试数据完成：工号 1001 张师傅(三一重卡) 已入库");
        } else {
            log.info("数据库中已有 {} 条驾驶员记录，跳过初始化", driverRepository.count());
        }
    }

    // ==================== 业务方法 ====================

    @Override
    public DriverProfile getDriverById(String id) {
        return driverRepository.findById(id).orElse(null);
    }

    @Override
    public DriverProfile createDriver(DriverProfile driver) {
        // 如果前端没有传创建时间，自动补上当前时间
        if (driver.getCreateTime() == null) {
            driver.setCreateTime(LocalDateTime.now());
        }
        DriverProfile saved = driverRepository.save(driver);
        log.info("新增驾驶员成功：driverId={}, 工号={}, 姓名={}", saved.getDriverId(), saved.getId(), saved.getName());
        return saved;
    }

    @Override
    public List<DriverProfile> getAllDrivers() {
        return driverRepository.findAll();
    }

    @Override
    public DriverProfile getDriverByDriverId(Long driverId) {
        return driverRepository.findById(driverId).orElse(null);
    }

    @Override
    public DriverProfile updateDriver(Long driverId, DriverProfile newData) {
        Optional<DriverProfile> optional = driverRepository.findById(driverId);
        if (optional.isEmpty()) {
            log.warn("更新失败：driverId={} 不存在", driverId);
            return null;
        }

        DriverProfile existing = optional.get();

        // 只更新允许修改的字段（工号 id 和 driverId 主键不允许修改）
        if (newData.getName() != null) {
            existing.setName(newData.getName());
        }
        if (newData.getPhone() != null) {
            existing.setPhone(newData.getPhone());
        }
        if (newData.getLicenseNo() != null) {
            existing.setLicenseNo(newData.getLicenseNo());
        }
        if (newData.getQualificationNo() != null) {
            existing.setQualificationNo(newData.getQualificationNo());
        }
        if (newData.getMedicalCertificate() != null) {
            existing.setMedicalCertificate(newData.getMedicalCertificate());
        }
        if (newData.getCleanRecordCertificate() != null) {
            existing.setCleanRecordCertificate(newData.getCleanRecordCertificate());
        }
        if (newData.getResidencyCertificate() != null) {
            existing.setResidencyCertificate(newData.getResidencyCertificate());
        }
        if (newData.getBackgroundCheckResult() != null) {
            existing.setBackgroundCheckResult(newData.getBackgroundCheckResult());
        }

        DriverProfile updated = driverRepository.save(existing);
        log.info("更新驾驶员成功：driverId={}, 工号={}", updated.getDriverId(), updated.getId());
        return updated;
    }

    @Override
    public boolean deleteDriver(Long driverId) {
        if (!driverRepository.existsById(driverId)) {
            log.warn("删除失败：driverId={} 不存在", driverId);
            return false;
        }
        driverRepository.deleteById(driverId);
        log.info("删除驾驶员成功：driverId={}", driverId);
        return true;
    }

}
