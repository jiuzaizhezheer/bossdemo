package com.pzhu.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class InventoryStandard {
    private Long id;
    private Long basesiteId;  // 基地ID
    private String toolname;  // 工具名称
    private Integer count;    // 最低数量要求
}