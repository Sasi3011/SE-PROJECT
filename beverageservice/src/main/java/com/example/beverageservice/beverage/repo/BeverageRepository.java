package com.example.beverageservice.beverage.repo;
import com.example.beverageservice.beverage.model.Beverage;
import org.springframework.data.jpa.repository.JpaRepository;
public interface BeverageRepository extends JpaRepository<Beverage, Long> {
}