package com.pzhu.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ToolRequirement {
    private Long id;           // 需求ID
    private Long basesiteId;   // 基地ID
    private String toolname;   // 工具名称
    private String toolId;     // 工具ID
    private Integer count;     // 需求数量
    private String status;     // 状态 【待处理/已关闭/已完成】
    private LocalDateTime createTime;
}