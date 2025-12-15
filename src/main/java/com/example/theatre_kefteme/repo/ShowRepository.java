package com.example.theatre_kefteme.repo;

import com.example.theatre_kefteme.entity.Show;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ShowRepository extends JpaRepository<Show, Integer> {
    // базових методів JpaRepository достатньо
}
