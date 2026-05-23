package com.example.student_ms.exception;

public class StudentNotFoundException extends RuntimeException{
    public StudentNotFoundException (String message){
        super(message);
    }
}
