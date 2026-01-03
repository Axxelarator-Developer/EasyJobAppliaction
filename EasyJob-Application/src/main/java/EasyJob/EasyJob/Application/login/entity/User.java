package EasyJob.EasyJob.Application.login.entity;
import EasyJob.EasyJob.Application.admin.entity.FreelancerApplication;
import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "users")
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long user_id;

    @Column (unique = true,nullable = false)
    private String email;

    @Column (unique = true,nullable = false,length = 50)
    private String username;

    @Column(nullable = false)
    private String password;

    @Enumerated(EnumType.STRING)
    private Role roles;
    private String telephonenumber;
    private LocalDateTime createWhen = LocalDateTime.now();

    @OneToOne(mappedBy = "user", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonBackReference
    private FreelancerApplication freelancerApplication;

    public User(){
    }

    public void setRole(Role role) {
    }

    public enum Role{
        ADMIN,
        EMPLOYER,
        FREELANCER
    }

    public User(Long user_id, String email, String username, String password, Role roles, String telephonenumber, LocalDateTime createWhen) {
        this.user_id = user_id;
        this.email = email;
        this.username = username;
        this.password = password;
        this.roles = roles;
        this.telephonenumber = telephonenumber;
        this.createWhen = createWhen;
    }

    public Long getUser_id() {
        return user_id;
    }

    public void setUser_id(Long user_id) {
        this.user_id = user_id;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public Role getRoles() {
        return roles;
    }

    public void setRoles(Role roles) {
        this.roles = roles;
    }

    public String getTelephonenumber() {
        return telephonenumber;
    }

    public void setTelephonenumber(String telephonenumber) {
        this.telephonenumber = telephonenumber;
    }

    public LocalDateTime getCreateWhen() {
        return createWhen;
    }

    public void setCreateWhen(LocalDateTime createWhen) {
        this.createWhen = createWhen;
    }

    public FreelancerApplication getFreelancerApplication() {
        return freelancerApplication;
    }

    public void setFreelancerApplication(FreelancerApplication freelancerApplication) {
        this.freelancerApplication = freelancerApplication;
    }
}
