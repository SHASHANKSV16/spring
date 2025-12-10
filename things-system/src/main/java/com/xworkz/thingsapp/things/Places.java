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
public class Places {

    private int id;
    private String placeName;
    private String state;
    private String country;
    private String famousFor;
    private int population;
    private boolean touristSpot;
    private String climate;
}
