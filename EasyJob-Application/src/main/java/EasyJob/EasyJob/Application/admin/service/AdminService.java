package EasyJob.EasyJob.Application.service;

import EasyJob.EasyJob.Application.entity.FreelancerApplication;
import EasyJob.EasyJob.Application.login.entity.User;
import EasyJob.EasyJob.Application.repository.FreelancerApplicationRepository;
import EasyJob.EasyJob.Application.login.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AdminService {

    private final FreelancerApplicationRepository applicationRepository;
    private final UserRepository userRepository;

    public AdminService(FreelancerApplicationRepository applicationRepository, UserRepository userRepository) {
        this.applicationRepository = applicationRepository;
        this.userRepository = userRepository;
    }

    // ดูทั้งหมดที่ยัง PENDING
    public List<FreelancerApplication> getPendingApplications() {
        return applicationRepository.findByStatus(FreelancerApplication.ApplicationStatus.PENDING);
    }

    // Approve
    public void approveApplication(Long applicationId) {
        FreelancerApplication app = applicationRepository.findById(applicationId)
                .orElseThrow(() -> new RuntimeException("Application not found"));

        app.setStatus(FreelancerApplication.ApplicationStatus.APPROVED);
        applicationRepository.save(app);

        User user = app.getUser();
        user.setRole(User.Role.FREELANCER);
        userRepository.save(user);
    }

    // Reject
    public void rejectApplication(Long applicationId) {
        FreelancerApplication app = applicationRepository.findById(applicationId)
                .orElseThrow(() -> new RuntimeException("Application not found"));

        app.setStatus(FreelancerApplication.ApplicationStatus.REJECTED);
        applicationRepository.save(app);
    }
}
