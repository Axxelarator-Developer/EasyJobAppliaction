package EasyJob.EasyJob.Application.controller;

import EasyJob.EasyJob.Application.dto.FreelanceApplicationRequest;
import EasyJob.EasyJob.Application.admin.service.FreelancerApplicationService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class FreelancerApplicationController {

    private final FreelancerApplicationService applicationService;

    public FreelancerApplicationController(FreelancerApplicationService applicationService){
        this.applicationService = applicationService;
    }

    @PostMapping("/freelancer/apply")
    public ResponseEntity<?> apply(@RequestBody FreelanceApplicationRequest request){
        try {
            applicationService.apply(request);
            return ResponseEntity.ok("Freelancer application submitted successfully");
        }catch (RuntimeException e){
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}
