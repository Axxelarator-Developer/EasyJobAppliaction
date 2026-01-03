package EasyJob.EasyJob.Application.profile;

import EasyJob.EasyJob.Application.login.entity.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api")
@CrossOrigin("*")
public class ProfileController {

    private final ProfileService profileService;

    @Autowired
    public ProfileController(ProfileService profileService){
        this.profileService = profileService;
    }

    //Get user profile function.
    @GetMapping("/profile")
    public ResponseEntity<?> getProfile(@RequestParam String email){
        Optional<User> userEntityOptional = profileService.getProfile(email);

        if (userEntityOptional.isPresent()){
            User user = userEntityOptional.get();
            user.setPassword(null);
            return ResponseEntity.ok(user);
        }

        return ResponseEntity.status(HttpStatus.NOT_FOUND).body("User not found");
    }

    @PutMapping("/update")
    public ResponseEntity<String> updateUsername(@RequestBody Map<String,String> body){
        String email = body.get("email");
        String currentPassword = body.get("currentPassword");
        String newUsername = body.get("newUsername");
        String newTelephoneNumber = body.get("newTelephoneNumber");

        try {
            profileService.updateUsername(email,currentPassword,newUsername,newTelephoneNumber);
            return ResponseEntity.ok("Username updated successfully.");
        } catch (RuntimeException e){
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}
