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
public class Shirt {

    private int id;
    private String brand;
    private String size;
    private String color;
    private String fabric;
    private int price;
    private boolean fullSleeve;
    private String fitType;
}
