package algo.teatimeback.managers;

import algo.teatimeback.dto.ErrorResponse;
import algo.teatimeback.exceptions.UserAlreadyExist;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(UserAlreadyExist.class)
    public ResponseEntity<ErrorResponse> handleUserAlreadyExist(UserAlreadyExist userAlreadyExist) {
        ErrorResponse error = new ErrorResponse(
                HttpStatus.CONFLICT.value(),
                userAlreadyExist.getMessage()
        );
        return new ResponseEntity<>(error, HttpStatus.CONFLICT);
    }

}
