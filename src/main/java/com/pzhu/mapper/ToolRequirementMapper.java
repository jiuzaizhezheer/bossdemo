package com.pzhu.mapper;

import com.pzhu.entity.ToolRequirement;
import org.apache.ibatis.annotations.*;

import java.time.LocalDateTime;
import java.util.List;

@Mapper
public interface ToolRequirementMapper {

    @Select("SELECT * FROM tool_requirement WHERE basesite_id = #{basesiteId} AND toolname = #{toolname} AND create_time >= #{since}")
    List<ToolRequirement> findRecentRequirements(@Param("basesiteId") Long basesiteId, 
                                                 @Param("toolname") String toolname, 
                                                 @Param("since") LocalDateTime since);

    @Update("UPDATE tool_requirement SET count = #{count}, status = #{status} WHERE id = #{id}")
    void update(ToolRequirement requirement);

    @Insert("INSERT INTO tool_requirement(basesite_id, toolname, tool_id, count, status, create_time) " +
            "VALUES(#{basesiteId}, #{toolname}, #{toolId}, #{count}, #{status}, NOW())")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    void insert(ToolRequirement requirement);
}