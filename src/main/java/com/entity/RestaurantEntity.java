package com.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "restaurantcrud")
@Data
public class RestaurantEntity {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	private String name;
	private String address;
	private String contactNumber;
	private String email;
	private String password;
	private String website;
	private String openingHours;
	private double averageRating;
	private Integer failedLoginAttempts=0;
	private String token;
	private String role;



	
}
