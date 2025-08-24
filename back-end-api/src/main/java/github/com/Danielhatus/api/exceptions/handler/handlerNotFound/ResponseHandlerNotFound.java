package github.com.Danielhatus.api.exceptions.handler.handlerNotFound;

import github.com.Danielhatus.api.exceptions.reponseBodyException.ResponseBodyException;
import github.com.Danielhatus.api.exceptions.typeExceptions.NotFound;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.time.LocalDateTime;

@ControllerAdvice
public class ResponseHandlerNotFound {
@ExceptionHandler(NotFound.class)
    public ResponseEntity<ResponseBodyException> handlerNotFoundException(NotFound exception){
    HttpStatus status=HttpStatus.NOT_FOUND;
    ResponseBodyException responseBodyException=new ResponseBodyException(exception.getMessage(), LocalDateTime.now(),
            status.name(), status.value());
    return new ResponseEntity<ResponseBodyException>(responseBodyException,status);
}
}
