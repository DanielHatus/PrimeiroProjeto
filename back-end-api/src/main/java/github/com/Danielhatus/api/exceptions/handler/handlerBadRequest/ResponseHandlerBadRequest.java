package github.com.Danielhatus.api.exceptions.handler.handlerBadRequest;

import github.com.Danielhatus.api.exceptions.reponseBodyException.ResponseBodyException;
import github.com.Danielhatus.api.exceptions.typeExceptions.BadRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.time.LocalDateTime;

@ControllerAdvice
public class ResponseHandlerBadRequest {
    @ExceptionHandler(BadRequest.class)
    public ResponseEntity<ResponseBodyException> handlerNotFound(BadRequest exception){
        HttpStatus status=HttpStatus.BAD_REQUEST;
        ResponseBodyException responseBodyException=new ResponseBodyException(exception.getMessage(), LocalDateTime.now(),status.name(),
                status.value());
        return new ResponseEntity<ResponseBodyException>(responseBodyException,status);
    }
}
