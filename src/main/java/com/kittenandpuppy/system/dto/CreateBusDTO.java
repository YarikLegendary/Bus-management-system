package com.kittenandpuppy.system.dto;

import com.kittenandpuppy.system.entity.BusStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public class CreateBusDTO {

    @NotBlank(message = "Госномер обязателен")
    private String plateNumber;

    @NotBlank(message = "Модель обязательна")
    private String model;

    @NotNull(message = "Вместимость обязательна")
    @Positive(message = "Вместимость должна быть положительной")
    private Integer capacity;

    private Integer manufactureYear;

    private BusStatus status;

    public CreateBusDTO() {}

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