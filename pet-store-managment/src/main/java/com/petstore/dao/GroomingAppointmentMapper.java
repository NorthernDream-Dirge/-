package com.petstore.dao;

import com.petstore.entity.GroomingAppointment;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface GroomingAppointmentMapper {

    @Select("SELECT ga.*, m.name as memberName, p.name as petName, p.category as petCategory " +
            "FROM grooming_appointment ga " +
            "LEFT JOIN member m ON ga.member_id = m.id " +
            "LEFT JOIN pet p ON ga.pet_id = p.id " +
            "ORDER BY ga.appointment_date DESC")
    List<GroomingAppointment> findAll();

    @Select("SELECT ga.*, m.name as memberName, p.name as petName, p.category as petCategory " +
            "FROM grooming_appointment ga " +
            "LEFT JOIN member m ON ga.member_id = m.id " +
            "LEFT JOIN pet p ON ga.pet_id = p.id " +
            "WHERE ga.id = #{id}")
    GroomingAppointment findById(Long id);

    @Insert("INSERT INTO grooming_appointment (member_id, pet_id, appointment_date, service_type, special_requests, status, total_price) " +
            "VALUES (#{memberId}, #{petId}, #{appointmentDate}, #{serviceType}, #{specialRequests}, #{status}, #{totalPrice})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    void insert(GroomingAppointment appointment);

    @Update("UPDATE grooming_appointment SET status=#{status}, actual_duration=#{actualDuration} WHERE id=#{id}")
    void update(GroomingAppointment appointment);

    @Delete("DELETE FROM grooming_appointment WHERE id = #{id}")
    void delete(Long id);
}