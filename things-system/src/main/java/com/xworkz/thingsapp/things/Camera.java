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
public class Camera {

    private int id;
    private String brand;
    private String model;
    private int price;
    private int megapixel;
    private String lensType;
    private boolean opticalZoom;
    private boolean wifiSupport;
}
