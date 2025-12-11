package com.sk.spring.finalexam.controller;


import com.sk.spring.finalexam.model.Reservation;
import com.sk.spring.finalexam.repository.ReservationRepository;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class WebController {

    private final ReservationRepository repo;

    public WebController(ReservationRepository repo) {
        this.repo = repo;
    }

    @GetMapping("/")
    public String loadForm() {
        return "reservation_form";
    }

    @PostMapping("/submitReservation")
    public String submit(Reservation reservation, Model model) {

        repo.save(reservation);

        model.addAttribute("reservation", reservation);

        return "reservation_success";
    }
}
