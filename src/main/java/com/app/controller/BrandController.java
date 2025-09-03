package com.app.controller;

import com.app.model.Brand;
import com.app.service.BrandService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/brands")
@CrossOrigin(origins = "*")
@Tag(name = "Brands", description = "Gestion des marques")
public class BrandController {
    
    @Autowired
    private BrandService brandService;
    
    @GetMapping
    @Operation(summary = "Récupérer toutes les marques", description = "Retourne la liste de toutes les marques")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Liste des marques récupérée avec succès")
    })
    public List<Brand> getAllBrands() {
        return brandService.getAllBrands();
    }
    
    @GetMapping("/active")
    @Operation(summary = "Récupérer les marques actives", description = "Retourne la liste des marques actives uniquement")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Liste des marques actives récupérée avec succès")
    })
    public List<Brand> getActiveBrands() {
        return brandService.getActiveBrands();
    }
    
    @GetMapping("/{id}")
    @Operation(summary = "Récupérer une marque par ID", description = "Retourne une marque spécifique par son identifiant")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Marque trouvée"),
        @ApiResponse(responseCode = "404", description = "Marque non trouvée")
    })
    public ResponseEntity<Brand> getBrandById(
            @Parameter(description = "ID de la marque") @PathVariable Long id) {
        Optional<Brand> brand = brandService.getBrandById(id);
        return brand.map(ResponseEntity::ok)
                   .orElse(ResponseEntity.notFound().build());
    }
    
    @PostMapping
    @Operation(summary = "Créer une nouvelle marque", description = "Crée une nouvelle marque dans le système")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Marque créée avec succès")
    })
    public Brand createBrand(@RequestBody Brand brand) {
        return brandService.createBrand(brand);
    }
    
    @PutMapping("/{id}")
    @Operation(summary = "Mettre à jour une marque", description = "Met à jour les informations d'une marque existante")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Marque mise à jour avec succès"),
        @ApiResponse(responseCode = "404", description = "Marque non trouvée")
    })
    public ResponseEntity<Brand> updateBrand(
            @Parameter(description = "ID de la marque") @PathVariable Long id, 
            @RequestBody Brand brandDetails) {
        Brand updatedBrand = brandService.updateBrand(id, brandDetails);
        return updatedBrand != null ? ResponseEntity.ok(updatedBrand) : ResponseEntity.notFound().build();
    }
    
    @DeleteMapping("/{id}")
    @Operation(summary = "Supprimer une marque", description = "Supprime une marque du système")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "204", description = "Marque supprimée avec succès")
    })
    public ResponseEntity<Void> deleteBrand(
            @Parameter(description = "ID de la marque") @PathVariable Long id) {
        brandService.deleteBrand(id);
        return ResponseEntity.noContent().build();
    }
    
    @GetMapping("/search")
    @Operation(summary = "Rechercher des marques par nom", description = "Recherche des marques dont le nom contient le terme recherché")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Résultats de la recherche")
    })
    public List<Brand> searchBrandsByName(
            @Parameter(description = "Terme de recherche") @RequestParam String name) {
        return brandService.searchBrandsByName(name);
    }
    
    @GetMapping("/category/{category}")
    @Operation(summary = "Récupérer les marques par catégorie", description = "Retourne toutes les marques d'une catégorie spécifique")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Liste des marques de la catégorie récupérée avec succès")
    })
    public List<Brand> getBrandsByCategory(
            @Parameter(description = "Catégorie de la marque") @PathVariable String category) {
        return brandService.getBrandsByCategory(category);
    }
}