package com.kittenandpuppy.system.dto;

import com.kittenandpuppy.system.entity.BusStatus;

public class BusDTO {

    private Long id;
    private String plateNumber;
    private String model;
    private Integer capacity;
    private Integer manufactureYear;
    private BusStatus status;

    public BusDTO() {}

    public BusDTO(Long id, String plateNumber, String model, Integer capacity,
                  Integer manufactureYear, BusStatus status) {
        this.id = id;
        this.plateNumber = plateNumber;
        this.model = model;
        this.capacity = capacity;
        this.manufactureYear = manufactureYear;
        this.status = status;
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

}
