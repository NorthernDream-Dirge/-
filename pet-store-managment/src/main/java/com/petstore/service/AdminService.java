package com.petstore.service;

import com.petstore.dao.AdminMapper;
import com.petstore.entity.Admin;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AdminService {

    @Autowired
    private AdminMapper adminMapper;

    public Admin login(String username, String password) {
        return adminMapper.findByUsernameAndPassword(username, password);
    }
}