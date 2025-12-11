package com.sk.spring.finalexam.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.sk.spring.finalexam.model.Reservation;
import com.sk.spring.finalexam.repository.ReservationRepository;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.io.File;

@Controller
public class WebController {

    private final ReservationRepository repo;
    private final ObjectMapper mapper = new ObjectMapper();  // Jackson mapper

    public WebController(ReservationRepository repo) {
        this.repo = repo;
    }

    @GetMapping("/")
    public String loadForm() {
        return "reservation_form";
    }

    @PostMapping("/submitReservation")
    public String submit(Reservation reservation, Model model) {

        try {
           
            String fileName = "reservation_" + System.currentTimeMillis() + ".json";

           
            File jsonFile = new File("src/main/resources/json/" + fileName);

          
            mapper.writerWithDefaultPrettyPrinter().writeValue(jsonFile, reservation);

            System.out.println("JSON saved: " + jsonFile.getAbsolutePath());

        } catch (Exception e) {
            System.out.println("ERROR writing JSON file: " + e.getMessage());
        }

      
        repo.save(reservation);

        model.addAttribute("reservation", reservation);

        return "reservation_success";
    }
}
