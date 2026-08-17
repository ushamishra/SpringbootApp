package com.abc.socialnetwork.entities;

import jakarta.persistence.*;
import lombok.Data;

import java.util.List;

@Data
@Entity
@Table(name="UserData")
public class UserData {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    long user_id;

    private String name;


    private String address;

    @Column(name = "contact_number")
    private String phNo;

    private List<String> hobbies;

    @Column(name = "user_name")
    private String userName;

    private String password;



}
