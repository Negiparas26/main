package com.infy.user.service;

import com.infy.user.dto.EligibilityDTO;
import com.infy.user.dto.UserDTO;

public interface UserService {
    UserDTO getUserById(Long userId);
    EligibilityDTO checkLearnerEligibility(Long userId);
}
