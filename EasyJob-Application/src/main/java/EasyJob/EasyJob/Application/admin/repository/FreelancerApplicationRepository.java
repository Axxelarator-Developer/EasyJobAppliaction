package EasyJob.EasyJob.Application.repository;

import EasyJob.EasyJob.Application.entity.FreelancerApplication;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface FreelancerApplicationRepository extends JpaRepository<FreelancerApplication, Long> {
    List<FreelancerApplication> findByStatus (FreelancerApplication.ApplicationStatus status);
}
