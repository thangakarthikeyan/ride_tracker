package com.pluralsight.controller;

import java.util.List;

import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.web.client.RestTemplate;

import com.pluralsight.model.Ride;

import org.junit.jupiter.api.Test;

public class RestControllerTest {
	
	//spring boot version

	@Test
    public void testCreateRide() {
				RestTemplate restTemplate = new RestTemplate();

		Ride newRide = new Ride();
		newRide.setName("Monmouth Trail");
		newRide.setDuration(44);

		/*
		 * Ride createdRide = restTemplate.postForObject(
		 * "http://localhost:8080/ride_tracker/rides", newRide, Ride.class );
		 */
		newRide = restTemplate.postForObject("http://localhost:8080/rides", newRide, Ride.class );
		System.out.println("Created ride id: " + newRide.getId());
	
	}
    @Test
    public void testGetRides() {
        RestTemplate restTemplate = new RestTemplate();

        ResponseEntity<List<Ride>> ridesResponse = restTemplate.exchange(
            "http://localhost:8080/rides",
            HttpMethod.GET,
            null,
            new ParameterizedTypeReference<List<Ride>>() {}
        );
        List<Ride> rides = ridesResponse.getBody();

        for (Ride ride : rides) {
            System.out.println("Ride name: " + ride.getName());
        }
    }
    
   @Test
    public void testGetRide() {
        RestTemplate restTemplate = new RestTemplate();

        Ride ride = restTemplate.getForObject("http://localhost:8080/ride/5", Ride.class);
        
            System.out.println("Ride name: " + ride.getName());
        
    }
    
   @Test
    public void testUpdateRide() {
        RestTemplate restTemplate = new RestTemplate();

        Ride ride = restTemplate.getForObject("http://localhost:8080/ride/5", Ride.class);
        
        ride.setDuration(ride.getDuration() + 1);	
        restTemplate.put("http://localhost:8080/ride", ride);
         ride = restTemplate.getForObject("http://localhost:8080/ride/5", Ride.class);
            System.out.println("Duration updated for Ride name: " + ride.getName() + " to " + ride.getDuration());
        
    }
    
    @Test
    public void testBatch() {
        RestTemplate restTemplate = new RestTemplate();

        restTemplate.getForObject("http://localhost:8080/batch", Object.class);
        
              
    }
    @Test
    public void deleteRide() {
        RestTemplate restTemplate = new RestTemplate();

        restTemplate.delete("http://localhost:8080/ride/2");
    }
    
    @Test
    public void testException() {
        RestTemplate restTemplate = new RestTemplate();

        restTemplate.getForObject("http://localhost:8080/test", Object.class);
        
              
    }
}