package com.kittenandpuppy.system.repository;

import com.kittenandpuppy.system.entity.Bus;
import com.kittenandpuppy.system.entity.BusStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface BusRepository extends JpaRepository<Bus, Long> {

    Optional<Bus> findByPlateNumber(String plateNumber);

    List<Bus> findByStatus(BusStatus status);

    List<Bus> findByCapacityGreaterThanEqual(Integer capacity);

    boolean existsByPlateNumber(String plateNumber);

}
