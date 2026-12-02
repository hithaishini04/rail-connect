package railconnect.controller;

import railconnect.entity.TrainSchedule;
import railconnect.entity.Train;
import railconnect.repository.TrainScheduleRepository;
import railconnect.repository.TrainRepository;

import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/schedules")
@CrossOrigin
public class TrainScheduleController {

    private final TrainScheduleRepository scheduleRepository;
    private final TrainRepository trainRepository;

    public TrainScheduleController(
            TrainScheduleRepository scheduleRepository,
            TrainRepository trainRepository) {
        this.scheduleRepository = scheduleRepository;
        this.trainRepository = trainRepository;
    }

    @GetMapping("/search")
    public List<ScheduleSearchResponse> searchSchedules(
            @RequestParam String source,
            @RequestParam String destination,
            @RequestParam String date) {

        LocalDate journeyDate = LocalDate.parse(date);

        List<TrainSchedule> schedules =
                scheduleRepository
                .findBySourceStationAndDestinationStationAndJourneyDate(
                        source, destination, journeyDate);

        return schedules.stream().map(schedule -> {

            Train train = trainRepository.findById(schedule.getTrainId())
                    .orElseThrow(() ->
                            new RuntimeException("Train not found"));

            return new ScheduleSearchResponse(
                    schedule.getScheduleId(),
                    train.getTrainName(),
                    train.getTrainNumber(),
                    schedule.getSourceStation(),
                    schedule.getDestinationStation(),
                    schedule.getJourneyDate(),
                    schedule.getDepartureTime(),
                    schedule.getArrivalTime(),
                    schedule.getAvailableSeats(),
                    schedule.getFare()
            );

        }).collect(Collectors.toList());
    }
}