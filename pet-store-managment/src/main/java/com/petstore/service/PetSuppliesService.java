package com.petstore.service;

import com.petstore.dao.PetSuppliesMapper;
import com.petstore.entity.PetSupplies;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PetSuppliesService {

    @Autowired
    private PetSuppliesMapper petSuppliesMapper;

    public List<PetSupplies> getAllSupplies() {
        return petSuppliesMapper.findAll();
    }

    public PetSupplies getSuppliesById(Long id) {
        return petSuppliesMapper.findById(id);
    }

    public void addSupplies(PetSupplies supplies) {
        petSuppliesMapper.insert(supplies);
    }

    public void updateSupplies(PetSupplies supplies) {
        petSuppliesMapper.update(supplies);
    }

    public void deleteSupplies(Long id) {
        petSuppliesMapper.delete(id);
    }

    public boolean decreaseStock(Long id, Integer quantity) {
        return petSuppliesMapper.decreaseStock(id, quantity) > 0;
    }
}