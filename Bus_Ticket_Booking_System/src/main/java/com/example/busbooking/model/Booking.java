package com.example.busbooking.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
public class Booking {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String passengerName;
    private String email;
    private String phone;
    private String seatNumbers;
    private int passengerCount;
    private double totalAmount;
    private LocalDateTime bookedAt;
    @ManyToOne(optional=false) private Bus bus;

    public Booking() {}
    public Booking(String passengerName, String email, String phone, String seatNumbers,
                   int passengerCount, double totalAmount, Bus bus) {
        this.passengerName=passengerName; this.email=email; this.phone=phone; this.seatNumbers=seatNumbers;
        this.passengerCount=passengerCount; this.totalAmount=totalAmount; this.bus=bus; this.bookedAt=LocalDateTime.now();
    }
    public Long getId(){return id;} public String getPassengerName(){return passengerName;}
    public String getEmail(){return email;} public String getPhone(){return phone;}
    public String getSeatNumbers(){return seatNumbers;} public int getPassengerCount(){return passengerCount;}
    public double getTotalAmount(){return totalAmount;} public LocalDateTime getBookedAt(){return bookedAt;}
    public Bus getBus(){return bus;}
}
