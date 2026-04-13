package com.codingshuttle.projects.Lovable_clone.Controller;


import com.codingshuttle.projects.Lovable_clone.Service.UsageService;
import com.codingshuttle.projects.Lovable_clone.Service.UserService;
import com.codingshuttle.projects.Lovable_clone.dto.subscription.PlanLimitResponse;
import com.codingshuttle.projects.Lovable_clone.dto.subscription.UsageTodayResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping("/api/usage")
@RequiredArgsConstructor
@RestController
public class UsageController {

    private final UsageService usageService;

    @GetMapping("/today")
    public ResponseEntity<UsageTodayResponse> getTodayUsage(){
        Long userId=1L;
        return ResponseEntity.ok(usageService.getTodayUsage(userId));
    }

    public ResponseEntity<PlanLimitResponse> getPlanLimits(){
        Long userId=1L;
        return ResponseEntity.ok(usageService.getCurrentSubscriptionLimitsOfUser(userId));
    }

}
