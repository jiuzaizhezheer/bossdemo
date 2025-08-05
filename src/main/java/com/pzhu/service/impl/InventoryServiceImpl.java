package com.pzhu.service.impl;

import com.pzhu.entity.InventoryStandard;
import com.pzhu.entity.InventoryInfo;
import com.pzhu.entity.ToolRequirement;
import com.pzhu.mapper.InventoryInfoMapper;
import com.pzhu.mapper.InventoryStandardMapper;
import com.pzhu.mapper.ToolRequirementMapper;
import com.pzhu.service.InventoryService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class InventoryServiceImpl implements InventoryService {

    private final InventoryStandardMapper inventoryStandardMapper;
    private final InventoryInfoMapper inventoryInfoMapper;
    private final ToolRequirementMapper toolRequirementMapper;

    @Override
    public List<InventoryStandard> getAllInventoryStandards(){
        try {
            return inventoryStandardMapper.findAll();
        } catch (Exception e) {
            System.err.println("获取库存标准数据失败: " + e.getMessage());
            return List.of(); // 返回空列表
        }
    }

    @Override
    public List<InventoryInfo> getInventoryInfoByBaseSiteAndTool(Long basesiteId, String toolname){
        try {
            return inventoryInfoMapper.findByBasesiteIdAndToolname(basesiteId, toolname);
        } catch (Exception e) {
            System.err.println("获取库存信息失败: " + e.getMessage());
            return List.of(); // 返回空列表
        }
    }

    @Override
    public List<ToolRequirement> getRecentRequirements(Long basesiteId, String toolname, LocalDateTime since){
        try {
            return toolRequirementMapper.findRecentRequirements(basesiteId, toolname, since);
        } catch (Exception e) {
            System.err.println("获取近期需求失败: " + e.getMessage());
            return List.of(); // 返回空列表
        }
    }

    @Override
    public void updateRequirement(ToolRequirement requirement) {
        try {
            toolRequirementMapper.update(requirement);
            System.out.println("更新补货需求单: " + requirement);
        } catch (Exception e) {
            System.err.println("更新补货需求单失败: " + e.getMessage());
        }
    }

    @Override
    public void createRequirement(ToolRequirement requirement){
        try {
            toolRequirementMapper.insert(requirement);
            System.out.println("创建补货需求单id为: " + requirement.getId());
        } catch (Exception e) {
            System.err.println("创建补货需求单失败: " + e.getMessage());
        }
    }

    @Override
    public void checkAndGenerateRequirements()  {
        System.out.println("开始执行库存检查...");

        // 获取所有库存标准
        List<InventoryStandard> standards = getAllInventoryStandards();

        for (InventoryStandard standard : standards) {
            Long basesiteId = standard.getBasesiteId();
            String toolname = standard.getToolname();
            Integer requiredCount = standard.getCount();

            // 检查必要字段是否为空
            if (basesiteId == null || toolname == null || toolname.isEmpty() || requiredCount == null) {
                System.out.println("跳过无效的库存标准记录: " + standard);
                continue;
            }

            // 获取对应的库存信息
            List<InventoryInfo> inventoryInfos = getInventoryInfoByBaseSiteAndTool(basesiteId, toolname);

            // 计算总库存
            int totalAvailableCount = inventoryInfos.stream()
                    .filter(info -> "可用".equals(info.getStatus()))
                    .mapToInt(InventoryInfo::getCount)
                    .sum();

            // 判断是否需要补货
            // 非序号件是需求的两倍
            // 序号件是需求的一倍
            boolean flag = false;
            if (!inventoryInfos.isEmpty()) {
                Boolean isSerialNumberObj = inventoryInfos.get(0).getIsSerialNumber();
                // 检查是否为null
                if (isSerialNumberObj != null) {
                    boolean isSerialNumber = isSerialNumberObj;
                    if (isSerialNumber) {
                        // 序号件比较实际数量
                        flag = totalAvailableCount < requiredCount;
                    } else {
                        // 非序号件比较两倍数量
                        flag = totalAvailableCount < (requiredCount * 2);
                    }
                }
            }

            if (flag) {
                System.out.println("基地 " + basesiteId + " 的工具 " + toolname + " 需要补货");
                // 计算需要补货的数量
                int needCount;
                if (!inventoryInfos.isEmpty()) {
                    Boolean isSerialNumberObj = inventoryInfos.get(0).getIsSerialNumber();
                    if (isSerialNumberObj != null && isSerialNumberObj) {
                        needCount = requiredCount - totalAvailableCount;
                    } else {
                        needCount = requiredCount * 2 - totalAvailableCount;
                    }
                } else {
                    // 默认按非序号件处理
                    needCount = requiredCount * 2 - totalAvailableCount;
                }

                // 检查最近7天是否有补货需求
                LocalDateTime oneWeekAgo = LocalDateTime.now().minusDays(7);
                List<ToolRequirement> recentRequirements = getRecentRequirements(basesiteId, toolname, oneWeekAgo);

                for (ToolRequirement requirement : recentRequirements) {
                    if ("待处理".equals(requirement.getStatus())) {
                        // 更新现有的待处理需求=直接替换为需要的数量
                        requirement.setCount(needCount);
                        //更新到数据库
                        updateRequirement(requirement);
                        //跳出循环
                        break;
                    }
                }
                // 没有找到待处理的需求，创建新的需求单
                //先查询是否已创建
                List<ToolRequirement> existingRequirements = getRecentRequirements(basesiteId, toolname, oneWeekAgo);
                if(existingRequirements != null && !existingRequirements.isEmpty()){
                    continue;
                }
                ToolRequirement newRequirement = new ToolRequirement();
                newRequirement.setBasesiteId(basesiteId);
                newRequirement.setToolname(toolname);
                newRequirement.setToolId(inventoryInfos.isEmpty() ? "" : inventoryInfos.get(0).getToolId());
                newRequirement.setCount(needCount);
                newRequirement.setStatus("待处理");
                createRequirement(newRequirement);
            } else {
                System.out.println("基地 " + basesiteId + " 的工具 " + toolname + " 库存充足");
            }
        }
    }
}