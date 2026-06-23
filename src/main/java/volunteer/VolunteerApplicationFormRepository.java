package volunteer;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface VolunteerApplicationFormRepository
        extends JpaRepository<VolunteerApplicationForm, Integer> {

    List<VolunteerApplicationForm> findByVolunteerId(Integer volunteerId);
}