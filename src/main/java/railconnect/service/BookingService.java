package railconnect.service;

import railconnect.entity.Booking;
import railconnect.entity.Passenger;
import railconnect.entity.TrainSchedule;

import railconnect.repository.BookingRepository;
import railconnect.repository.PassengerRepository;
import railconnect.repository.TrainScheduleRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;
import java.util.UUID;
import java.util.List;

@Service
public class BookingService {

    private final BookingRepository bookingRepository;
    private final PassengerRepository passengerRepository;
    private final TrainScheduleRepository scheduleRepository;

    public BookingService(
            BookingRepository bookingRepository,
            PassengerRepository passengerRepository,
            TrainScheduleRepository scheduleRepository) {

        this.bookingRepository = bookingRepository;
        this.passengerRepository = passengerRepository;
        this.scheduleRepository = scheduleRepository;
    }

    public Optional<Booking> getBookingByPnr(String pnr) {
        return bookingRepository.findByPnr(pnr);
    }

    public List<Booking> getBookingHistory(int userId) {
        return bookingRepository.findByUserIdOrderByBookingIdDesc(userId);
    }

    @Transactional
    public Booking createBooking(
            String name, int age, String gender, int scheduleId) {

        TrainSchedule schedule = scheduleRepository.findById(scheduleId)
                .orElseThrow(() ->
                    new RuntimeException("Train schedule not found"));

        if (schedule.getAvailableSeats() < 1) {
            throw new RuntimeException("No seats available");
        }

        Booking booking = new Booking();

        String pnr = "RC" +
                UUID.randomUUID().toString()
                .replace("-", "").substring(0, 10).toUpperCase();

        booking.setPnr(pnr);
        booking.setUserId(1);
        booking.setScheduleId(scheduleId);
        booking.setSeatsBooked(1);
        booking.setTotalAmount(schedule.getFare());
        booking.setBookingStatus("PENDING_PAYMENT");

        Booking savedBooking = bookingRepository.save(booking);

        Passenger passenger = new Passenger();
        passenger.setBookingId(savedBooking.getBookingId());
        passenger.setPassengerName(name);
        passenger.setAge(age);
        passenger.setGender(gender);

        passengerRepository.save(passenger);

        schedule.setAvailableSeats(schedule.getAvailableSeats() - 1);
        scheduleRepository.save(schedule);

        return savedBooking;
    }

    @Transactional
    public Booking cancelBooking(String pnr) {

        Booking booking = bookingRepository.findByPnr(pnr)
                .orElseThrow(() ->
                    new RuntimeException("Booking not found"));

        if ("CANCELLED".equals(booking.getBookingStatus())) {
            throw new RuntimeException("Booking is already cancelled");
        }

        TrainSchedule schedule = scheduleRepository.findById(
                booking.getScheduleId()
        ).orElseThrow(() ->
                new RuntimeException("Schedule not found"));

        booking.setBookingStatus("CANCELLED");

        schedule.setAvailableSeats(
                schedule.getAvailableSeats() + booking.getSeatsBooked()
        );

        scheduleRepository.save(schedule);

        return bookingRepository.save(booking);
    }
}