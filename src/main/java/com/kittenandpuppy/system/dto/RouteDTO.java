package com.kittenandpuppy.system.dto;

public class RouteDTO {

    private Long id;
    private String number;
    private String startPoint;
    private String endPoint;
    private Double distance;

    public RouteDTO() {}

    public RouteDTO(Long id, String number, String startPoint, String endPoint, Double distance) {
        this.id = id;
        this.number = number;
        this.startPoint = startPoint;
        this.endPoint = endPoint;
        this.distance = distance;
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

}
