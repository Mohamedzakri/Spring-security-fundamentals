package it.med.spring_security_interview.entity;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class UserEntity {
	private Long id;
    private String username;
    private String password;
    private String role;
}
