package com.petstore.service;

import com.petstore.dao.MedicalServiceMapper;
import com.petstore.entity.MedicalService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MedicalServiceService {

    @Autowired
    private MedicalServiceMapper medicalServiceMapper;

    public List<MedicalService> getAllServices() {
        return medicalServiceMapper.findAll();
    }

    public MedicalService getServiceById(Long id) {
        return medicalServiceMapper.findById(id);
    }

    public void addService(MedicalService service) {
        medicalServiceMapper.insert(service);
    }

    public void updateService(MedicalService service) {
        medicalServiceMapper.update(service);
    }

    public void deleteService(Long id) {
        medicalServiceMapper.delete(id);
    }
}