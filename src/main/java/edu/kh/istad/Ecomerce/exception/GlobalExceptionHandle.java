package edu.kh.istad.Ecomerce.exception;


import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandle {


    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ProblemDetail handle (MethodArgumentNotValidException e) {
        List<Map<String, Object>> errorList = new ArrayList<>();
        e.getFieldErrors().forEach(fieldError -> {
            Map<String, Object> errorObj = new HashMap<>();
            errorObj.put("Fiald", fieldError.getField());
            errorObj.put("reason", fieldError.getDefaultMessage());
            errorList.add(errorObj);
        });
        ProblemDetail pd=ProblemDetail.forStatusAndDetail(
                e.getStatusCode(),
                "Validation fialed"
        );
        pd.setProperty("error", errorList);
        return pd;
    }



    @ExceptionHandler(ResponseStatusException.class)
    public ResponseEntity <ApiErrorRespone<?>> handle(ResponseStatusException e){
        ApiErrorRespone<?> body=ApiErrorRespone.builder()
                .code(e.getStatusCode().toString())
                .message(e.getReason())
                .build();
        return ResponseEntity.status(e.getStatusCode()).body(body);



    }

}
