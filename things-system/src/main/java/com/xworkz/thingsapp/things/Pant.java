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
public class Pant {

    private int id;
    private String brand;
    private String type;
    private String size;
    private String color;
    private int price;
    private boolean stretchable;
    private String fitType;
}
