package com.sk.spring.finalexam.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import com.sk.spring.finalexam.model.Reservation;

public interface ReservationRepository extends MongoRepository<Reservation, String> {}