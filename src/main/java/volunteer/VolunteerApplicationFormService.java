package volunteer;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class VolunteerApplicationFormService {

    private final VolunteerRepository volunteerRepository;
    private final VolunteerApplicationFormRepository applicationRepository;

    public VolunteerApplicationFormService(
            VolunteerRepository volunteerRepository,
            VolunteerApplicationFormRepository applicationRepository
    ) {
        this.volunteerRepository = volunteerRepository;
        this.applicationRepository = applicationRepository;
    }

    public Optional<VolunteerApplicationForm> create(
            Integer volunteerId,
            VolunteerApplicationForm request
    ) {
        Optional<Volunteer> volunteerResult =
                volunteerRepository.findById(volunteerId);

        if (volunteerResult.isEmpty()) {
            return Optional.empty();
        }

        Volunteer volunteer = volunteerResult.get();

        request.setId(null);
        request.setVolunteer(volunteer);
        request.setStatus("APPLIED");

        VolunteerApplicationForm savedApplication =
                applicationRepository.save(request);

        return Optional.of(savedApplication);
    }

    public List<VolunteerApplicationForm> findByVolunteerId(
            Integer volunteerId
    ) {
        return applicationRepository.findByVolunteerId(volunteerId);
    }
}