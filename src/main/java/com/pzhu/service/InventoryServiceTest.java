package com.pzhu.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class InventoryServiceTest implements CommandLineRunner {

    private static final Logger logger = LoggerFactory.getLogger(InventoryServiceTest.class);
    private final InventoryService inventoryService;

    public InventoryServiceTest(InventoryService inventoryService) {
        this.inventoryService = inventoryService;
    }

    @Override
    public void run(String... args) {
        logger.info("======= 库存检查测试 开始 =======");
        
        try {
            inventoryService.checkAndGenerateRequirements();
            logger.info("库存检查测试成功完成");
        } catch (Exception e) {
            logger.error("库存检查测试过程中发生错误: {}", e.getMessage(), e);
        } finally {
            logger.info("======= 库存检查测试 结束 =======");
        }
    }
}