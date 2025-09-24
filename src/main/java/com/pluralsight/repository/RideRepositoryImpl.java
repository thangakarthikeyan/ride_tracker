package com.pluralsight.repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.jdbc.core.simple.SimpleJdbcInsert;
import org.springframework.stereotype.Repository;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import com.pluralsight.model.Ride;
import com.pluralsight.repository.util.RowMappers;
import java.sql.PreparedStatement;

@Repository("rideRepository")
public class RideRepositoryImpl implements RideRepository {
	
	@Autowired
	private JdbcTemplate jdbcTemplate;

	@Override
	public List<Ride> getRides() {
		
		List<Ride> rides = jdbcTemplate.query("SELECT id, name, duration FROM ride", 
				(rs, rowNum) -> {Ride ride = new Ride();
								ride.setId(rs.getInt("id"));
								ride.setName(rs.getString("name"));
								ride.setDuration(rs.getInt("duration"));
								return ride;
				});
		/*
		 * Ride ride = new Ride(); ride.setName("Corner Canyon"); ride.setDuration(120);
		 * List <Ride> rides = new ArrayList<>(); rides.add(ride);
		 */
		return rides;
	}
	@Override
	public Ride getRide(int rideId) {
		
		Ride ride = jdbcTemplate.queryForObject("SELECT id, name, duration FROM ride WHERE id = ?", 
				RowMappers.rideDBRowMapper, rideId);
		return ride;
	}
	
	@Override
	public Ride updateRide(Ride ride) {
		
		jdbcTemplate.update("UPDATE ride SET name = ?, duration = ? WHERE id = ?", 
				ride.getName(), ride.getDuration(), ride.getId());
		return ride;
	}
	
	@Override
	public Ride createRide(Ride ride) {
        // Use jdbcTemplate.update with a KeyHolder to get the generated key
        String sql = "INSERT INTO ride (name, duration) VALUES (?, ?)";
        KeyHolder keyHolder = new GeneratedKeyHolder();
        jdbcTemplate.update(connection -> {
            PreparedStatement ps = connection.prepareStatement(sql, new String[] {"id"});
            ps.setString(1, ride.getName());
            ps.setInt(2, ride.getDuration());
            return ps;
        }, keyHolder);
        Number newId = keyHolder.getKey();
        
        
        System.out.println("Created ride with id: " + newId.intValue());
        List<Ride> rides = jdbcTemplate.query("SELECT id, name, duration FROM ride WHERE id = ?", 
                RowMappers.rideDBRowMapper, newId.intValue());
        return rides.get(0);
    }
	@Override
	public void batchUpdate(List<Object[]> pairs) {
		// TODO Auto-generated method stub
		jdbcTemplate.batchUpdate("UPDATE ride SET ride_date = ? WHERE id = ?", pairs);
		
	}
	@Override
	public Object deleteRide(int id) {
		// TODO Auto-generated method stub
		NamedParameterJdbcTemplate namedJdbcTemplate = new NamedParameterJdbcTemplate(jdbcTemplate);
		Map<String, Object> params = new HashMap<>();
		params.put("id", id);
		namedJdbcTemplate.update("DELETE FROM ride WHERE id = :id", params);
		return null;
	}
	
}