package com.Controller;

import com.DTO.DashboardStatsResponse;
import com.DTO.RevenueResponse;
import com.Service.AdminService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    @Autowired
    private AdminService adminService;

    @GetMapping("/revenue")
    public ResponseEntity<RevenueResponse> getRevenue(
            @PathVariable Long doctorId,
            @RequestParam LocalDate from,
            @RequestParam LocalDate to
            ){

        return ResponseEntity.ok(adminService.getRevenue(doctorId,from,to));
    }

    @GetMapping("/stats")
    public ResponseEntity<DashboardStatsResponse> getStats(){
        return ResponseEntity.ok(adminService.getStats());
    }
}
