
package railconnect.service;

import railconnect.entity.Train;
import railconnect.repository.TrainRepository;

import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class TrainService {

    private final TrainRepository trainRepository;

    public TrainService(TrainRepository trainRepository) {
        this.trainRepository = trainRepository;
    }

    public List<Train> getAllTrains() {
        return trainRepository.findAll();
    }
}
