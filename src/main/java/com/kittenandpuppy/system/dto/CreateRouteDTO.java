package com.kittenandpuppy.system.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

public class CreateRouteDTO {

    @NotBlank(message = "Номер маршрута обязателен")
    private String number;

    @NotBlank(message = "Начальный пункт обязателен")
    private String startPoint;

    @NotBlank(message = "Конечный пункт обязателен")
    private String endPoint;

    @Positive(message = "Расстояние должно быть положительным")
    private Double distance;

    public CreateRouteDTO() {}

    public String getNumber() { return number; }
    public void setNumber(String number) { this.number = number;}

    public String getStartPoint() { return startPoint; }
    public void setStartPoint(String startPoint) { this.startPoint = startPoint;}

    public String getEndPoint() { return endPoint; }
    public void setEndPoint(String endPoint) { this.endPoint = endPoint;}

    public Double getDistance() { return distance; }
    public void setDistance(Double distance) { this.distance = distance;}
}
