package com.pzhu.mapper;

import com.pzhu.entity.InventoryStandard;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface InventoryStandardMapper {

    @Select("SELECT * FROM inventory_standard")
    List<InventoryStandard> findAll();

    @Select("SELECT * FROM inventory_standard WHERE basesite_id = #{basesiteId} AND toolname = #{toolname}")
    InventoryStandard findByBasesiteIdAndToolname(Long basesiteId, String toolname);
}