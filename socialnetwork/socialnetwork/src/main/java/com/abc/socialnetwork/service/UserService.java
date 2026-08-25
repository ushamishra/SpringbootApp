package com.abc.socialnetwork.service;

import com.abc.socialnetwork.customexception.UserNotFoundException;
import com.abc.socialnetwork.entities.UserData;
import com.abc.socialnetwork.repository.UserDataInterface;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserService {

    @Autowired
    UserDataInterface userRepository;

    public Optional<UserData> getOneUser(long id){
        {

            Optional<UserData>  userData = userRepository.findById(id);
            return  userData;
        }
    }

    public UserData updateUser(UserData userData) throws UserNotFoundException {
        {

            //this user is in DB
            Optional<UserData>  dbUser = userRepository.findById(userData.getUser_id());
            UserData user  = dbUser.get();

            if(user!= null) {

                userRepository.save(userData);
                return userData;

            }
            else
                throw new UserNotFoundException("User is not present in the database");


        }
    }
}
