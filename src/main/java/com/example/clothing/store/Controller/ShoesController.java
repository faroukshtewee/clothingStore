package com.example.clothing.store.Controller;


import com.example.clothing.store.Model.Shoes;
import com.example.clothing.store.Service.ShoesService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api/shoes")
@CrossOrigin
public class ShoesController {
    @Autowired
    private ShoesService shoesService;
    @GetMapping("")
    public List<Shoes> getAllShoes(){
        return shoesService.getAllShoes();
    }
    @PostMapping("")
    public Shoes addShoes(@RequestBody Shoes shoes){
        return shoesService.addShoes(shoes);
    }
}