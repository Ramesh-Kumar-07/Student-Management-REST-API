package in.ramesh.ExceptionHandling.exception;

import in.ramesh.ExceptionHandling.dto.ValidationExceptionResponseDTO;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

//@ControllerAdvice
@RestControllerAdvice
/*
 Both Annotations used for centralized exception handling in Spring applications.
 @ControllerAdvice annotation is used for to tells Spring :"This class contains common logic that should be applied to multiple controllers"
 But in @RestControlerAdvice The response is automatically treated as the HTTP response body,
 rather than being interpreted as a view name.
@RestControllerAdvice does not itself handle exceptions.
It establishes the class as global controller advice. @ExceptionHandler is what tells Spring which method handles which exception.
*/
public class GlobalExceptionHandler {

    // validationNotFollows Exception Handle that in StudentRequestDTO
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ValidationExceptionResponseDTO> handleValidationException(MethodArgumentNotValidException ex , HttpServletRequest req) {
        Map<String, String> fieldErrors = new HashMap<>();
        ex.getBindingResult().getFieldErrors().forEach(error -> {
            fieldErrors.put(error.getField(), error.getDefaultMessage());
        });

        ValidationExceptionResponseDTO validationExceptionResponseDTO = new ValidationExceptionResponseDTO(
                LocalDateTime.now(),
                HttpStatus.BAD_REQUEST.value(),
                HttpStatus.BAD_REQUEST.getReasonPhrase(),
                "Validation Failed",
                req.getRequestURL(),
                fieldErrors
        );
        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(validationExceptionResponseDTO);
    }

    // Resource Not Found  / null values exceptions
    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<String> handleResourceNotFoundException(ResourceNotFoundException e) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
    }

    //Runtime Exception Handler
    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<String> handleRuntimeException(RuntimeException e) {
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());
    }

    //Generic Exception Handle all exception
    @ExceptionHandler(Exception.class)
    public ResponseEntity<String> handleGenericException(Exception e) {
        return ResponseEntity.internalServerError().body("Something went wrong");
    }
}
//🟡 Exception flow ->
//       if any exception arrived at service layer or repository layer then it can not directly redirect to controller and sent exception to client
//       that can happen when we can't handle exceptions our self. But now here if any exceptions rise then it redirect to that GlobalExceptionHandler bz
//       because here we used RestCOntrollerAdvice annotation that indices that class contains common logic.