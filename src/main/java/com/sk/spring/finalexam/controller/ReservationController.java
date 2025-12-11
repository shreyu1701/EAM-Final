package com.sk.spring.finalexam.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.sk.spring.finalexam.model.Reservation;
import com.sk.spring.finalexam.repository.ReservationRepository;

import org.springframework.web.bind.annotation.*;

import java.io.File;
import java.util.List;

@RestController
@RequestMapping("/api/reservations")
public class ReservationController {

    private final ReservationRepository repo;
    private final ObjectMapper mapper = new ObjectMapper();

    public ReservationController(ReservationRepository repo) {
        this.repo = repo;  
    }

    @GetMapping
    public List<Reservation> getAll() {
        return repo.findAll();
    }

    @PostMapping
    public Reservation create(@RequestBody Reservation r) {
    	try {
           
            String jsonString = mapper.writerWithDefaultPrettyPrinter().writeValueAsString(r);
            File outputFile = new File("src/main/resources/json/reservation_" + System.currentTimeMillis() + ".json");
            mapper.writerWithDefaultPrettyPrinter().writeValue(outputFile, r);
            System.out.println("JSON file created at: " + outputFile.getAbsolutePath());

        } catch (Exception e) {
            System.out.println("Error writing JSON file: " + e.getMessage());
        }
        return repo.save(r);
    }

    @PutMapping("/{id}")
    public Reservation update(@PathVariable String id, @RequestBody Reservation r) {
        r.setId(id);
        return repo.save(r);
    }
}
