package com.pzhu.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class InventoryInfo {
    private Long basesiteId;   // 基地ID
    private String toolname;   // 工具名称
    private String toolId;     // 工具ID
    private Integer count;     // 数量
    private Boolean isSerialNumber; // 是否序号件
    private String status;     // 状态 【可用/不可用】
}