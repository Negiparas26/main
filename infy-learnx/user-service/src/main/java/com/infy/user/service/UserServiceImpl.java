package com.infy.user.service;

import com.infy.user.dto.EligibilityDTO;
import com.infy.user.dto.UserDTO;
import com.infy.user.entity.User;
import com.infy.user.entity.UserRole;
import com.infy.user.entity.UserStatus;
import com.infy.user.exception.UserNotFoundException;
import com.infy.user.exception.UserNotVerifiedException;
import com.infy.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    @Override
    public UserDTO getUserById(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new UserNotFoundException("Learner not found with ID: " + userId));
        return mapToDTO(user);
    }

    @Override
    public EligibilityDTO checkLearnerEligibility(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new UserNotFoundException("Learner not found with ID: " + userId));

        if (user.getRole().getRoleName() != UserRole.LEARNER) {
            return EligibilityDTO.builder()
                    .userId(userId)
                    .eligible(false)
                    .reason("User role is not LEARNER")
                    .build();
        }

        if (user.getStatus() != UserStatus.ACTIVE && user.getStatus() != UserStatus.VERIFIED) {
            throw new UserNotVerifiedException("Learner account is not active or verified.");
        }

        return EligibilityDTO.builder()
                .userId(userId)
                .eligible(true)
                .reason("Learner is active and eligible")
                .build();
    }

    private UserDTO mapToDTO(User user) {
        return UserDTO.builder()
                .userId(user.getUserId())
                .firstName(user.getFirstName())
                .lastName(user.getLastName())
                .email(user.getEmail())
                .role(user.getRole().getRoleName())
                .status(user.getStatus())
                .createdDate(user.getCreatedDate())
                .build();
    }
}
