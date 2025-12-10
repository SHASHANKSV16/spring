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
public class Door {

    private int id;
    private String material;
    private String type;
    private String color;
    private int height;
    private int width;
    private boolean sliding;
    private int price;
}
