package com.kittenandpuppy.system.entity;
import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "trips")
public class Trip {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "bus_id", nullable = false)
    private Bus bus;

    @ManyToOne
    @JoinColumn(name = "driver_id", nullable = false)
    private Driver driver;

    @ManyToOne
    @JoinColumn(name = "route_id", nullable = false)
    private Route route;

    @Column(name = "departure_time", nullable = false)
    private LocalDateTime departureTime;

    @Column(name = "arrival_time")
    private LocalDateTime arrivalTime;

    @Enumerated(EnumType.STRING)
    private TripStatus status;

    public Trip() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id;}

    public Bus getBus() { return bus; }
    public void setBus(Bus bus) { this.bus = bus;}

    public Driver getDriver() { return driver; }
    public void setDriver(Driver driver) { this.driver = driver;}

    public Route getRoute() { return route; }
    public void setRoute(Route route) { this.route = route;}

    public LocalDateTime getDepartureTime() { return departureTime; }
    public void setDepartureTime(LocalDateTime departureTime) { this.departureTime = departureTime;}

    public LocalDateTime getArrivalTime() { return arrivalTime; }
    public void setArrivalTime(LocalDateTime arrivalTime) { this.arrivalTime = arrivalTime;}

    public TripStatus getStatus() { return status; }
    public void setStatus(TripStatus status) { this.status = status;}
}
