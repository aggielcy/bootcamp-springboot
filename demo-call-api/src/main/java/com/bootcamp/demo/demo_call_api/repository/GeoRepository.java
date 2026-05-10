package com.bootcamp.demo.demo_call_api.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.bootcamp.demo.demo_call_api.entity.GeoEntity;

@Repository
public interface GeoRepository extends JpaRepository <GeoEntity,Long> {
  
}
