package volunteer;

import jakarta.persistence.*;

@Entity
@Table(name = "volunteer_applications")
public class VolunteerApplicationForm {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String applicantName;
    private String phone;
    private String message;
    private String status;

    @ManyToOne
    @JoinColumn(name = "volunteer_id")
    private Volunteer volunteer;

    public VolunteerApplicationForm() {
    }

    public VolunteerApplicationForm(
            Integer id,
            String applicantName,
            String phone,
            String message,
            String status,
            Volunteer volunteer
    ) {
        this.id = id;
        this.applicantName = applicantName;
        this.phone = phone;
        this.message = message;
        this.status = status;
        this.volunteer = volunteer;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getApplicantName() {
        return applicantName;
    }

    public void setApplicantName(String applicantName) {
        this.applicantName = applicantName;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Volunteer getVolunteer() {
        return volunteer;
    }

    public void setVolunteer(Volunteer volunteer) {
        this.volunteer = volunteer;
    }
}