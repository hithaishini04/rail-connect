package railconnect.controller;

import java.time.LocalDate;
import java.time.LocalTime;

public class ScheduleSearchResponse {

    private int scheduleId;
    private String trainName;
    private String trainNumber;
    private String sourceStation;
    private String destinationStation;
    private LocalDate journeyDate;
    private LocalTime departureTime;
    private LocalTime arrivalTime;
    private int availableSeats;
    private double fare;

    public ScheduleSearchResponse(
            int scheduleId,
            String trainName,
            String trainNumber,
            String sourceStation,
            String destinationStation,
            LocalDate journeyDate,
            LocalTime departureTime,
            LocalTime arrivalTime,
            int availableSeats,
            double fare) {

        this.scheduleId = scheduleId;
        this.trainName = trainName;
        this.trainNumber = trainNumber;
        this.sourceStation = sourceStation;
        this.destinationStation = destinationStation;
        this.journeyDate = journeyDate;
        this.departureTime = departureTime;
        this.arrivalTime = arrivalTime;
        this.availableSeats = availableSeats;
        this.fare = fare;
    }

    public int getScheduleId() { return scheduleId; }
    public String getTrainName() { return trainName; }
    public String getTrainNumber() { return trainNumber; }
    public String getSourceStation() { return sourceStation; }
    public String getDestinationStation() { return destinationStation; }
    public LocalDate getJourneyDate() { return journeyDate; }
    public LocalTime getDepartureTime() { return departureTime; }
    public LocalTime getArrivalTime() { return arrivalTime; }
    public int getAvailableSeats() { return availableSeats; }
    public double getFare() { return fare; }
}