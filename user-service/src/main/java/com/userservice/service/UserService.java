package com.userservice.service;

import java.util.List;
import java.util.Locale;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.userservice.dto.UserRequest;
import com.userservice.dto.UserResponse;
import com.userservice.entity.User;
import com.userservice.exception.DuplicateEmailException;
import com.userservice.exception.UserNotFoundException;
import com.userservice.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@Transactional(readOnly = true)
@RequiredArgsConstructor
public class UserService {
	private final UserRepository userRepository;

	// create user
	@Transactional
	public UserResponse createUser(UserRequest request) {
		String email = normalizeEmail(request.email());

		if (userRepository.existsByEmail(email)) {
			throw new DuplicateEmailException("User already exist with email :" + email);
		}
		User user = new User();
		user.setEmail(email);
		user.setName(request.name().trim());
		user.setPhone(request.phone());

		User user2 = userRepository.save(user);

		return mapToResponse(user2);
	}

	private String normalizeEmail(String email) {
		return email.trim().toLowerCase(Locale.ROOT);
	}

	private UserResponse mapToResponse(User user) {
		return new UserResponse(user.getId(), user.getName(), user.getEmail(), user.getPhone());
	}

	// get all users
	public List<UserResponse> getAllUsers() {
		return userRepository.findAll().stream().map(this::mapToResponse).toList();
	}

	// get user by id
	public UserResponse getUserById(Long id) {
		User user = userRepository.findById(id)
				.orElseThrow(() -> new UserNotFoundException("User not found with id :" + id));
		return mapToResponse(user);
	}

	// update user

	@Transactional
	public UserResponse updateUser(Long id, UserRequest request) {
		User user = userRepository.findById(id)
				.orElseThrow(() -> new UserNotFoundException("User not found with id :" + id));
		String email = normalizeEmail(request.email());
		if (userRepository.existsByEmailAndIdNot(email, id)) {
			throw new DuplicateEmailException("Email already used by another user" + email);

		}
		user.setName(request.name().trim());
		user.setEmail(email);
		user.setPhone(request.phone());
		User updateduser = userRepository.save(user);

		return mapToResponse(updateduser);
	}

	// delete user
	@Transactional
	public void deleteUser(Long id) {
		User user = userRepository.findById(id)
				.orElseThrow(() -> new UserNotFoundException("User not found with id :" + id));
		userRepository.delete(user);
	}

}
