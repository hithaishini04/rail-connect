package railconnect.service;

import railconnect.entity.Payment;
import railconnect.entity.Booking;
import railconnect.repository.PaymentRepository;
import railconnect.repository.BookingRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class PaymentService {

    private final PaymentRepository paymentRepository;
    private final BookingRepository bookingRepository;

    public PaymentService(
            PaymentRepository paymentRepository,
            BookingRepository bookingRepository) {

        this.paymentRepository = paymentRepository;
        this.bookingRepository = bookingRepository;
    }

    @Transactional
    public Payment processPayment(int bookingId, String method) {

        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() ->
                        new RuntimeException("Booking not found"));

        if ("CANCELLED".equals(booking.getBookingStatus())) {
            throw new RuntimeException("Booking is cancelled");
        }

        Payment payment = new Payment();

        payment.setBookingId(bookingId);
        payment.setPaymentMethod(method);
        payment.setPaymentAmount(booking.getTotalAmount());
        payment.setPaymentStatus("SUCCESS");

        Payment savedPayment = paymentRepository.save(payment);

        booking.setBookingStatus("CONFIRMED");
        bookingRepository.save(booking);

        return savedPayment;
    }
}