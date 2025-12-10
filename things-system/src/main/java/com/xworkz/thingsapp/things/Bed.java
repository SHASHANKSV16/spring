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
public class Bed {

    private int id;
    private String brand;
    private String material;
    private String size;
    private String color;
    private int price;
    private boolean storageAvailable;
    private boolean foldable;
}
