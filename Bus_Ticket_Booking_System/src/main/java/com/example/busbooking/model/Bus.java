package com.example.busbooking.model;

import jakarta.persistence.*;
import java.time.LocalTime;

@Entity
public class Bus {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String operatorName;
    private String busNumber;
    private String source;
    private String destination;
    private LocalTime departureTime;
    private LocalTime arrivalTime;
    private int totalSeats;
    private double fare;
    private String busType;

    public Bus() {}
    public Bus(String operatorName, String busNumber, String source, String destination,
               LocalTime departureTime, LocalTime arrivalTime, int totalSeats, double fare, String busType) {
        this.operatorName=operatorName; this.busNumber=busNumber; this.source=source; this.destination=destination;
        this.departureTime=departureTime; this.arrivalTime=arrivalTime; this.totalSeats=totalSeats;
        this.fare=fare; this.busType=busType;
    }
    public Long getId(){return id;} public String getOperatorName(){return operatorName;}
    public String getBusNumber(){return busNumber;} public String getSource(){return source;}
    public String getDestination(){return destination;} public LocalTime getDepartureTime(){return departureTime;}
    public LocalTime getArrivalTime(){return arrivalTime;} public int getTotalSeats(){return totalSeats;}
    public double getFare(){return fare;} public String getBusType(){return busType;}
    public void setId(Long id){this.id=id;} public void setOperatorName(String v){operatorName=v;}
    public void setBusNumber(String v){busNumber=v;} public void setSource(String v){source=v;}
    public void setDestination(String v){destination=v;} public void setDepartureTime(LocalTime v){departureTime=v;}
    public void setArrivalTime(LocalTime v){arrivalTime=v;} public void setTotalSeats(int v){totalSeats=v;}
    public void setFare(double v){fare=v;} public void setBusType(String v){busType=v;}
}
