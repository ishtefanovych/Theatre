package com.example.theatre_kefteme.controller;

import com.example.theatre_kefteme.dto.TicketRequest;
import com.example.theatre_kefteme.entity.Show;
import com.example.theatre_kefteme.entity.Ticket;
import com.example.theatre_kefteme.entity.User;
import com.example.theatre_kefteme.repo.ShowRepository;
import com.example.theatre_kefteme.repo.TicketRepository;
import com.example.theatre_kefteme.repo.UserRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/tickets")
public class TicketController {

    private final TicketRepository ticketRepository;
    private final ShowRepository showRepository;
    private final UserRepository userRepository;

    public TicketController(
            TicketRepository ticketRepository,
            ShowRepository showRepository,
            UserRepository userRepository
    ) {
        this.ticketRepository = ticketRepository;
        this.showRepository = showRepository;
        this.userRepository = userRepository;
    }

    // Купівля / бронювання квитка (потрібна авторизація)
    @PostMapping
    public ResponseEntity<?> buyTicket(
            @RequestBody TicketRequest request,
            Principal principal
    ) {
        // беремо поточного користувача
        User user = userRepository
                .findByUsername(principal.getName())
                .orElseThrow();

        // шукаємо виставу
        Show show = showRepository
                .findById(request.getShowId())
                .orElse(null);

        if (show == null) {
            return ResponseEntity.badRequest()
                    .body(Map.of("message", "Виставу не знайдено"));
        }

        // перевірка, чи місце вже зайняте
        if (ticketRepository.existsByShowIdAndSeatNumber(
                request.getShowId(),
                request.getSeatNumber()
        )) {
            return ResponseEntity.badRequest()
                    .body(Map.of("message", "Це місце вже зайняте"));
        }

        // створюємо квиток
        Ticket ticket = new Ticket();
        ticket.setUser(user);
        ticket.setShow(show);
        ticket.setSeatNumber(request.getSeatNumber());
        ticket.setPrice(show.getPrice());

        ticketRepository.save(ticket);

        return ResponseEntity.ok(
                Map.of("message", "Квиток заброньовано успішно")
        );
    }

    // Перегляд своїх квитків
    @GetMapping("/my")
    public List<Ticket> getMyTickets(Principal principal) {
        return ticketRepository.findByUserUsername(principal.getName());
    }
}
