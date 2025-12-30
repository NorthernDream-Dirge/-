package com.petstore.service;

import com.petstore.dao.GroomingServiceMapper;
import com.petstore.entity.GroomingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GroomingServiceService {

    @Autowired
    private GroomingServiceMapper groomingServiceMapper;

    public List<GroomingService> getAllServices() {
        return groomingServiceMapper.findAll();
    }

    public GroomingService getServiceById(Long id) {
        return groomingServiceMapper.findById(id);
    }

    public void addService(GroomingService service) {
        groomingServiceMapper.insert(service);
    }

    public void updateService(GroomingService service) {
        groomingServiceMapper.update(service);
    }

    public void deleteService(Long id) {
        groomingServiceMapper.delete(id);
    }
}