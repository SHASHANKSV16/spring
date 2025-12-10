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
public class Games {

    private int id;
    private String gameName;
    private String developer;
    private String genre;
    private String platform;
    private double sizeInGB;
    private double rating;
    private boolean multiplayer;
}
