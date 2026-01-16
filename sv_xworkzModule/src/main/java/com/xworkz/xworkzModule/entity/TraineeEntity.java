package com.xworkz.xworkzModule.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

import javax.persistence.*;
import java.io.Serializable;

@Data
@AllArgsConstructor
@NoArgsConstructor
@ToString
@Entity
@Table(name = "Trainee_Data")
public class TraineeEntity {
    @Id
    @Column(name = "trainee_id")
    @GeneratedValue(strategy = GenerationType.IDENTITY )
    int id;
    @Column(name = "name")
    String name;
    @Column(name = "email")
    String email;
    @Column(name = "phone")
    Long phone;
    @Column(name = "age")
    int age;
    @Column(name = "gender")
    String gender;
    @Column(name = "address")
    String address;
    @Column(name = "password")
    String password;

}
