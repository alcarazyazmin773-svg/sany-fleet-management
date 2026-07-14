package com.sany.fleet.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * 驾驶员档案 JPA 实体类
 * 映射到数据库 driver_profile 表
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "driver_profile")
public class DriverProfile {

    /** 数据库主键（自增） */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long driverId;

    /** 工号 */
    @Column(unique = true, nullable = false, length = 32)
    private String id;

    /** 姓名 */
    @Column(nullable = false, length = 64)
    private String name;

    /** 电话 */
    @Column(length = 20)
    private String phone;

    /** 驾驶证号 */
    @Column(length = 64)
    private String licenseNo;

    /** 从业资格证号 */
    @Column(length = 64)
    private String qualificationNo;

    /** 体检证明状态 */
    @Column(length = 128)
    private String medicalCertificate;

    /** 无事故证明状态 */
    @Column(length = 128)
    private String cleanRecordCertificate;

    /** 居住证明 */
    @Column(length = 128)
    private String residencyCertificate;

    /** 背景调查结果 */
    @Column(length = 128)
    private String backgroundCheckResult;

    /** 创建时间 */
    @Column(nullable = false)
    private LocalDateTime createTime;

}
