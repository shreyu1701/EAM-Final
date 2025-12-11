package com.sk.spring.finalexam.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document("reservations")
public class Reservation {

    @Id
    private String id;
    private String firstname;
    private String lastname;
    private int passengers;
    private String travelClass;
    private String travelTime;
    private String travelDate;

    private Customer customer;
    private Payment payment;

    public Reservation() {}

	public Reservation(String id, String firstname, String lastname, int passengers, String travelClass,
			String travelTime, String travelDate, Customer customer, Payment payment) {
		super();
		this.id = id;
		this.firstname = firstname;
		this.lastname = lastname;
		this.passengers = passengers;
		this.travelClass = travelClass;
		this.travelTime = travelTime;
		this.travelDate = travelDate;
		this.customer = customer;
		this.payment = payment;
	}

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getFirstname() {
		return firstname;
	}

	public void setFirstname(String firstname) {
		this.firstname = firstname;
	}

	public String getLastname() {
		return lastname;
	}

	public void setLastname(String lastname) {
		this.lastname = lastname;
	}

	public int getPassengers() {
		return passengers;
	}

	public void setPassengers(int passengers) {
		this.passengers = passengers;
	}

	public String getTravelClass() {
		return travelClass;
	}

	public void setTravelClass(String travelClass) {
		this.travelClass = travelClass;
	}

	public String getTravelTime() {
		return travelTime;
	}

	public void setTravelTime(String travelTime) {
		this.travelTime = travelTime;
	}

	public String getTravelDate() {
		return travelDate;
	}

	public void setTravelDate(String travelDate) {
		this.travelDate = travelDate;
	}

	public Customer getCustomer() {
		return customer;
	}

	public void setCustomer(Customer customer) {
		this.customer = customer;
	}

	public Payment getPayment() {
		return payment;
	}

	public void setPayment(Payment payment) {
		this.payment = payment;
	}

	
   
	
}
