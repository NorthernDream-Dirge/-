package com.petstore.service;

import com.petstore.dao.MedicalAppointmentMapper;
import com.petstore.entity.MedicalAppointment;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MedicalAppointmentService {

    @Autowired
    private MedicalAppointmentMapper medicalAppointmentMapper;

    public List<MedicalAppointment> getAllAppointments() {
        return medicalAppointmentMapper.findAll();
    }

    public MedicalAppointment getAppointmentById(Long id) {
        return medicalAppointmentMapper.findById(id);
    }

    public void addAppointment(MedicalAppointment appointment) {
        medicalAppointmentMapper.insert(appointment);
    }

    public void updateAppointment(MedicalAppointment appointment) {
        medicalAppointmentMapper.update(appointment);
    }

    public void deleteAppointment(Long id) {
        medicalAppointmentMapper.delete(id);
    }

    public boolean isTimeSlotAvailable(java.time.LocalDateTime appointmentDate) {
        int count = medicalAppointmentMapper.countByAppointmentDate(appointmentDate);
        return count == 0;
    }
}