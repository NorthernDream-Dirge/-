package com.petstore.service;

import com.petstore.dao.GroomingAppointmentMapper;
import com.petstore.entity.GroomingAppointment;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GroomingAppointmentService {

    @Autowired
    private GroomingAppointmentMapper groomingAppointmentMapper;

    public List<GroomingAppointment> getAllAppointments() {
        return groomingAppointmentMapper.findAll();
    }

    public GroomingAppointment getAppointmentById(Long id) {
        return groomingAppointmentMapper.findById(id);
    }

    public void addAppointment(GroomingAppointment appointment) {
        groomingAppointmentMapper.insert(appointment);
    }

    public void updateAppointment(GroomingAppointment appointment) {
        groomingAppointmentMapper.update(appointment);
    }

    public void deleteAppointment(Long id) {
        groomingAppointmentMapper.delete(id);
    }
}