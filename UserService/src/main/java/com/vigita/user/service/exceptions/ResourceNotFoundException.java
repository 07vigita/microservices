package com.vigita.user.service.exceptions;

public class ResourceNotFoundException extends RuntimeException{
//custom exception
    //extra properties that you want to manage
    public ResourceNotFoundException(){
        super("Resource Not Found on Server!!");
    }

    public ResourceNotFoundException (String message){
        super(message);
    }
}
