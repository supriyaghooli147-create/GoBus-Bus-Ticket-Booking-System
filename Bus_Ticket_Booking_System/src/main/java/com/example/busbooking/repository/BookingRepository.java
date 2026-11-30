package com.example.busbooking.repository;

import com.example.busbooking.model.Booking;
import com.example.busbooking.model.Bus;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface BookingRepository extends JpaRepository<Booking, Long> {
    List<Booking> findByBus(Bus bus);
}
