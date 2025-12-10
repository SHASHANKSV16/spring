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
public class Charger {

    private int id;
    private String brand;
    private String type;
    private int price;
    private int outputPower;
    private boolean fastCharging;
    private boolean dualPort;
    private String color;
}
