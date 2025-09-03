package com.app.service;

import com.app.model.Brand;
import com.app.repository.BrandRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class BrandService {
    
    @Autowired
    private BrandRepository brandRepository;
    
    public List<Brand> getAllBrands() {
        return brandRepository.findAll();
    }
    
    public List<Brand> getActiveBrands() {
        return brandRepository.findByActiveTrue();
    }
    
    public Optional<Brand> getBrandById(Long id) {
        return brandRepository.findById(id);
    }
    
    public Brand createBrand(Brand brand) {
        return brandRepository.save(brand);
    }
    
    public Brand updateBrand(Long id, Brand brandDetails) {
        Optional<Brand> brandOptional = brandRepository.findById(id);
        if (brandOptional.isPresent()) {
            Brand brand = brandOptional.get();
            brand.setName(brandDetails.getName());
            brand.setCategory(brandDetails.getCategory());
            brand.setDescription(brandDetails.getDescription());
            brand.setBudget(brandDetails.getBudget());
            brand.setCampaigns(brandDetails.getCampaigns());
            brand.setRating(brandDetails.getRating());
            brand.setActive(brandDetails.getActive());
            brand.setUpdatedAt(java.time.LocalDateTime.now());
            return brandRepository.save(brand);
        }
        return null;
    }
    
    public void deleteBrand(Long id) {
        brandRepository.deleteById(id);
    }
    
    public List<Brand> searchBrandsByName(String name) {
        return brandRepository.findByNameContainingIgnoreCase(name);
    }
    
    public List<Brand> getBrandsByCategory(String category) {
        return brandRepository.findByCategory(category);
    }
}
