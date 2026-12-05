package com.kittenandpuppy.system.dto;

import jakarta.validation.constraints.NotBlank;

public class CreateDriverDTO {

    @NotBlank(message = "Имя водителя обязательно")
    private String name;

    @NotBlank(message = "Номер удостоверения обязателен")
    private String licenseNumber;

    private String phone;

    public CreateDriverDTO() {}

    public String getName() { return name; }
    public void setName(String name) { this.name = name;}

    public String getLicenseNumber() { return licenseNumber; }
    public void setLicenseNumber(String licenseNumber) { this.licenseNumber = licenseNumber;}

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone;}

}
