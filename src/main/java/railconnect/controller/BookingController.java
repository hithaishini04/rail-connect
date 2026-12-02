package railconnect.controller;

import railconnect.entity.Booking;
import railconnect.service.BookingService;

import org.springframework.web.bind.annotation.*;
import java.util.Optional;
import java.util.List;

@RestController
@RequestMapping("/api/bookings")
@CrossOrigin
public class BookingController {

    private final BookingService bookingService;

    public BookingController(BookingService bookingService) {
        this.bookingService = bookingService;
    }

    @GetMapping("/{pnr}")
    public Optional<Booking> getBooking(@PathVariable String pnr) {
        return bookingService.getBookingByPnr(pnr);
    }

    @PostMapping
    public Booking createBooking(@RequestBody BookingRequest request) {
        return bookingService.createBooking(
                request.getPassengerName(),
                request.getPassengerAge(),
                request.getPassengerGender(),
                request.getScheduleId()
        );
    }

    @GetMapping("/history/{userId}")
    public List<Booking> getBookingHistory(
            @PathVariable int userId) {
        return bookingService.getBookingHistory(userId);
    }

    @PutMapping("/cancel/{pnr}")
public Booking cancelBooking(@PathVariable String pnr) {
    return bookingService.cancelBooking(pnr);
    }
}