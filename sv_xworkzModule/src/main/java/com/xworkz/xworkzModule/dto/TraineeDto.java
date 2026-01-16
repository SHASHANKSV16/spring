package com.xworkz.xworkzModule.dto;

import com.sun.istack.NotNull;
import lombok.*;

import java.io.Serializable;
@Data
@AllArgsConstructor
@NoArgsConstructor
@ToString

public class TraineeDto implements Serializable {


    int id;
    String name;
    String email;
    Long phone;
    int age;
    String gender;
    String address;
    String password;
}
