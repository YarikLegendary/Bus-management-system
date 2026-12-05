package com.kittenandpuppy.system.dto;

import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;

public class CreateTripDTO {

    @NotNull(message = "ID автобуса обязателен")
    private Long busId;

    @NotNull(message = "ID водителя обязателен")
    private Long driverId;

    @NotNull(message = "ID маршрута обязателен")
    private Long routeId;

    @NotNull(message = "Время отправления обязательно")
    private LocalDateTime departureTime;

    private LocalDateTime arrivalTime;

    public CreateTripDTO() {}

    public Long getBusId() { return busId; }
    public void setBusId(Long busId) { this.busId = busId;}

    public Long getDriverId() { return driverId; }
    public void setDriverId(Long driverId) { this.driverId = driverId;}

    public Long getRouteId() { return routeId; }
    public void setRouteId(Long routeId) { this.routeId = routeId;}

    public LocalDateTime getDepartureTime() { return departureTime; }
    public void setDepartureTime(LocalDateTime departureTime) { this.departureTime = departureTime;}

    public LocalDateTime getArrivalTime() { return arrivalTime; }
    public void setArrivalTime(LocalDateTime arrivalTime) { this.arrivalTime = arrivalTime;}

}
