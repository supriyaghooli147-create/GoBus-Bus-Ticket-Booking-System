package com.example.busbooking.config;

import com.example.busbooking.model.Bus;
import com.example.busbooking.repository.BusRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import java.time.LocalTime;

@Configuration
public class DataLoader {
    @Bean
    CommandLineRunner loadBuses(BusRepository repo) {
        return args -> {
            if (repo.count()==0) {
                repo.save(new Bus("GreenLine Travels","KA-01-AB-1201","Bengaluru","Mysuru",LocalTime.of(7,30),LocalTime.of(10,45),36,450,"AC Seater"));
                repo.save(new Bus("Royal Express","KA-05-CD-2234","Bengaluru","Mysuru",LocalTime.of(9,0),LocalTime.of(12,15),40,550,"AC Sleeper"));
                repo.save(new Bus("CityLink","KA-03-EF-7788","Bengaluru","Chennai",LocalTime.of(21,0),LocalTime.of(5,30),30,850,"AC Sleeper"));
                repo.save(new Bus("National Travels","TN-09-GH-8899","Mysuru","Bengaluru",LocalTime.of(16,0),LocalTime.of(19,15),36,400,"Non AC Seater"));
                repo.save(new Bus("Sunrise Bus","KA-02-JK-5566","Bengaluru","Hyderabad",LocalTime.of(20,30),LocalTime.of(7,0),32,1100,"AC Sleeper"));
            }
        };
    }
}
