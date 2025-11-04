package EasyJob.EasyJob.Application.service;

import EasyJob.EasyJob.Application.dto.UserRegisterRequest;
import EasyJob.EasyJob.Application.entity.UserEntity;
import EasyJob.EasyJob.Application.repository.UserRepository;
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
    public UserEntity registerUser(UserRegisterRequest registerRequest){
        UserEntity user = new UserEntity();

        user.setEmail(registerRequest.getEmail());
        user.setUsername(registerRequest.getUsername());
        user.setPassword(registerRequest.getPassword());
        user.setTelephonenumber(registerRequest.getTelephonenumber());
        user.setRoles("USER");
        user.setCreateWhen(LocalDateTime.now());

        return userRepository.save(user);
    }

    //🟢 Search for email and username.
    public Optional<UserEntity> findByEmail(String email){
        return userRepository.findByEmail(email);
    }
    public Optional<UserEntity> findByUsername(String username){
        return userRepository.findByUsername(username);
    }

    //🟢 Verify function to login.
    public Optional<UserEntity> login(String email, String password){
        Optional<UserEntity> userOptional = userRepository.findByEmail(email);

        if (userOptional.isPresent()){
            UserEntity userEmail = userOptional.get();

            if (userEmail.getPassword().equals(password)){
                return Optional.of(userEmail);
            }
        }
        return Optional.empty();
    }
}
