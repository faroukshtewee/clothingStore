package com.example.clothing.store.Service;

import com.example.clothing.store.Model.Shoes;
import com.example.clothing.store.Repository.ShoesRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ShoesService {
    @Autowired
    private ShoesRepository shoesRepository;

    public List<Shoes> getAllShoes(){
        return shoesRepository.findAll();
    }
    public Shoes addShoes(Shoes shoes){
        return shoesRepository.save(shoes);
    }

}
