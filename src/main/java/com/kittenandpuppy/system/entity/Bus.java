package com.kittenandpuppy.system.entity;
import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "buses")
public class Bus {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "plate_number", nullable = false, unique = true)
    private String plateNumber;

    @Column(nullable = false)
    private String model;

    @Column(nullable = false)
    private Integer capacity;

    @Column(name = "manufacture_year")
    private Integer manufactureYear;

    @Enumerated(EnumType.STRING)
    private BusStatus status;

    @OneToMany(mappedBy = "bus")
    private List<Trip> trips;

    public Bus(){}
    public Bus(String plateNumber, String model, Integer capacity, Integer manufactureYear){
        this.plateNumber = plateNumber;
        this.model = model;
        this.capacity = capacity;
        this.manufactureYear = manufactureYear;
        this.status = BusStatus.ACTIVE;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id;}

    public String getPlateNumber() { return plateNumber; }
    public void setPlateNumber(String plateNumber) { this.plateNumber = plateNumber;}

    public String getModel() { return model; }
    public void setModel(String model) { this.model = model;}

    public Integer getCapacity() { return capacity; }
    public void setCapacity(Integer capacity) { this.capacity = capacity;}

    public Integer getManufactureYear() { return manufactureYear; }
    public void setManufactureYear(Integer manufactureYear) { this.manufactureYear = manufactureYear;}

    public BusStatus getStatus() { return status; }
    public void setStatus(BusStatus status) { this.status = status;}

    public List<Trip> getTrips() { return trips; }
    public void setTrips(List<Trip> trips) { this.trips = trips; }

    }
