package com.abc.socialnetwork.controller;


import com.abc.socialnetwork.customexception.UserNotFoundException;
import com.abc.socialnetwork.entities.UserData;
import com.abc.socialnetwork.repository.UserDataInterface;
import com.abc.socialnetwork.service.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
public class UserController {



    @Autowired
    private UserDataInterface userDataInterface;

    @Autowired
    UserService userService;


     @GetMapping("/getAllUsers")
     public ResponseEntity getUsers(){

         List<UserData> allUsers = userDataInterface.findAll();

         return ResponseEntity.status(HttpStatus.OK).body(allUsers);



     }

    @GetMapping("/getUser/{id}")
    public ResponseEntity getUser(@PathVariable Long id) throws UserNotFoundException {

        Optional<UserData> oneUser  = userService.getOneUser(id);


        if (oneUser.isPresent())
        return ResponseEntity.status(HttpStatus.OK).body(oneUser);
        else
            throw new UserNotFoundException("This user is not present in our databased");

    }



//
     @PostMapping("/registeruser")
     public ResponseEntity<UserData> addUser(@Valid @RequestBody  UserData user){




             UserData userdata = userDataInterface.save(user);

             return ResponseEntity.status(HttpStatus.CREATED)
                     .header("User-Status", "Registered")
                     .body(userdata);


     }
//
    @PutMapping("/updateUser")
     public ResponseEntity<UserData> updateUser(@RequestBody UserData user) throws UserNotFoundException {

         UserData userData = userService.updateUser(user);

         return ResponseEntity.status(HttpStatus.OK).body(userData);

     }


//
    @DeleteMapping("/deleteuser/{id}")
   public ResponseEntity  deleteUser(@PathVariable long id){

         userDataInterface.deleteById(id);

         return ResponseEntity.status(HttpStatus.OK).body("The user is deleted");


   }
}
