package com.enlightenmentdigital.black_gold_pages.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.enlightenmentdigital.black_gold_pages.models.Business;
import com.enlightenmentdigital.black_gold_pages.repositories.BusinessRepository;

@Service
public class BusinessService {
    @Autowired
    private final BusinessRepository businessRepository;
    
    public BusinessService(BusinessRepository businessRepo) {
        this.businessRepository = businessRepo;
    }

    public List<Business> list() {
        return businessRepository.findAll();
    }

    public ResponseEntity<Business> findById(Integer id) {
        return businessRepository.findById(id)
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.notFound().build());
    }

    public List<Business> tagSearch(List<String> tags) {
        return businessRepository.findAllByTags(tags, tags.size());
    }

    public Business create(Business info) {
        Business business = new Business();
        System.out.println(business.getId());

        if (info.getName() != null) business.setName(info.getName());
        if (info.getDescription() != null)business.setDescription(info.getDescription());
        if (info.getEmail() != null) business.setEmail(info.getEmail());
        if (info.getPhone() != null) business.setPhone(info.getPhone());
        if (info.getImgs() != null) business.setImgs(info.getImgs());
        if (info.getOwners() != null) business.setOwners(info.getOwners());
        if (info.getTags() != null) business.setTags(info.getTags());
        return businessRepository.saveAndFlush(business);
    }

    public ResponseEntity<Business> update(Integer id, Business info) {
        return businessRepository.findById(id)
        .map(found -> {
                if (info.getName() != null) found.setName(info.getName());
                if (info.getDescription() != null)found.setDescription(info.getDescription());
                if (info.getEmail() != null) found.setEmail(info.getEmail());
                if (info.getPhone() != null) found.setPhone(info.getPhone());
                if (info.getImgs() != null) {
                    if (found.getImgs() == null) found.setImgs(info.getImgs());
                    else {
                        List<String> imgs = found.getImgs();
                        imgs.addAll(info.getImgs());
                        found.setImgs(imgs);
                    }
                }
                if (info.getOwners() != null) found.setOwners(info.getOwners());
                if (info.getTags() != null) found.setTags(info.getTags());
                return ResponseEntity.ok(businessRepository.save(found));
            }).orElse(ResponseEntity.notFound().build());
    }

    public ResponseEntity<String> delete(Integer id) {
        return businessRepository.findById(id) 
            .map(found -> {
                businessRepository.delete(found);
                return ResponseEntity.ok("success");
            }).orElse(ResponseEntity.notFound().build());
    }
}