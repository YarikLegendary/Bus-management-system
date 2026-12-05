package com.kittenandpuppy.system.service.impl;

import com.kittenandpuppy.system.entity.Bus;
import com.kittenandpuppy.system.entity.BusStatus;
import com.kittenandpuppy.system.repository.BusRepository;
import com.kittenandpuppy.system.service.BusService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class BusServiceImpl implements BusService {

    @Autowired
    private BusRepository busRepository;

    @Override
    public List<Bus> findAll() {
        return busRepository.findAll();
    }

    @Override
    public Optional<Bus> findById(Long id) {
        return busRepository.findById(id);
    }

    @Override
    public Bus save(Bus bus) {
        return busRepository.save(bus);
    }

    @Override
    public void deleteById(Long id) {
        busRepository.deleteById(id);
    }

    @Override
    public Optional<Bus> findByPlateNumber(String plateNumber) {
        return busRepository.findByPlateNumber(plateNumber);
    }

    @Override
    public List<Bus> findByStatus(BusStatus status) {
        return busRepository.findByStatus(status);
    }
}
