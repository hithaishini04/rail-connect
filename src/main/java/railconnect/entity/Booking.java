package railconnect.entity;
import jakarta.persistence.*;
@Entity
@Table(name = "bookings")
public class Booking 
{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "booking_id")
    private int bookingId;

    private String pnr;

    @Column(name = "user_id")
    private int userId;

    @Column(name = "schedule_id")
    private int scheduleId;

    @Column(name = "seats_booked")
    private int seatsBooked;

    @Column(name = "total_amount")
    private double totalAmount;

    @Column(name = "booking_status")
    private String bookingStatus;

    public String getPnr() {
        return pnr;
    }

    public int getSeatsBooked() {
        return seatsBooked;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public String getBookingStatus() {
        return bookingStatus;
    }

    public void setPnr(String pnr) {
        this.pnr = pnr;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public void setScheduleId(int scheduleId) {
        this.scheduleId = scheduleId;
    }

    public void setSeatsBooked(int seatsBooked) {
        this.seatsBooked = seatsBooked;
    }

    public void setTotalAmount(double totalAmount) {
        this.totalAmount = totalAmount;
    }

    public void setBookingStatus(String bookingStatus) {
        this.bookingStatus = bookingStatus;
    }

    public int getBookingId() {
    return bookingId;
    }

    public int getScheduleId() {
    return scheduleId;
    }
}
