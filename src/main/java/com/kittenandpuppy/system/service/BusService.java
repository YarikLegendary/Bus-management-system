package com.kittenandpuppy.system.service;
import com.kittenandpuppy.system.entity.Bus;
import com.kittenandpuppy.system.entity.BusStatus;

import java.util.List;
import java.util.Optional;

public interface BusService {
    List<Bus> findAll();
    Optional<Bus> findById(Long id);
    Bus save(Bus bus);
    void deleteById(Long id);
    Optional<Bus> findByPlateNumber(String plateNumber);
    List<Bus> findByStatus(BusStatus status);
}
