package com.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.entity.RestaurantEntity;
import com.repository.RestaurantRepository;

@RestController
@RequestMapping("/admin")

public class RestaurantController {
	
	@Autowired
	RestaurantRepository restRepo;

	@GetMapping("listrestaurant")
	public ResponseEntity<?> ListAllRestaurant(RestaurantEntity rest){
		
		List<RestaurantEntity> optRest = restRepo.findAll();
		return ResponseEntity.ok(optRest); 
	}
	
	
	@GetMapping("listrestaurant/{id}")
	public ResponseEntity<?> ListRestaurantById(@PathVariable Long id ,RestaurantEntity rest){
		
		Optional<RestaurantEntity> optRest = restRepo.findById(id);
		if(optRest.isEmpty()) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body("No restaurant found");
		}else {
		return ResponseEntity.ok(optRest); 
		}
	}
	
	@DeleteMapping("deleterestaurant/{id}")
	public ResponseEntity<?> DeleteRestaurantById(@PathVariable Long id ,RestaurantEntity rest){
		
		Optional<RestaurantEntity> optRest = restRepo.findById(id);
		if(optRest.isEmpty()) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body("No restaurant found");
		}else {
			restRepo.deleteById(id);
		return ResponseEntity.ok("Deleted sucessfully"); 
		}
	}
	
	
	@PutMapping("/restaurant/{id}")
	public ResponseEntity<?> Update(@PathVariable Long id,@RequestBody RestaurantEntity rest){
		Optional<RestaurantEntity> opt = restRepo.findById(id);
		if(opt.isEmpty()) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body("No Restaurant Found");
		}else {
			RestaurantEntity dbRest = opt.get();
			dbRest.setName(rest.getName());
			restRepo.save(dbRest);
			return ResponseEntity.ok("Restaurant Updated");
		}
	
	}
	
	
	
	
	@GetMapping("searchrestaurantByName/{name}")
	public ResponseEntity<?> searchRestaurantByName(@PathVariable String name) {
	    List<RestaurantEntity> restaurants = restRepo.findByNameContainingIgnoreCase(name); // or use searchByNameLike(name)
	    if (restaurants.isEmpty()) {
	        return ResponseEntity.status(HttpStatus.NOT_FOUND).body("No restaurant found");
	    } else {
	        return ResponseEntity.ok(restaurants);
	    }
	}

	
	
	
}
