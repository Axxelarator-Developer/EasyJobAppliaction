package EasyJob.EasyJob.Application.service;

import EasyJob.EasyJob.Application.dto.FreelanceApplicationRequest;
import EasyJob.EasyJob.Application.entity.FreelancerApplication;
import EasyJob.EasyJob.Application.login.entity.User;
import EasyJob.EasyJob.Application.repository.FreelancerApplicationRepository;
import EasyJob.EasyJob.Application.login.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class FreelancerApplicationService {

    private final UserRepository userRepository;
    private final FreelancerApplicationRepository freelancerApplicationRepository;

    public FreelancerApplicationService(UserRepository userRepository,
                                        FreelancerApplicationRepository applicationRepository){
        this.userRepository = userRepository;
        this.freelancerApplicationRepository = applicationRepository;
    }

    public void apply(FreelanceApplicationRequest request){
        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (user.getUser_id() == null){
            throw new RuntimeException("User ID is null, cannot assign to FreelancerApplication");
        }

        if (user.getFreelancerApplication() != null){
            throw new RuntimeException("You have already submitted a freelancer application");
        }

        FreelancerApplication application = new FreelancerApplication(
                null,
                user,
                request.getSkills(),
                FreelancerApplication.ApplicationStatus.PENDING,
                LocalDateTime.now()
        );
        application.setStatus(FreelancerApplication.ApplicationStatus.PENDING);

        freelancerApplicationRepository.save(application);
    }
}
