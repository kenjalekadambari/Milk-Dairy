package com.example.Milkdemo.Exception;
import com.example.Milkdemo.Exception.CustomerNotFoundException;
import com.example.Milkdemo.Exception.DairyOwnerNotFoundException;
import com.example.Milkdemo.Exception.ErrorResponse;
import com.example.Milkdemo.Exception.FarmerNotFoundException;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {
    private static final Logger logger= LoggerFactory.getLogger(GlobalExceptionHandler.class);
    @ExceptionHandler(CustomerNotFoundException.class)
    public ResponseEntity<Map<String,Object>> handleCustomerNotFound(CustomerNotFoundException ex)
    {
        logger.warn("customer not found : {}",ex.getMessage());
        Map<String,Object>  body=new HashMap<>() ;
        body.put("timestamp",LocalDateTime.now());
        body.put("message",ex.getMessage());
        body.put("status", HttpStatus.NOT_FOUND.value());
        return new ResponseEntity<>(body,HttpStatus.NOT_FOUND);
    }
    @ExceptionHandler(FarmerNotFoundException.class)
    public ResponseEntity<Map<String,Object>> handleFarmerNotFound(FarmerNotFoundException fx)
    {
        logger.warn("Farmer not found : {}",fx.getMessage());
        Map<String ,Object> body=new HashMap<>();
        body.put("timestamp",LocalDateTime.now());
        body.put("message",fx.getMessage());
        body.put("status",HttpStatus.NOT_FOUND.value());
        return new ResponseEntity<>(body,HttpStatus.NOT_FOUND);

    }
    @ExceptionHandler(DairyOwnerNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleOwnerNotFound(DairyOwnerNotFoundException dx, WebRequest request) {
        ErrorResponse er=new ErrorResponse(LocalDateTime.now(),dx.getMessage(),request.getDescription(false));
        return new ResponseEntity<>(er,HttpStatus.NOT_FOUND);
    }
    @ExceptionHandler(Exception.class)
    public ResponseEntity<Map<String,Object>> handlerGeneralException(Exception ex)
    {
        logger.error("unexpected error: {}",ex.getMessage(),ex);
        Map<String,Object> body=new HashMap<>();
        body.put("timestamp",LocalDateTime.now());
        body.put("message","unexpected error" +ex.getMessage());
        body.put("status",HttpStatus.INTERNAL_SERVER_ERROR.value());

        return null;
    }

}