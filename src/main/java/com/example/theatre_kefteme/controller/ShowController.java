package com.example.theatre_kefteme.controller;

import com.example.theatre_kefteme.entity.Show;
import com.example.theatre_kefteme.repo.ShowRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/shows")
public class ShowController {

    private final ShowRepository showRepository;

    public ShowController(ShowRepository showRepository) {
        this.showRepository = showRepository;
    }

    // Гість або залогінений користувач може подивитись всі вистави
    @GetMapping
    public List<Show> getAllShows() {
        return showRepository.findAll();
    }

    // Отримати одну виставу за ID
    @GetMapping("/{id}")
    public ResponseEntity<Show> getShowById(@PathVariable Integer id) {
        return showRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}
