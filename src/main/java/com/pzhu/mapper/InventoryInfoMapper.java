package com.pzhu.mapper;

import com.pzhu.entity.InventoryInfo;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface InventoryInfoMapper {

    @Select("SELECT * FROM inventory_info WHERE basesite_id = #{basesiteId} AND toolname = #{toolname}")
    List<InventoryInfo> findByBasesiteIdAndToolname(Long basesiteId, String toolname);
}