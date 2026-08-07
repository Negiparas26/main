package com.infy.user.controller;

import com.infy.user.dto.ApiResponse;
import com.infy.user.dto.EligibilityDTO;
import com.infy.user.dto.UserDTO;
import com.infy.user.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @GetMapping("/{userId}")
    public ResponseEntity<ApiResponse<UserDTO>> getUserDetails(@PathVariable Long userId) {
        UserDTO user = userService.getUserById(userId);
        return ResponseEntity.ok(ApiResponse.<UserDTO>builder()
                .success(true)
                .message("User details retrieved successfully.")
                .data(user)
                .build());
    }

    @GetMapping("/{userId}/eligibility")
    public ResponseEntity<ApiResponse<EligibilityDTO>> checkEligibility(@PathVariable Long userId) {
        EligibilityDTO eligibility = userService.checkLearnerEligibility(userId);
        return ResponseEntity.ok(ApiResponse.<EligibilityDTO>builder()
                .success(true)
                .message("Eligibility check completed.")
                .data(eligibility)
                .build());
    }
}
