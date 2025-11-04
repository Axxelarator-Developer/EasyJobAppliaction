package EasyJob.EasyJob.Application.controller;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.util.HashMap;
import java.util.Map;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<Map<String,String>> handleDataIntegrityViolation(DataIntegrityViolationException ex){
        Map<String,String> errorResponse = new HashMap<>();

        String message = ex.getRootCause() != null ? ex.getRootCause().getMessage() : ex.getMessage();

        if (message != null && (message.contains("Duplicate entry") || message.contains("Unique violation"))){
            if (message.contains("email")){
                errorResponse.put("Error","Email นี้ถูกใช้งานไปแล้ว");
            } else if (message.contains("username")) {
                errorResponse.put("Error","Username นี้ถูกใช้ไปแล้ว");
            }else {
                errorResponse.put("Error","ข้อมูลที่กรอกซ้ำกับที่มีอยู่ในระบบ");
            }
        } else {
            errorResponse.put("Error","ข้อผิดพลาดของข้อมูลไม่สมบูรณ์");
        }
        return new ResponseEntity<>(errorResponse, HttpStatus.CONFLICT);
    }
}
