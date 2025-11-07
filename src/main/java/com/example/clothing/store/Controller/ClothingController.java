package com.example.clothing.store.Controller;

import com.example.clothing.store.Model.Clothing;
import com.example.clothing.store.Service.ClothingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/clothing")
@CrossOrigin
public class ClothingController {
    @Autowired
    private ClothingService clothingService;
    @GetMapping("")
    public List<Clothing> getAllClothing() {
        return clothingService.getAllClothing();
    }
    @PostMapping("")
    public Clothing addClothing(@RequestBody Clothing clothing){
        return clothingService.addClothing(clothing);
    }
}
