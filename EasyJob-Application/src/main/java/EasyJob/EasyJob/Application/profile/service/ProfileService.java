package EasyJob.EasyJob.Application.profile;

import EasyJob.EasyJob.Application.login.entity.User;
import EasyJob.EasyJob.Application.login.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class ProfileService {

    public final UserRepository userRepository;


    @Autowired
    public ProfileService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    //🟢 Pull profile user.
    public Optional<User> getProfile(String email) {
        return userRepository.findByEmail(email);
    }

    //🟢 Update username by password.
    public void updateUsername(String email,String currentPassword,String newUsername,String newTelephone){
        User user = userRepository.findByEmail(email)
                .orElseThrow(()-> new RuntimeException("User not found"));

        if (!user.getPassword().equals(currentPassword)){
            throw new RuntimeException("Invalid password");
        }

        user.setUsername(newUsername);
        userRepository.save(user);
    }
}