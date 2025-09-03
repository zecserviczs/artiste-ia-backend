package com.app.controller;

import com.app.model.Artist;
import com.app.service.ArtistService;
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
@RequestMapping("/api/artists")
@CrossOrigin(origins = "*")
@Tag(name = "Artists", description = "Gestion des artistes")
public class ArtistController {
    
    @Autowired
    private ArtistService artistService;
    
    @GetMapping
    @Operation(summary = "Récupérer tous les artistes", description = "Retourne la liste de tous les artistes")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Liste des artistes récupérée avec succès")
    })
    public List<Artist> getAllArtists() {
        return artistService.getAllArtists();
    }
    
    @GetMapping("/active")
    @Operation(summary = "Récupérer les artistes actifs", description = "Retourne la liste des artistes actifs uniquement")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Liste des artistes actifs récupérée avec succès")
    })
    public List<Artist> getActiveArtists() {
        return artistService.getActiveArtists();
    }
    
    @GetMapping("/{id}")
    @Operation(summary = "Récupérer un artiste par ID", description = "Retourne un artiste spécifique par son identifiant")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Artiste trouvé"),
        @ApiResponse(responseCode = "404", description = "Artiste non trouvé")
    })
    public ResponseEntity<Artist> getArtistById(
            @Parameter(description = "ID de l'artiste") @PathVariable Long id) {
        Optional<Artist> artist = artistService.getArtistById(id);
        return artist.map(ResponseEntity::ok)
                    .orElse(ResponseEntity.notFound().build());
    }
    
    @PostMapping
    @Operation(summary = "Créer un nouvel artiste", description = "Crée un nouvel artiste dans le système")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Artiste créé avec succès")
    })
    public Artist createArtist(@RequestBody Artist artist) {
        return artistService.createArtist(artist);
    }
    
    @PutMapping("/{id}")
    @Operation(summary = "Mettre à jour un artiste", description = "Met à jour les informations d'un artiste existant")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Artiste mis à jour avec succès"),
        @ApiResponse(responseCode = "404", description = "Artiste non trouvé")
    })
    public ResponseEntity<Artist> updateArtist(
            @Parameter(description = "ID de l'artiste") @PathVariable Long id, 
            @RequestBody Artist artistDetails) {
        Artist updatedArtist = artistService.updateArtist(id, artistDetails);
        return updatedArtist != null ? ResponseEntity.ok(updatedArtist) : ResponseEntity.notFound().build();
    }
    
    @DeleteMapping("/{id}")
    @Operation(summary = "Supprimer un artiste", description = "Supprime un artiste du système")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "204", description = "Artiste supprimé avec succès")
    })
    public ResponseEntity<Void> deleteArtist(
            @Parameter(description = "ID de l'artiste") @PathVariable Long id) {
        artistService.deleteArtist(id);
        return ResponseEntity.noContent().build();
    }
    
    @GetMapping("/search")
    @Operation(summary = "Rechercher des artistes par nom", description = "Recherche des artistes dont le nom contient le terme recherché")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Résultats de la recherche")
    })
    public List<Artist> searchArtistsByName(
            @Parameter(description = "Terme de recherche") @RequestParam String name) {
        return artistService.searchArtistsByName(name);
    }
    
    @GetMapping("/genre/{genre}")
    @Operation(summary = "Récupérer les artistes par genre", description = "Retourne tous les artistes d'un genre musical spécifique")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Liste des artistes du genre récupérée avec succès")
    })
    public List<Artist> getArtistsByGenre(
            @Parameter(description = "Genre musical") @PathVariable String genre) {
        return artistService.getArtistsByGenre(genre);
    }
}