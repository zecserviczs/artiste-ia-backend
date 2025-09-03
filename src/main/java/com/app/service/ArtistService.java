package com.app.service;

import com.app.model.Artist;
import com.app.repository.ArtistRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class ArtistService {
    
    @Autowired
    private ArtistRepository artistRepository;
    
    public List<Artist> getAllArtists() {
        return artistRepository.findAll();
    }
    
    public List<Artist> getActiveArtists() {
        return artistRepository.findByActiveTrue();
    }
    
    public Optional<Artist> getArtistById(Long id) {
        return artistRepository.findById(id);
    }
    
    public Artist createArtist(Artist artist) {
        return artistRepository.save(artist);
    }
    
    public Artist updateArtist(Long id, Artist artistDetails) {
        Optional<Artist> artistOptional = artistRepository.findById(id);
        if (artistOptional.isPresent()) {
            Artist artist = artistOptional.get();
            artist.setName(artistDetails.getName());
            artist.setGenre(artistDetails.getGenre());
            artist.setDescription(artistDetails.getDescription());
            artist.setFollowers(artistDetails.getFollowers());
            artist.setRevenue(artistDetails.getRevenue());
            artist.setActive(artistDetails.getActive());
            artist.setUpdatedAt(java.time.LocalDateTime.now());
            return artistRepository.save(artist);
        }
        return null;
    }
    
    public void deleteArtist(Long id) {
        artistRepository.deleteById(id);
    }
    
    public List<Artist> searchArtistsByName(String name) {
        return artistRepository.findByNameContainingIgnoreCase(name);
    }
    
    public List<Artist> getArtistsByGenre(String genre) {
        return artistRepository.findByGenre(genre);
    }
}
