package com.employee.Exception;

public class NoSuchEmpExistsException extends RuntimeException{
    public NoSuchEmpExistsException(String msg){
        super(msg);
    }
}
