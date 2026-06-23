package volunteer;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/volunteers/{volunteerId}/applications")
public class VolunteerApplicationFormController {

    private final VolunteerApplicationFormService applicationService;

    public VolunteerApplicationFormController(
            VolunteerApplicationFormService applicationService
    ) {
        this.applicationService = applicationService;
    }

    @PostMapping
    public ResponseEntity<VolunteerApplicationForm> createApplication(
            @PathVariable Integer volunteerId,
            @RequestBody VolunteerApplicationForm request
    ) {
        Optional<VolunteerApplicationForm> result =
                applicationService.create(volunteerId, request);

        if (result.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(result.get());
    }

    @GetMapping
    public List<VolunteerApplicationForm> getApplications(
            @PathVariable Integer volunteerId
    ) {
        return applicationService.findByVolunteerId(volunteerId);
    }
}