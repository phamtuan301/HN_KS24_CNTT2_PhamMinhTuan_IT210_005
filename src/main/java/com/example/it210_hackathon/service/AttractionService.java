package com.example.it210_hackathon.service;

import com.example.it210_hackathon.model.Attraction;
import com.example.it210_hackathon.repository.AttractionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AttractionService {

    @Autowired
    private AttractionRepository repo;

    public List<Attraction> getAll() {
        return repo.findAll();
    }

    public void save(Attraction a) {
        repo.save(a);
    }

    public void update(Attraction a) {
        repo.update(a);
    }

    public void delete(Long id) {
        repo.delete(id);
    }

    public Attraction findById(Long id) {
        return repo.findById(id);
    }

    public List<Attraction> search(String keyword, String location) {
        return repo.findAll().stream()
                .filter(a ->
                        (keyword == null || a.getName().toLowerCase().contains(keyword.toLowerCase())
                        && (location == null || a.getLocation().toLowerCase().contains(location.toLowerCase())))
                )
                .toList();
    }
}
