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
public class Calender {

    private int id;
    private String year;
    private String type;
    private String language;
    private int totalPages;
    private String size;
    private boolean wallMounted;
    private int price;
}
