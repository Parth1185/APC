package com.Project.backend.Controller;

import com.Project.backend.Model.Ticket;
import com.Project.backend.Model.User;
import com.Project.backend.Repository.TicketRepository;
import com.Project.backend.Repository.UserRepository;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@CrossOrigin(origins = "http://127.0.0.1:5500", allowCredentials = "true")
@RestController
@RequestMapping("/api/tickets")
public class TicketController {

    @Autowired
    private TicketRepository ticketRepository;

    @Autowired
    private UserRepository userRepository;
    @GetMapping
    public List<Ticket> getAllTickets() {
        return ticketRepository.findAll();
    }
    @PostMapping("/book")
    public ResponseEntity<Map<String, Object>> bookTicket(@Valid @RequestBody Ticket ticket) {
        Map<String, Object> response = new HashMap<>();

        try {
            if (ticket.getUserId() == null || ticket.getUserId().isEmpty()) {
                response.put("success", false);
                response.put("message", "User ID is required");
                return ResponseEntity.badRequest().body(response);
            }

            Optional<User> user = userRepository.findById(ticket.getUserId());
            if (user.isEmpty()) {
                response.put("success", false);
                response.put("message", "Invalid User ID");
                return ResponseEntity.badRequest().body(response);
            }

            Random random = new Random();
            ticket.setSeatNumber(1 + random.nextInt(72));
            String pnr = String.valueOf(1000000000L + (long)(random.nextDouble() * 9000000000L));
            ticket.setPnr(pnr);
            int hour = 5 + random.nextInt(19);
            int minute = random.nextInt(60);
            String departureTime = String.format("%02d:%02d", hour, minute);
            ticket.setFromTime(departureTime);

            Ticket saved = ticketRepository.save(ticket);

            response.put("success", true);
            response.put("ticket", saved);
            return ResponseEntity.ok(response);

        } catch (Exception e) {
            response.put("success", false);
            response.put("message", "Failed to book ticket: " + e.getMessage());
            return ResponseEntity.status(500).body(response);
        }
    }

    @GetMapping("/user/{userId}")
    public List<Ticket> getTicketsByUser(@PathVariable String userId) {
        return ticketRepository.findByUserId(userId);
    }

    @DeleteMapping("/cancel/{id}")
    public ResponseEntity<Map<String, Object>> cancelTicket(@PathVariable String id) {
        Map<String, Object> response = new HashMap<>();
        try {
            ticketRepository.deleteById(id);
            response.put("success", true);
            response.put("message", "Ticket cancelled successfully");
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            response.put("success", false);
            response.put("message", "Failed to cancel ticket: " + e.getMessage());
            return ResponseEntity.status(500).body(response);
        }
    }
}
