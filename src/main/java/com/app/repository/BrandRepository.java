package com.app.repository;

import com.app.model.Brand;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface BrandRepository extends JpaRepository<Brand, Long> {
    List<Brand> findByActiveTrue();
    List<Brand> findByCategory(String category);
    List<Brand> findByNameContainingIgnoreCase(String name);
}
