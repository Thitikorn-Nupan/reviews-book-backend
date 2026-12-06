package com.ttknp.reviewsbookbackendmodify.exception;


import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.multipart.MaxUploadSizeExceededException;

@ControllerAdvice
public class ExceptionConfig {

    class ErrorResponse {

        private String message;
        private int status;
        private String causeClass;

        public ErrorResponse(String message, int status, String className) {
            this.message = message;
            this.status = status;
            this.causeClass = className;
        }

        public String getMessage() {
            return message;
        }

        public void setMessage(String message) {
            this.message = message;
        }

        public int getStatus() {
            return status;
        }

        public void setStatus(int status) {
            this.status = status;
        }

        public String getCauseClass() {
            return causeClass;
        }

        public void setCauseClass(String causeClass) {
            this.causeClass = causeClass;
        }
    }


    @ExceptionHandler(value = ContentNotAllowed.class)
    private ResponseEntity<ErrorResponse> getNotAllowed(ContentNotAllowed contentNotAllowed){
        return ResponseEntity
                .status(500)
                .body(new ErrorResponse(contentNotAllowed.getMessage(),500,contentNotAllowed.getCause().getClass().getName()));
    }

    // for file transfer
    @ExceptionHandler(value = MaxUploadSizeExceededException.class)
    public ResponseEntity<ErrorResponse> maxUploadSizeExceeded(MaxUploadSizeExceededException maxUploadSizeExceededException) {
        return ResponseEntity
                .status(500)
                .body(new ErrorResponse(maxUploadSizeExceededException.getMessage(),500,maxUploadSizeExceededException.getCause().getClass().getName()));

    }



}