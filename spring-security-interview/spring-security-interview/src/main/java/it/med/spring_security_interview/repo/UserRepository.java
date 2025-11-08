package it.med.spring_security_interview.repo;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

import it.med.spring_security_interview.entity.UserEntity;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Repository;

@Repository
public class UserRepository {
	
	private final Map<String, UserEntity> users = new HashMap<>();
	private final BCryptPasswordEncoder encode = new BCryptPasswordEncoder();
	
	public UserRepository() {
		users.put("john001", new UserEntity(1L, "john001", encode.encode("john001"), "USER"));
		users.put("john002", new UserEntity(2L, "john002", encode.encode("john002"), "ADMIN"));
		users.put("john003", new UserEntity(3L, "john003", encode.encode("john003"), "ADMIN"));
		users.put("john004", new UserEntity(4L, "john004", encode.encode("john004"), "USER"));
		users.put("john005", new UserEntity(5L, "john005", encode.encode("john005"), "MANAGER"));
	}
	
	public Optional<UserEntity> findByUserName(String userName){
		Optional<UserEntity> user = Optional.ofNullable(users.get(userName));
		return Optional.ofNullable(users.get(userName));
	}
}
