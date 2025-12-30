package com.petstore.dao;

import com.petstore.entity.GroomingService;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface GroomingServiceMapper {

    @Select("SELECT * FROM grooming_service")
    List<GroomingService> findAll();

    @Select("SELECT * FROM grooming_service WHERE id = #{id}")
    GroomingService findById(Long id);

    @Insert("INSERT INTO grooming_service (name, description, base_price, pet_size, estimated_duration) " +
            "VALUES (#{name}, #{description}, #{basePrice}, #{petSize}, #{estimatedDuration})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    void insert(GroomingService groomingService);

    @Update("UPDATE grooming_service SET name=#{name}, description=#{description}, " +
            "base_price=#{basePrice}, pet_size=#{petSize}, estimated_duration=#{estimatedDuration} WHERE id=#{id}")
    void update(GroomingService groomingService);

    @Delete("DELETE FROM grooming_service WHERE id = #{id}")
    void delete(Long id);
}