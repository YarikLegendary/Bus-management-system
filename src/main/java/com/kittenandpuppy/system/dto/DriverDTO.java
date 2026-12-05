package com.kittenandpuppy.system.dto;

public class DriverDTO {

    private Long id;
    private String name;
    private String licenseNumber;
    private String phone;

    public DriverDTO() {}

    public DriverDTO(Long id, String name, String licenseNumber, String phone) {
        this.id = id;
        this.name = name;
        this.licenseNumber = licenseNumber;
        this.phone = phone;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id;}

    public String getName() { return name; }
    public void setName(String Name) { this.name = Name;}

    public String getLicenseNumber() { return licenseNumber; }
    public void setLicenseNumber(String licenseNumber) { this.licenseNumber = licenseNumber;}

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone;}

}
