package com.pzhu.schedule;

import com.pzhu.service.InventoryService;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class InventoryCheckSchedule {

    private final InventoryService inventoryService;

    public InventoryCheckSchedule(InventoryService inventoryService) {
        this.inventoryService = inventoryService;
    }

    /**
     * 定时执行库存检查
     * 每隔5秒钟
     */
    @Scheduled(cron = "0/5 * * * * ?")
    public void checkInventoryScheduled() {
        inventoryService.checkAndGenerateRequirements();
    }
}