package com.Tsheps.VolunteerManagementApp.exception;

public class InvalidLoginCredentialsException extends RuntimeException {
    public  InvalidLoginCredentialsException(Exception e){
    super("Username or password incorrect!");
    }
}
