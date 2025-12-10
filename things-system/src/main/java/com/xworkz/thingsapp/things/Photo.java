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
public class Photo {

    private int id;
    private String title;
    private String photographer;
    private String location;
    private String resolution;
    private double sizeInMB;
    private String format;
    private boolean colored;
}
