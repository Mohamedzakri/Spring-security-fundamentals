package it.med.spring_security_interview.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class HelloController {

	@GetMapping("/ciao")
	public void getCiao() {
		System.out.println("CIAO!!!!!");
	}

	@GetMapping("/public")
	public String publicEndpoint() {
		return "This is public - anyone can access";
	}

	@GetMapping("/user")
	public String userEndpoint() {
		return "This is for authenticated users";
	}

	@GetMapping("/admin")
	public String adminEndpoint() {
		return "This is for admins only";
	}
	
	@GetMapping("/me")
	public String me() {
		Authentication auth = SecurityContextHolder.getContext().getAuthentication();
		return "Username: " + auth.getName() + " Authorities: " + auth.getPrincipal().toString();
	}
	
	@GetMapping("/security-objects")
	public Map<String, Object> securityObjects() {
	    // 1. Get SecurityContext
	    SecurityContext context = SecurityContextHolder.getContext();
	    
	    // 2. Get Authentication from context
	    Authentication auth = context.getAuthentication();
	    
	    // 3. Get UserDetails from Authentication
	    UserDetails userDetails = (UserDetails) auth.getPrincipal();
	    
	    Map<String, Object> result = new HashMap<>();
	    
	    // SecurityContext info
	    result.put("contextClass", context.getClass().getSimpleName());
	    
	    // Authentication info
	    result.put("authenticationClass", auth.getClass().getSimpleName());
	    result.put("isAuthenticated", auth.isAuthenticated());
	    result.put("authName", auth.getName());
	    result.put("authorities", auth.getAuthorities());
	    
	    // UserDetails info
	    result.put("userDetailsClass", userDetails.getClass().getSimpleName());
	    result.put("username", userDetails.getUsername());
	    result.put("accountNonExpired", userDetails.isAccountNonExpired());
	    result.put("accountNonLocked", userDetails.isAccountNonLocked());
	    result.put("credentialsNonExpired", userDetails.isCredentialsNonExpired());
	    result.put("enabled", userDetails.isEnabled());
	    
	    return result;
	}

}
