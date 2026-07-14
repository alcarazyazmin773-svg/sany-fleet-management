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
 * 驾驶行为监控实体类
 * 采集车载设备上报的实时行车数据，用于安全分析与绩效考核
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "driving_behavior")
public class DrivingBehavior {

    /** 自增主键 */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long behaviorId;

    /** 关联的驾驶员自增 ID（对应 driver_profile 表的 driver_id） */
    @Column(nullable = false)
    private Long driverId;

    /** 纬度（如 28.2282） */
    @Column(nullable = false)
    private Double latitude;

    /** 经度（如 112.9388） */
    @Column(nullable = false)
    private Double longitude;

    /** 当前车速（km/h） */
    @Column(nullable = false)
    private Double speed;

    /** 急刹车次数 */
    @Column(nullable = false)
    private Integer harshBrakingCount;

    /** 疲劳驾驶分钟数 */
    @Column(nullable = false)
    private Integer fatigueDrivingMinutes;

    /** 记录时间 */
    @Column(nullable = false)
    private LocalDateTime recordTime;

}
