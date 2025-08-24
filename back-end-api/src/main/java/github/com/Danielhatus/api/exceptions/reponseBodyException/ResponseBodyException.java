package github.com.Danielhatus.api.exceptions.reponseBodyException;

import java.time.LocalDateTime;

public class ResponseBodyException {
    private final String message;
    private final LocalDateTime timeStamp;
    private final String statusName;
    private final int statusCode;

    public ResponseBodyException(String message,LocalDateTime timeStamp,String statusName,int statusCode){
    this.message=message;
    this.timeStamp=timeStamp;
    this.statusName=statusName;
    this.statusCode=statusCode;
    }

    public String getMessage() {
        return message;
    }

    public LocalDateTime getTimeStamp() {
        return timeStamp;
    }

    public String getStatusName() {
        return statusName;
    }

    public int getStatusCode() {
        return statusCode;
    }
}
