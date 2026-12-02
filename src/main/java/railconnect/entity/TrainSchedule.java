package railconnect.entity;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Table(name = "train_schedules")
public class TrainSchedule {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "schedule_id")
    private int scheduleId;

    @Column(name = "train_id")
    private int trainId;

    @Column(name = "journey_date")
    private LocalDate journeyDate;

    @Column(name = "source_station")
    private String sourceStation;

    @Column(name = "destination_station")
    private String destinationStation;

    @Column(name = "departure_time")
    private LocalTime departureTime;

    @Column(name = "arrival_time")
    private LocalTime arrivalTime;

    @Column(name = "total_seats")
    private int totalSeats;

    @Column(name = "available_seats")
    private int availableSeats;

    private double fare;

    public int getScheduleId() {
        return scheduleId;
    }

    public int getTrainId() {
        return trainId;
    }

    public LocalDate getJourneyDate() {
        return journeyDate;
    }

    public String getSourceStation() {
        return sourceStation;
    }

    public String getDestinationStation() {
        return destinationStation;
    }

    public LocalTime getDepartureTime() {
        return departureTime;
    }

    public LocalTime getArrivalTime() {
        return arrivalTime;
    }

    public int getTotalSeats() {
        return totalSeats;
    }

    public int getAvailableSeats() {
        return availableSeats;
    }

    public void setAvailableSeats(int availableSeats) {
        this.availableSeats = availableSeats;
    }

    public double getFare() {
        return fare;
    }

    public void setTrainId(int trainId) {
    this.trainId = trainId;
}

public void setJourneyDate(LocalDate journeyDate) {
    this.journeyDate = journeyDate;
}

public void setSourceStation(String sourceStation) {
    this.sourceStation = sourceStation;
}

public void setDestinationStation(String destinationStation) {
    this.destinationStation = destinationStation;
}

public void setDepartureTime(LocalTime departureTime) {
    this.departureTime = departureTime;
}

public void setArrivalTime(LocalTime arrivalTime) {
    this.arrivalTime = arrivalTime;
}

public void setTotalSeats(int totalSeats) {
    this.totalSeats = totalSeats;
}

public void setFare(double fare) {
    this.fare = fare;
}
}