package EasyJob.EasyJob.Application.login.service;

import EasyJob.EasyJob.Application.dto.UserRegisterRequest;
import EasyJob.EasyJob.Application.login.entity.User;
import EasyJob.EasyJob.Application.login.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Optional;

@Service
public class UserService {

    //Declare variable of fields in UserService. Using final for declare one time and avoid create new avoid and using UserRepository again.
    private final UserRepository userRepository;

    //Pull a function from UserRepository to use.
    @Autowired
    public UserService(UserRepository userRepository){
        this.userRepository = userRepository;
    }

    //🟢 Register function.
    public User registerUser(UserRegisterRequest registerRequest){
        User user = new User();

        user.setEmail(registerRequest.getEmail());
        user.setUsername(registerRequest.getUsername());
        user.setPassword(registerRequest.getPassword());
        user.setTelephonenumber(registerRequest.getTelephonenumber());
        user.setRoles(User.Role.EMPLOYER);
        user.setCreateWhen(LocalDateTime.now());

        return userRepository.save(user);
    }

    //🟢 Search for email and username.
    public Optional<User> findByEmail(String email){
        return userRepository.findByEmail(email);
    }
    public Optional<User> findByUsername(String username){
        return userRepository.findByUsername(username);
    }

    //🟢 Verify function to login.
    public Optional<User> login(String email, String password){
        Optional<User> userOptional = userRepository.findByEmail(email);

        if (userOptional.isPresent()){
            User userEmail = userOptional.get();

            if (userEmail.getPassword().equals(password)){
                return Optional.of(userEmail);
            }
        }
        return Optional.empty();
    }
}
