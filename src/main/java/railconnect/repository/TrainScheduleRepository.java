package railconnect.repository;

import railconnect.entity.TrainSchedule;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.time.LocalDate;

public interface TrainScheduleRepository
        extends JpaRepository<TrainSchedule, Integer> {

    List<TrainSchedule> findBySourceStationAndDestinationStationAndJourneyDate(
            String sourceStation,
            String destinationStation,
            LocalDate journeyDate
    );
}