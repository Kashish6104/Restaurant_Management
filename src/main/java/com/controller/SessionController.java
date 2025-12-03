package com.controller;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.Services.TokenService;
import com.entity.RestaurantEntity;
import com.repository.RestaurantRepository;

@RestController
@RequestMapping("/public")
public class SessionController {
	
	
	@Autowired
	RestaurantRepository restRepo;
	
	@Autowired
	TokenService tokenService;
	
	
	@PostMapping("/signup")
	public ResponseEntity<?> Signup(@RequestBody RestaurantEntity rest){
		rest.setFailedLoginAttempts(0);
		restRepo.save(rest);
		return ResponseEntity.ok(rest);
	}

	@PostMapping("login")
	public ResponseEntity<?> Login(@RequestBody RestaurantEntity rest){
		//400
		if(rest.getEmail()== null || rest.getPassword()==null ) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Email and password must be provided.");
		}
		
		Optional<RestaurantEntity> optRest = restRepo.findByEmail(rest.getEmail());
		//404
		if(!optRest.isPresent()) {
	        return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Restaurant not found.");

		}
		
		RestaurantEntity dbRest = optRest.get();
		//403
		if(dbRest.getFailedLoginAttempts()>=3) {
			return ResponseEntity.status(HttpStatus.FORBIDDEN).body("Account locked due to too many failed login attempts.");
		}
		
		//200
		if(dbRest.getPassword().equals(rest.getPassword())) {
			dbRest.setFailedLoginAttempts(0);
			
			String jwtToken = tokenService.generateJwtToken(dbRest.getEmail());
			dbRest.setToken(jwtToken);
			System.out.println("Token--->Login Side"+ jwtToken );
			restRepo.save(dbRest);
			System.out.println("Token Set");
			return ResponseEntity.ok(dbRest);	
		}
		//401
		else {
			
			dbRest.setFailedLoginAttempts(dbRest.getFailedLoginAttempts()+1);
			restRepo.save(dbRest);
			
			if(dbRest.getFailedLoginAttempts()>=3) {
				return ResponseEntity.status(HttpStatus.FORBIDDEN).body("Account locked due to too many failed login attempts.");
			}
			return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Inavlid email or password");
					
			
		}		
	}
}
