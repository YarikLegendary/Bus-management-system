package com.kittenandpuppy.system.entity;
import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "routes")
public class Route {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String number;

    @Column(name = "start_point", nullable = false)
    private String startPoint;

    @Column(name = "end_point", nullable = false)
    private String endPoint;

    @Column(name = "distance_km")
    private Double distance;

    @OneToMany(mappedBy = "route")
    private List<Trip> trips;

    public Route() {}

    public Route(String number, String startPoint, String endPoint) {
        this.number = number;
        this.startPoint = startPoint;
        this.endPoint = endPoint;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id;}

    public String getNumber() { return number; }
    public void setNumber(String number) { this.number = number;}

    public String getStartPoint() { return startPoint; }
    public void setStartPoint(String startPoint) { this.startPoint = startPoint;}

    public String getEndPoint() { return endPoint; }
    public void setEndPoint(String endPoint) { this.endPoint = endPoint;}

    public Double getDistance() { return distance; }
    public void setDistance(Double distance) { this.distance = distance;}

    public List<Trip> getTrips() { return trips; }
    public void setTrips(List<Trip> trips) { this.trips = trips; }

}
