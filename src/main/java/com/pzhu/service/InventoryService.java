package com.pzhu.service;

import com.pzhu.entity.InventoryStandard;
import com.pzhu.entity.InventoryInfo;
import com.pzhu.entity.ToolRequirement;

import java.time.LocalDateTime;
import java.util.List;

public interface InventoryService {
    /**
     * 根据同一基地ID和工具名称获取其库存信息
     */
    List<InventoryInfo> getInventoryInfoByBaseSiteAndTool(Long basesiteId, String toolname) ;

    /**
     * 获取库存最低配置
     */
    List<InventoryStandard> getAllInventoryStandards();

    /**
     * 获取最近7天的补货需求单
     */
    List<ToolRequirement> getRecentRequirements(Long basesiteId, String toolname, LocalDateTime since);

    /**
     * 更新补货需求
     */
    void updateRequirement(ToolRequirement requirement);

    /**
     * 创建补货需求
     */
    void createRequirement(ToolRequirement requirement);

    /**
     * 执行库存检查逻辑
     */
    void checkAndGenerateRequirements();
}