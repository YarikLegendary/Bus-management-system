package com.kittenandpuppy.system.service.impl;

import com.kittenandpuppy.system.entity.Driver;
import com.kittenandpuppy.system.repository.DriverRepository;
import com.kittenandpuppy.system.service.DriverService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class DriverServiceImpl implements DriverService {

    @Autowired
    private DriverRepository driverRepository;

    @Override
    public List<Driver> findAll() {
        return driverRepository.findAll();
    }

    @Override
    public Optional<Driver> findById(Long id) {
        return driverRepository.findById(id);
    }

    @Override
    public Driver save(Driver driver) {
        return driverRepository.save(driver);
    }
    @Override
    public void deleteById(Long id) {
        driverRepository.deleteById(id);
    }

    @Override
    public Optional<Driver> findByLicenseNumber(String licenseNumber) {
        return driverRepository.findByLicenseNumber(licenseNumber);
    }
}
