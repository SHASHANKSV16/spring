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
public class MobileApps {

    private int id;
    private String appName;
    private String developer;
    private String category;
    private double sizeInMB;
    private Long downloads;
    private double rating;
    private boolean paid;
}
