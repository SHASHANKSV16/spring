package com.xworkz.thingsapp.things;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;
import org.springframework.stereotype.Component;

@Component
@ToString
@Data
@AllArgsConstructor
@NoArgsConstructor
public class SoftwareCompanies {

    private int id;
    private String companyName;
    private String founder;
    private int foundedYear;
    private String headquarters;
    private int employees;
    private String domain;
    private boolean publicCompany;
}
