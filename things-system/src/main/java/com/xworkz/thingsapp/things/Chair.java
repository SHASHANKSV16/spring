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
public class Chair {

    private int id;
    private String brand;
    private String material;
    private String type;
    private String color;
    private int price;
    private boolean adjustable;
    private boolean wheels;
}
