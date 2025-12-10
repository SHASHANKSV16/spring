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
public class Headphone {

    private int id;
    private String brand;
    private String model;
    private int price;
    private boolean wireless;
    private boolean noiseCancellation;
    private int batteryLife;
    private String type;
}
