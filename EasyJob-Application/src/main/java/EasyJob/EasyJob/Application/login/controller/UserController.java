package EasyJob.EasyJob.Application.login.controller;

import EasyJob.EasyJob.Application.dto.UserRegisterRequest;
import EasyJob.EasyJob.Application.login.entity.User;
import EasyJob.EasyJob.Application.login.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("api")
@CrossOrigin("*")
public class UserController {

    private final UserService userService;

    @Autowired
    public UserController(UserService userService) {
        this.userService = userService;
    }

    //Register function
    @PostMapping("/register")
    public ResponseEntity<String> register (@RequestBody UserRegisterRequest registerRequest){
        userService.registerUser(registerRequest);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body("User registered successfully.");
    }

    //Login function
    @PostMapping("/login")
    public ResponseEntity<String> login (@RequestBody Map<String,String> body){
        String email = body.get("email");
        String password = body.get("password");

        Optional<User> userOptional = userService.login(email,password);

        if (userOptional.isPresent()){
            return ResponseEntity.ok("Login Successfully.");
        } else {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Email or password is invalid.");
        }
    }
}
