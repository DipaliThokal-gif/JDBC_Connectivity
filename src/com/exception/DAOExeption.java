package com.exception;

public class DAOExeption extends RuntimeException {


    public DAOExeption(String message) {
        super(message);
    }


    public DAOExeption(String message, Throwable cause) {
        super(message,cause);
    }


}
