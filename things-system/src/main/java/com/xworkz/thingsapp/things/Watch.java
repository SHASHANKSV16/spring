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
public class Watch {

    private int id;
    private String brand;
    private String model;
    private int price;
    private String type;
    private boolean smartWatch;
    private boolean waterResistant;
    private int batteryLife;
}
