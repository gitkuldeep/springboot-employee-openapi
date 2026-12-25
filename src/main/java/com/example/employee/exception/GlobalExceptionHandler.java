package com.example.employee.exception;
import com.example.employee.dto.ApiError;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.http.*;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;
import org.springframework.dao.DataIntegrityViolationException;
import java.util.*;
@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(ApiException.class)
    public ResponseEntity<ApiError> handle(ApiException e) { return error(e.status,e.getMessage(),Map.of()); }
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiError> validation(MethodArgumentNotValidException e) {
        Map<String,String> fields=new LinkedHashMap<>();
        e.getBindingResult().getFieldErrors().forEach(f -> fields.put(f.getField(),f.getDefaultMessage()));
        return error(HttpStatus.BAD_REQUEST,"Validation failed",fields);
    }
    @ExceptionHandler({HttpMessageNotReadableException.class, MethodArgumentTypeMismatchException.class})
    public ResponseEntity<ApiError> badRequest(Exception e) { return error(HttpStatus.BAD_REQUEST,"Invalid request format",Map.of()); }
    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<ApiError> conflict(DataIntegrityViolationException e) { return error(HttpStatus.CONFLICT,"Database constraint violation",Map.of()); }
    private ResponseEntity<ApiError> error(HttpStatus s,String m,Map<String,String> f) { return ResponseEntity.status(s).body(new ApiError(s.value(),m,f)); }
}
