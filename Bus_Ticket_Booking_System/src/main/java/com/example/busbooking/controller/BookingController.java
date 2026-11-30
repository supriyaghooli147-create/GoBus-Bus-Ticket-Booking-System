
package com.example.busbooking.controller;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.example.busbooking.model.Booking;
import com.example.busbooking.model.Bus;
import com.example.busbooking.repository.BookingRepository;
import com.example.busbooking.repository.BusRepository;

@Controller
public class BookingController {

    private final BusRepository busRepository;
    private final BookingRepository bookingRepository;

    public BookingController(
            BusRepository busRepository,
            BookingRepository bookingRepository) {

        this.busRepository = busRepository;
        this.bookingRepository = bookingRepository;
    }

    // Home Page
    @GetMapping("/")
    public String home(Model model) {

        model.addAttribute("buses", busRepository.findAll());

        return "index";
    }

    // Search Buses
    @GetMapping("/search")
    public String search(
            @RequestParam String source,
            @RequestParam String destination,
            Model model) {

        model.addAttribute("source", source);
        model.addAttribute("destination", destination);

        model.addAttribute(
                "buses",
                busRepository.findBySourceIgnoreCaseAndDestinationIgnoreCase(
                        source.trim(),
                        destination.trim()
                )
        );

        return "results";
    }

    // Display Bus Details and Available Seats
    @GetMapping("/bus/{id}")
    public String busDetails(
            @PathVariable Long id,
            Model model,
            RedirectAttributes redirect) {

        Optional<Bus> optionalBus = busRepository.findById(id);

        if (optionalBus.isEmpty()) {
            redirect.addFlashAttribute("error", "Bus not found.");
            return "redirect:/";
        }

        Bus bus = optionalBus.get();

        Set<String> bookedSeats = bookingRepository.findByBus(bus)
                .stream()
                .flatMap(booking ->
                        Arrays.stream(booking.getSeatNumbers().split(","))
                )
                .collect(Collectors.toSet());

        List<Integer> seats = new ArrayList<>();

        for (int i = 1; i <= bus.getTotalSeats(); i++) {
            seats.add(i);
        }

        model.addAttribute("bus", bus);
        model.addAttribute("bookedSeats", bookedSeats);
        model.addAttribute("seats", seats);

        return "seats";
    }

    // Book Selected Seats
    @PostMapping("/book/{id}")
    public String book(
            @PathVariable Long id,
            @RequestParam String passengerName,
            @RequestParam String email,
            @RequestParam String phone,
            @RequestParam(required = false) List<Integer> seat,
            RedirectAttributes redirect) {

        Optional<Bus> optionalBus = busRepository.findById(id);

        if (optionalBus.isEmpty()) {
            redirect.addFlashAttribute("error", "Bus not found.");
            return "redirect:/";
        }

        Bus bus = optionalBus.get();

        // Validate passenger details
        if (passengerName == null || passengerName.isBlank()
                || email == null || email.isBlank()
                || phone == null || !phone.matches("\\d{10}")) {

            redirect.addFlashAttribute(
                    "error",
                    "Enter valid passenger details and a 10-digit phone number."
            );

            return "redirect:/bus/" + id;
        }

        // Validate seat selection
        if (seat == null || seat.isEmpty()) {

            redirect.addFlashAttribute(
                    "error",
                    "Please select at least one seat."
            );

            return "redirect:/bus/" + id;
        }

        // Prevent duplicate seat numbers
        Set<Integer> selectedSeats = new HashSet<>(seat);

        if (selectedSeats.size() != seat.size()) {
            redirect.addFlashAttribute(
                    "error",
                    "Duplicate seat selection is not allowed."
            );

            return "redirect:/bus/" + id;
        }

        // Check previously booked seats
        Set<String> alreadyBooked = bookingRepository.findByBus(bus)
                .stream()
                .flatMap(booking ->
                        Arrays.stream(booking.getSeatNumbers().split(","))
                )
                .collect(Collectors.toSet());

        // Validate seat availability
        boolean invalidSeat = selectedSeats.stream().anyMatch(s ->
                s == null
                || s < 1
                || s > bus.getTotalSeats()
                || alreadyBooked.contains(String.valueOf(s))
        );

        if (invalidSeat) {

            redirect.addFlashAttribute(
                    "error",
                    "One or more selected seats are unavailable. Please select again."
            );

            return "redirect:/bus/" + id;
        }

        // Prepare seat numbers
        String seatNumbers = selectedSeats.stream()
                .sorted()
                .map(String::valueOf)
                .collect(Collectors.joining(","));

        // Calculate total amount
        double totalAmount = selectedSeats.size() * bus.getFare();

        // Save booking
        Booking booking = new Booking(
                passengerName.trim(),
                email.trim(),
                phone.trim(),
                seatNumbers,
                selectedSeats.size(),
                totalAmount,
                bus
        );

        bookingRepository.save(booking);

        return "redirect:/booking/" + booking.getId();
    }

    // Booking Confirmation
    @GetMapping("/booking/{id}")
    public String confirmation(
            @PathVariable Long id,
            Model model,
            RedirectAttributes redirect) {

        Optional<Booking> optionalBooking = bookingRepository.findById(id);

        if (optionalBooking.isEmpty()) {
            redirect.addFlashAttribute(
                    "error",
                    "Booking not found."
            );

            return "redirect:/";
        }

        model.addAttribute("booking", optionalBooking.get());

        return "confirmation";
    }

    // View Previous Bookings
    @GetMapping("/my-bookings")
    public String myBookings(
            @RequestParam(required = false) String email,
            Model model) {

        List<Booking> bookings;

        if (email == null || email.isBlank()) {
            bookings = Collections.emptyList();
        } else {
            bookings = bookingRepository.findAll()
                    .stream()
                    .filter(booking ->
                            booking.getEmail().equalsIgnoreCase(email.trim())
                    )
                    .toList();
        }

        model.addAttribute("email", email);
        model.addAttribute("bookings", bookings);

        return "my-bookings";
    }
}
