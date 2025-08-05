CREATE TABLE IF NOT EXISTS `inventory_standard` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `basesite_id` bigint NOT NULL,
  `toolname` varchar(100) NOT NULL,
  `count` int NOT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE IF NOT EXISTS `inventory_info` (
  `basesite_id` bigint NOT NULL,
  `toolname` varchar(100) NOT NULL,
  `tool_id` varchar(100) NOT NULL,
  `count` int NOT NULL,
  `is_serial_number` tinyint(1) NOT NULL,
  `status` varchar(20) NOT NULL,
  PRIMARY KEY (`basesite_id`, `tool_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE IF NOT EXISTS `tool_requirement` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `basesite_id` bigint NOT NULL,
  `toolname` varchar(100) NOT NULL,
  `tool_id` varchar(100) DEFAULT NULL,
  `count` int NOT NULL,
  `status` varchar(20) NOT NULL,
  `create_time` datetime NOT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;