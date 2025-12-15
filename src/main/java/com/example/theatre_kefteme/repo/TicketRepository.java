package com.example.theatre_kefteme.repo;

import com.example.theatre_kefteme.entity.Ticket;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TicketRepository extends JpaRepository<Ticket, Integer> {

    // перевірка, чи місце вже зайняте
    boolean existsByShowIdAndSeatNumber(Integer showId, String seatNumber);

    // отримати всі квитки конкретного користувача
    List<Ticket> findByUserUsername(String username);
}

