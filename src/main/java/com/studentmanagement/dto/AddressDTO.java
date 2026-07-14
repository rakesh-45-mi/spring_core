package com.studentmanagement.dto;


import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
public class AddressDTO {
    private String city;
    private String state;
    private String country;
    private String pincode;

}
