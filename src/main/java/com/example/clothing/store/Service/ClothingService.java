package com.example.clothing.store.Service;

import com.example.clothing.store.Model.Clothing;
import com.example.clothing.store.Repository.ClothingRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class ClothingService {
    @Autowired
    private ClothingRepository clothingRepository;
    private List<Clothing> clothet = new ArrayList<>();

    public Set<String> getUniqueClothingColors(){
        Set<String> clothingColors=clothet.stream().map(Clothing::getColor).collect(Collectors.toSet());
        return clothingColors;
    }
    public Map<String, Integer> getClothingStockByType(){
        Map<String, Integer> countType =clothet.stream().collect(Collectors.groupingBy(Clothing::getType,Collectors.summingInt(Clothing::getQuantity)));
        return countType;
    }
    public List<Clothing> getMostCommonClothing(int limit){
        Map<String, Integer> countType= getClothingStockByType();
        List<Clothing> clothesWithMostCount = clothet.stream().sorted(Comparator.comparingInt((Clothing clothing) -> countType.getOrDefault(clothing.getType(), 0)).reversed()).collect(Collectors.toList());
        return clothesWithMostCount.stream().limit(limit).collect(Collectors.toList());

    }
    public List<Clothing> getAllClothing(){
        return clothingRepository.findAll();

    }
    public Clothing addClothing(Clothing clothing){
        return clothingRepository.save(clothing);
    }
}
