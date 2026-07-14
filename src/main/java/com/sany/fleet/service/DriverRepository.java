package com.sany.fleet.service;

import com.sany.fleet.entity.DriverProfile;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * 驾驶员档案数据访问层
 * 继承 JpaRepository，自动获得 CRUD 能力
 */
@Repository
public interface DriverRepository extends JpaRepository<DriverProfile, Long> {

    /**
     * 根据工号查询驾驶员档案
     *
     * @param id 工号
     * @return 驾驶员档案
     */
    Optional<DriverProfile> findById(String id);

}
