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
public class Pen {

    private int id;
    private String brand;
    private String type;
    private String inkColor;
    private String material;
    private int price;
    private boolean refillable;
    private boolean waterproofInk;
}
