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
public class GasStove {

    private int id;
    private String brand;
    private String model;
    private int price;
    private int burners;
    private String material;
    private boolean autoIgnition;
    private String color;
}
