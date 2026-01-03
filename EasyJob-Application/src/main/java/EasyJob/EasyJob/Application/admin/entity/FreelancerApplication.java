package EasyJob.EasyJob.Application.entity;

import EasyJob.EasyJob.Application.login.entity.User;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "Freelancer_Application")
public class FreelancerApplication {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long freelance_id;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id",nullable = false)
    @JsonManagedReference
    private User user;

    @Column(columnDefinition = "TEXT")
    private String skills;

    public enum ApplicationStatus{
        PENDING,
        APPROVED,
        REJECTED
    }

    public FreelancerApplication() {
    }

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ApplicationStatus status = ApplicationStatus.PENDING;

    @Column(name = "request_when",updatable = false)
    private LocalDateTime request_when = LocalDateTime.now();

    public FreelancerApplication(Long freelance_id, User user, String skills, ApplicationStatus status, LocalDateTime request_when) {
        this.freelance_id = freelance_id;
        this.user = user;
        this.skills = skills;
        this.status = status;
        this.request_when = request_when;
    }

    public Long getFreelance_id() {
        return freelance_id;
    }

    public void setFreelance_id(Long freelance_id) {
        this.freelance_id = freelance_id;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public String getSkills() {
        return skills;
    }

    public void setSkills(String skills) {
        this.skills = skills;
    }

    public ApplicationStatus getStatus() {
        return status;
    }

    public void setStatus(ApplicationStatus status) {
        this.status = status;
    }

    public LocalDateTime getRequest_when() {
        return request_when;
    }

    public void setRequest_when(LocalDateTime request_when) {
        this.request_when = request_when;
    }
}
