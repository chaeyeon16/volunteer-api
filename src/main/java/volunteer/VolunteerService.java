package volunteer;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class VolunteerService {

    private final VolunteerRepository volunteerRepository;

    public VolunteerService(VolunteerRepository volunteerRepository) {
        this.volunteerRepository = volunteerRepository;
    }

    public List<Volunteer> findAll() {
        return volunteerRepository.findAll();
    }

    public Optional<Volunteer> findById(Integer id) {
        return volunteerRepository.findById(id);
    }

    public Volunteer create(Volunteer volunteer) {
        volunteer.setId(null);
        return volunteerRepository.save(volunteer);
    }

    public Optional<Volunteer> update(
            Integer id,
            Volunteer request
    ) {
        Optional<Volunteer> result =
                volunteerRepository.findById(id);

        if (result.isEmpty()) {
            return Optional.empty();
        }

        Volunteer volunteer = result.get();
        volunteer.setTitle(request.getTitle());
        volunteer.setLocation(request.getLocation());
        volunteer.setRecruiting(request.isRecruiting());

        Volunteer savedVolunteer =
                volunteerRepository.save(volunteer);

        return Optional.of(savedVolunteer);
    }

    public boolean delete(Integer id) {
        if (!volunteerRepository.existsById(id)) {
            return false;
        }

        volunteerRepository.deleteById(id);
        return true;
    }
}