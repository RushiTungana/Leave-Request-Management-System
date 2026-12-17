package com.demo.exception;


public class LeaveException extends Exception {

    public LeaveException(String msg) {
        super(msg);
    }

    public LeaveException(String msg, Throwable cause) {
        super(msg, cause);
    }
}
