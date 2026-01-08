package com.rb.service;

import com.rb.dto.BikeDto;
import com.rb.entities.Bike;
import com.rb.repository.BikeRepository;
import org.springframework.beans.BeanUtils;
import org.springframework.data.domain.Sort;

import java.util.List;
import java.util.stream.Collectors;

public class ManageBikeService {

   private BikeRepository bikeRepository;

      public List<BikeDto> searchBikes(String bikeName)
      {
          List<Bike> bikes = null;
          List<BikeDto> bikeDtos = null;
          bikes = bikeRepository.findByBikeName(bikeName, Sort.by("bikeName"));
          if(bikes != null)
          {
              bikeDtos = bikes.stream().map(b->{
                  BikeDto bikeDto  = new BikeDto();
                  BeanUtils.copyProperties(b,bikeDto);
                  return bikeDto;
              }).collect(Collectors.toList());
          }
          return bikeDtos;
      }

   public void setBikeRepository(BikeRepository bikeRepository) {
      this.bikeRepository = bikeRepository;
   }
}
