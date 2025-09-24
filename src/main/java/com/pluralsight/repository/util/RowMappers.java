package com.pluralsight.repository.util;

import org.springframework.jdbc.core.RowMapper;

import com.pluralsight.model.Ride;

public class RowMappers {
	
	public static RowMapper<Ride> rideDBRowMapper = (rs, rowNum) -> {Ride ride = new Ride();
	ride.setId(rs.getInt("id"));
	ride.setName(rs.getString("name"));
	ride.setDuration(rs.getInt("duration"));
	return ride;
                     };

}
