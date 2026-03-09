package org.example.peoplemailaddress.exception;

public class PersonNotFoundException extends RuntimeException{
    public PersonNotFoundException(Integer id){
        super(String.format("Person with id %d not found",id));
    }
}
