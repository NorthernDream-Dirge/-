package com.petstore.service;

import com.petstore.dao.PetMapper;
import com.petstore.entity.Pet;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PetService {

    @Autowired
    private PetMapper petMapper;

    public List<Pet> getAllPets() {
        return petMapper.findAll();
    }

    public Pet getPetById(Long id) {
        return petMapper.findById(id);
    }

    public void addPet(Pet pet) {
        petMapper.insert(pet);
    }

    public void updatePet(Pet pet) {
        petMapper.update(pet);
    }

    public void deletePet(Long id) {
        petMapper.delete(id);
    }
}