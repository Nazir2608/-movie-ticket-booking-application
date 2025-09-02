package com.nazir.ticket.booking.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.nazir.ticket.booking.entity.ComponentType;

import java.util.Optional;

// repo for component types (used for master data/lookup values)
@Repository
public interface ComponentTypeRepository extends JpaRepository<ComponentType, Integer> {
    // find component type by name
    Optional<ComponentType> findByName(String name); // for lookups
}
