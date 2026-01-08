package com.rb.repository;

import com.rb.entities.Bike;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BikeRepository extends JpaRepository<Bike,Integer> {

     public List<Bike> findByBikeName(String bikeName, Sort sort);
}
