package com.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.entity.RestaurantEntity;

@Repository
public interface RestaurantRepository extends JpaRepository<RestaurantEntity, Long> {

	Optional<RestaurantEntity> findByEmail(String email);
	List<RestaurantEntity> findByNameContainingIgnoreCase(String name);
	Optional<RestaurantEntity> findByToken(String token);

}
