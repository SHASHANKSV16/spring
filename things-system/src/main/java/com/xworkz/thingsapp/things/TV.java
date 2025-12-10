package com.xworkz.thingsapp.things;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;
import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Component;

@Component
@ToString
@Data
@AllArgsConstructor
@NoArgsConstructor
public class TV {

    private int id;
    private String brand;
    private String model;
    private int price;
    private int screenSize;
    private String displayType;
    private boolean smartTv;
    private int refreshRate;
}
