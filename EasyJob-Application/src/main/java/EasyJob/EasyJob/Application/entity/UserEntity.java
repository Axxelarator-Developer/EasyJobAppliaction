package EasyJob.EasyJob.Application.entity;
import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "users")
public class UserEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column (unique = true,nullable = false)
    private String email;

    @Column (unique = true,nullable = false,length = 50)
    private String username;

    @Column(nullable = false)
    private String password;

    private String roles;
    private String telephonenumber;
    private LocalDateTime createWhen = LocalDateTime.now();

    public UserEntity(){
    }

    public UserEntity(Long id, String email, String username, String password, String roles,String telephonenumber, LocalDateTime createWhen) {
        this.id = id;
        this.email = email;
        this.username = username;
        this.password = password;
        this.roles = roles;
        this.telephonenumber = telephonenumber;
        this.createWhen = createWhen;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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

    public String getRoles() {
        return roles;
    }

    public void setRoles(String roles) {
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
}
