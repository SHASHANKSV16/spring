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
public class Bag {

    private int id;
    private String brand;
    private String type;
    private String material;
    private int price;
    private int capacity;
    private boolean waterproof;
    private String color;
}
