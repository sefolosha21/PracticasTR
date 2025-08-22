package com.eduardo.region.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.eduardo.region.entities.Region;

@Repository
public interface RegionRepository extends JpaRepository<Region, Long>{

}
