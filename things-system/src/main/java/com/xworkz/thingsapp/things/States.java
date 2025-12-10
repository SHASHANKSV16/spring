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
public class States {

    private int id;
    private String stateName;
    private String country;
    private String capital;
    private String language;
    private int population;
    private double area;
    private boolean coastalState;
}
