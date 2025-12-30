package com.petstore.dao;

import com.petstore.entity.MedicalAppointment;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface MedicalAppointmentMapper {

    @Select("SELECT ma.*, m.name as memberName, p.name as petName, p.category as petCategory " +
            "FROM medical_appointment ma " +
            "LEFT JOIN member m ON ma.member_id = m.id " +
            "LEFT JOIN pet p ON ma.pet_id = p.id " +
            "ORDER BY ma.appointment_date DESC")
    List<MedicalAppointment> findAll();

    @Select("SELECT ma.*, m.name as memberName, p.name as petName, p.category as petCategory " +
            "FROM medical_appointment ma " +
            "LEFT JOIN member m ON ma.member_id = m.id " +
            "LEFT JOIN pet p ON ma.pet_id = p.id " +
            "WHERE ma.id = #{id}")
    MedicalAppointment findById(Long id);

    @Insert("INSERT INTO medical_appointment (member_id, pet_id, appointment_date, service_type, symptoms, status) " +
            "VALUES (#{memberId}, #{petId}, #{appointmentDate}, #{serviceType}, #{symptoms}, #{status})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    void insert(MedicalAppointment appointment);

    @Update("UPDATE medical_appointment SET status=#{status}, doctor_notes=#{doctorNotes} WHERE id=#{id}")
    void update(MedicalAppointment appointment);

    @Delete("DELETE FROM medical_appointment WHERE id = #{id}")
    void delete(Long id);

    @Select("SELECT COUNT(*) FROM medical_appointment WHERE appointment_date = #{appointmentDate} AND status != 'CANCELLED'")
    int countByAppointmentDate(java.time.LocalDateTime appointmentDate);
}