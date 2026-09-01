package com.abc.socialnetwork.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Data;
import org.hibernate.validator.constraints.Length;

import java.util.List;

@Data
@Entity
@Table(name="UserData")
public class UserData {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    long user_id;

    @NotBlank
    @Length(min=2,message="Name can not be less than 2 characters")
    private String name;


    @NotEmpty
    private String address;


    @Pattern(regexp="[\\d]{10}",message="The phone number is a numeric string of 10 digit")
    @Column(name = "contact_number")
    private String phNo;

    private List<String> hobbies;

    @Column(name = "user_name")
    private String userName;

    private String password;



}
