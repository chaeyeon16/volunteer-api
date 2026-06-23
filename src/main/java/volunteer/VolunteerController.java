package volunteer;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/volunteers")
public class VolunteerController {

    private final VolunteerRepository volunteerRepository;

    public VolunteerController(VolunteerRepository volunteerRepository) {
        this.volunteerRepository = volunteerRepository;
    }

    @GetMapping
    public List<Volunteer> getVolunteers() {
        return volunteerRepository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Volunteer> getVolunteer(@PathVariable Integer id) {
        Optional<Volunteer> volunteer =
                volunteerRepository.findById(id);

        if (volunteer.isPresent()) {
            return ResponseEntity.ok(volunteer.get());
        }

        return ResponseEntity.notFound().build();
    }

    @PostMapping
    public ResponseEntity<Volunteer> createVolunteer(
            @RequestBody Volunteer volunteer
    ) {
        volunteer.setId(null);

        Volunteer savedVolunteer =
                volunteerRepository.save(volunteer);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(savedVolunteer);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Volunteer> updateVolunteer(
            @PathVariable Integer id,
            @RequestBody Volunteer request
    ) {
        Optional<Volunteer> result =
                volunteerRepository.findById(id);

        if (result.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        Volunteer volunteer = result.get();
        volunteer.setTitle(request.getTitle());
        volunteer.setLocation(request.getLocation());
        volunteer.setRecruiting(request.isRecruiting());

        Volunteer savedVolunteer =
                volunteerRepository.save(volunteer);

        return ResponseEntity.ok(savedVolunteer);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteVolunteer(
            @PathVariable Integer id
    ) {
        if (!volunteerRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }

        volunteerRepository.deleteById(id);

        return ResponseEntity.noContent().build();
    }
}