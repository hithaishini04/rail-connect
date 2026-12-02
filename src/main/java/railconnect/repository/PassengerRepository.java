
package railconnect.repository;

import railconnect.entity.Passenger;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PassengerRepository
        extends JpaRepository<Passenger, Integer> {

}
