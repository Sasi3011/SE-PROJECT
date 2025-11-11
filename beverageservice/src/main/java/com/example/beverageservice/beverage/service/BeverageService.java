package com.example.beverageservice.beverage.service;
import com.example.beverageservice.beverage.dto.BeverageDto;
import com.example.beverageservice.beverage.model.Beverage;
import com.example.beverageservice.beverage.repo.BeverageRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.NoSuchElementException;
@Service
public class BeverageService {
    private final BeverageRepository repository;

    public BeverageService(BeverageRepository repository) {
        this.repository = repository;
    }
    public List<Beverage> findAll() {
        return repository.findAll();
    }
    public Beverage findById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Beverage not found: " + id));
    }
    public Beverage create(BeverageDto dto) {
        Beverage b = new Beverage(dto.getName(), dto.getType(), dto.getPrice(), dto.getAvailable());
        return repository.save(b);
    }
    public Beverage update(Long id, BeverageDto dto) {
        Beverage existing = findById(id);
        existing.setName(dto.getName());
        existing.setType(dto.getType());
        existing.setPrice(dto.getPrice());
        existing.setAvailable(dto.getAvailable());
        return repository.save(existing);
    }
    public void delete(Long id) {
        repository.deleteById(id);
    }
}