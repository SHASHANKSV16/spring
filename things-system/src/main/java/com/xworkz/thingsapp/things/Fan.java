package com.xworkz.thingsapp.things;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;
import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Component;


@Component
@ToString
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Fan {

    private int id;
    private String brand;
    private String model;
    private int price;
    private String color;
    private int speedLevels;
    private double powerConsumption;
    private boolean remoteControl;
}
