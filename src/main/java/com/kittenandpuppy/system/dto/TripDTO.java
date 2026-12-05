package com.kittenandpuppy.system.dto;

import com.kittenandpuppy.system.entity.TripStatus;
import java.time.LocalDateTime;

public class TripDTO {

    private Long id;

    private Long busId;
    private String busPlateNumber;

    private Long driverId;
    private String driverName;

    private Long routeId;
    private String routeNumber;
    private String routeDescription;

    private LocalDateTime departureTime;
    private LocalDateTime arrivalTime;
    private TripStatus status;

    public TripDTO() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id;}

    public Long getBusId() { return busId; }
    public void setBusId(Long busId) { this.busId = busId;}

    public String getBusPlateNumber() { return busPlateNumber; }
    public void setBusPlateNumber(String busPlateNumber) { this.busPlateNumber = busPlateNumber;}

    public Long getDriverId() { return driverId; }
    public void setDriverId(Long driverId) { this.driverId = driverId;}

    public String getDriverName() { return driverName; }
    public void setDriverName(String driverName) { this.driverName = driverName;}

    public Long getRouteId() { return routeId; }
    public void setRouteId(Long routeId) { this.routeId = routeId;}

    public String getRouteNumber() { return routeNumber; }
    public void setRouteNumber(String routeNumber) { this.routeNumber = routeNumber;}

    public String getRouteDescription() { return routeDescription; }
    public void setRouteDescription(String routeDescription) { this.routeDescription = routeDescription;}

    public LocalDateTime getDepartureTime() { return departureTime; }
    public void setDepartureTime(LocalDateTime departureTime) { this.departureTime = departureTime;}

    public LocalDateTime getArrivalTime() { return arrivalTime; }
    public void setArrivalTime(LocalDateTime arrivalTime) { this.arrivalTime = arrivalTime;}

    public TripStatus getStatus() { return status; }
    public void setStatus(TripStatus status) { this.status = status;}

}
