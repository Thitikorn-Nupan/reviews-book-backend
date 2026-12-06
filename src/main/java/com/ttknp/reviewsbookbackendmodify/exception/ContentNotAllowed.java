package com.ttknp.reviewsbookbackendmodify.exception;


public class ContentNotAllowed extends RuntimeException {

    public ContentNotAllowed(Exception exception) {
        super(exception.getMessage(), exception);
    }


}