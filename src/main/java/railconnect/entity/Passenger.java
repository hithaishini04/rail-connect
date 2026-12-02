
package railconnect.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "passengers")
public class Passenger {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "passenger_id")
    private int passengerId;

    @Column(name = "booking_id")
    private int bookingId;

    @Column(name = "passenger_name")
    private String passengerName;

    private int age;

    private String gender;

    public void setBookingId(int bookingId) {
        this.bookingId = bookingId;
    }

    public void setPassengerName(String passengerName) {
        this.passengerName = passengerName;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }
}
