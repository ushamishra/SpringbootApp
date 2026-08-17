package com.abc.socialnetwork.controller;


import com.abc.socialnetwork.entities.UserData;
import com.abc.socialnetwork.repository.UserDataInterface;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController {



    @Autowired
    private UserDataInterface userDataInterface;



//    getUser()
//
     @PostMapping("/registeruser")
     public ResponseEntity<UserData> addUser(@RequestBody  UserData user){

        UserData userdata = userDataInterface.save(user);

         return ResponseEntity.status(HttpStatus.CREATED)
                 .header("User-Status","Registered")
                 .body(userdata);

     }
//
//     updateUser()
//
//     deleteUser()
}
