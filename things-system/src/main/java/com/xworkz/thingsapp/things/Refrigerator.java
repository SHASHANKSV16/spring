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
public class Refrigerator {

    private int id;
    private String brand;
    private String model;
    private int price;
    private int capacity;
    private int starRating;
    private boolean inverterCompressor;
    private boolean frostFree;
}
