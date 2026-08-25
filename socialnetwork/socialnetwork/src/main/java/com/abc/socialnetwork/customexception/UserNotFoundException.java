package com.abc.socialnetwork.customexception;

public class UserNotFoundException extends Exception{

    private String message;

    public UserNotFoundException(String messaage){

        this.message = message;
    }

}
