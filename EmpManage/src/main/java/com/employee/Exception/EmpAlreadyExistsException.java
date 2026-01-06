package com.employee.Exception;

public class EmpAlreadyExistsException extends RuntimeException {
    public EmpAlreadyExistsException(String msg)
    {
        super(msg);
    }
}
