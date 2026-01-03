package EasyJob.EasyJob.Application.controller;

import EasyJob.EasyJob.Application.admin.entity.FreelancerApplication;
import EasyJob.EasyJob.Application.admin.service.AdminService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin/freelancer-applications")
public class AdminController {

    private final AdminService adminService;

    public AdminController(AdminService adminService) {
        this.adminService = adminService;
    }

    @GetMapping
    public ResponseEntity<List<FreelancerApplication>> getAllPending() {
        return ResponseEntity.ok(adminService.getPendingApplications());
    }

    @PostMapping("/{id}/approve")
    public ResponseEntity<String> approve(@PathVariable Long id) {
        adminService.approveApplication(id);
        return ResponseEntity.ok("Application approved successfully");
    }

    @PostMapping("/{id}/reject")
    public ResponseEntity<String> reject(@PathVariable Long id) {
        adminService.rejectApplication(id);
        return ResponseEntity.ok("Application rejected successfully");
    }
}
