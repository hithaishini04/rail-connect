package railconnect.controller;
import railconnect.entity.Booking;
import railconnect.repository.BookingRepository;

import railconnect.entity.Train;
import railconnect.entity.TrainSchedule;
import railconnect.repository.TrainRepository;
import railconnect.repository.TrainScheduleRepository;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/admin")
@CrossOrigin
public class AdminController {
    private final BookingRepository bookingRepository;

    private final TrainRepository trainRepository;
    private final TrainScheduleRepository scheduleRepository;

    public AdminController(
        TrainRepository trainRepository,
        TrainScheduleRepository scheduleRepository,
        BookingRepository bookingRepository) {

    this.trainRepository = trainRepository;
    this.scheduleRepository = scheduleRepository;
    this.bookingRepository = bookingRepository;
}

    @GetMapping("/trains")
    public List<Train> getAllTrains() {
        return trainRepository.findAll();
    }

    @PostMapping("/trains")
    public Train addTrain(@RequestBody Train train) {
        return trainRepository.save(train);
    }

    @PostMapping("/schedules")
    public TrainSchedule addSchedule(
            @RequestBody TrainSchedule schedule) {

        schedule.setAvailableSeats(schedule.getTotalSeats());

        return scheduleRepository.save(schedule);
    }

    @GetMapping("/bookings")
    public List<Booking> getAllBookings() {
    return bookingRepository.findAll();
    }
}
