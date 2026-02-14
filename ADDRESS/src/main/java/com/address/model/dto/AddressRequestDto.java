package com.address.model.dto;

import com.address.model.enums.AddressType;

public class AddressRequestDto {
    private Long id;
    private String street;
    private String city;
    private String country;
    private Long pinCode;
    private AddressType addressType;

    public AddressRequestDto(Long id, String street, String city, String country, Long pinCode, AddressType addressType) {
        this.id = id;
        this.street = street;
        this.city = city;
        this.country = country;
        this.pinCode = pinCode;
        this.addressType = addressType;
    }

    @Override
    public String toString() {
        return "AddressRequestDto{" +
                "id=" + id +
                ", street='" + street + '\'' +
                ", city='" + city + '\'' +
                ", country='" + country + '\'' +
                ", pinCode=" + pinCode +
                ", addressType=" + addressType +
                '}';
    }

    public AddressRequestDto() {
    }


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getStreet() {
        return street;
    }

    public void setStreet(String street) {
        this.street = street;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public Long getPinCode() {
        return pinCode;
    }

    public void setPinCode(Long pinCode) {
        this.pinCode = pinCode;
    }

    public AddressType getAddressType() {
        return addressType;
    }

    public void setAddressType(AddressType addressType) {
        this.addressType = addressType;
    }
}
