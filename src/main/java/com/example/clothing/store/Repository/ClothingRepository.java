package com.example.clothing.store.Repository;

import com.example.clothing.store.Model.Clothing;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClothingRepository extends JpaRepository<Clothing, Long> {

}
