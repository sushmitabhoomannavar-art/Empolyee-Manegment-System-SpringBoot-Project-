package com.example.empolyee_management_system.service;


	import java.time.LocalDateTime;
	import java.util.Optional;

	import com.example.empolyee_management_system.entity.User;
import com.example.empolyee_management_system.exception.InvalidOtpException;
import com.example.empolyee_management_system.exception.UserNotFoundException;

import org.springframework.stereotype.Service;

	import com.example.empolyee_management_system.dto.VerifyOtpRequest;
	import com.example.empolyee_management_system.repository.UserRepository;

	@Service

	public class OtpVerifyService {
		private UserRepository userRepository;
		public OtpVerifyService(UserRepository userRepository) {
			this.userRepository = userRepository;

		}
		public String otpVerifcation(VerifyOtpRequest verifyOtpRequest) {
			Optional<User> optional = userRepository.findByEmail(verifyOtpRequest.getEmail());
			if(optional.isPresent()) {
				User user = optional.get();//database object
				if (user.getOtp().equals(verifyOtpRequest.getOtp())){
					throw new InvalidOtpException ("invalid otp");
				}
				if (LocalDateTime.now().isAfter(user.getOtpExpiryTime())) {
					return "otp got expired";
					}else {
						user.setVerified(true);
						user.setOtp(null);
						user.setOtpExpiryTime(null);
						userRepository.save(user);
						return "otp verified successfully";
					}
			}
			else {
				throw new UserNotFoundException("user not found with email");
				
			}
		}
	}

	


