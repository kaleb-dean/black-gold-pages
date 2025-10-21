package com.enlightenmentdigital.black_gold_pages.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.enlightenmentdigital.black_gold_pages.models.Business;
import com.enlightenmentdigital.black_gold_pages.services.BusinessService;

@RestController
@RequestMapping("/api/business") 
public class BusinessController {
    @Autowired
    private final BusinessService businessService;

    BusinessController(BusinessService businessService) {
        this.businessService = businessService;
    }

    @GetMapping("/")
    public List<Business> list() {
        return businessService.list();
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Business> findById(@PathVariable Integer id) {
        return businessService.findById(id)
        .map(ResponseEntity::ok)
        .orElse(ResponseEntity.notFound().build()); 
    }

    @GetMapping("/tags")
    public List<Business> tagSearch(@RequestBody List<String> tags) {
        return businessService.tagSearch(tags);
    }

    @PostMapping("/")
    public Business create(@RequestBody Business info) {
        return businessService.create(info);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Business> update(@PathVariable Integer id, @RequestBody Business info) {
        return businessService.update(id, info);

            
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable Integer id) {
        return businessService.delete(id);
    }
}
