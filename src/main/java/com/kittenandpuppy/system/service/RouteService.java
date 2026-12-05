package com.kittenandpuppy.system.service;

import com.kittenandpuppy.system.entity.Route;

import java.util.List;
import java.util.Optional;

public interface RouteService {
    List<Route> findAll();
    Optional<Route> findById(Long id);
    Route save(Route route);
    void deleteById(Long id);
    Optional<Route> findByNumber(String number);
}
