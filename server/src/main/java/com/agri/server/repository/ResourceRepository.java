package com.agri.server.repository;

import com.agri.server.entity.Resource;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ResourceRepository extends JpaRepository<Resource, Long> {
    // Find resources by type (e.g., WATER, SEEDS, etc.)
    List<Resource> findByType(Resource.Type type);

    // Find resources by location
    List<Resource> findByLocation(String location);
}
