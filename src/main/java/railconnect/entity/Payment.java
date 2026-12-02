package railconnect.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "payments")
public class Payment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "payment_id")
    private int paymentId;

    @Column(name = "booking_id")
    private int bookingId;

    @Column(name = "payment_method")
    private String paymentMethod;

    @Column(name = "payment_amount")
    private double paymentAmount;

    @Column(name = "payment_status")
    private String paymentStatus;

    public int getPaymentId() {
        return paymentId;
    }
    
    public double getPaymentAmount() {
    return paymentAmount;
    }

    public int getBookingId() {
        return bookingId;
    }

    public void setBookingId(int bookingId) {
        this.bookingId = bookingId;
    }

    public void setPaymentMethod(String paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    public void setPaymentAmount(double paymentAmount) {
        this.paymentAmount = paymentAmount;
    }

    public void setPaymentStatus(String paymentStatus) {
        this.paymentStatus = paymentStatus;
    }

    public String getPaymentStatus() {
        return paymentStatus;
    }
}