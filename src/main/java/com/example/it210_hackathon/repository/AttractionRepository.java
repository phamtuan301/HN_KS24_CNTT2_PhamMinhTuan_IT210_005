package com.example.it210_hackathon.repository;

import com.example.it210_hackathon.model.Attraction;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class AttractionRepository {

    private final List<Attraction> list = new ArrayList<>();

    private Long idCounter = 1L;

    public List<Attraction> findAll() {
        return list;
    }

    public void save(Attraction a) {
        a.setId(idCounter++);
        list.add(a);
    }

    public void update(Attraction a) {
        list.replaceAll(item -> item.getId().equals(a.getId()) ? a : item);
    }

    public void delete(Long id) {
        list.removeIf(a -> a.getId().equals(id));
    }

    public Attraction findById(Long id) {
        return list.stream().filter(a -> a.getId().equals(id)).findFirst().orElse(null);
    }
}
