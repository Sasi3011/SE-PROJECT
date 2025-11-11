package com.example.beverageservice.beverage.web;
import com.example.beverageservice.beverage.dto.BeverageDto;
import com.example.beverageservice.beverage.model.Beverage;
import com.example.beverageservice.beverage.service.BeverageService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.net.URI;
import java.util.List;
@RestController
@RequestMapping("/api/beverages")
public class BeverageController {
    private final BeverageService service;
    public BeverageController(BeverageService service) {
        this.service = service;
    }
    @GetMapping
    public List<Beverage> getAll() {
        return service.findAll();
    }
    @GetMapping("/{id}")
    public Beverage getOne(@PathVariable Long id) {
        return service.findById(id);
    }
    @PostMapping
    public ResponseEntity<Beverage> create(@RequestBody BeverageDto dto) {
        Beverage created = service.create(dto);
        return ResponseEntity.created(URI.create("/api/beverages/" + created.getId())).body(created);
    }
    @PutMapping("/{id}")
    public Beverage update(@PathVariable Long id, @RequestBody BeverageDto dto) {
        return service.update(id, dto);
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
