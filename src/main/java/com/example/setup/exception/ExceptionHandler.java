package com.example.setup.exception;

import com.example.setup.constant.ErrorCode;
import com.example.setup.model.response.APIResponse;
import jakarta.validation.UnexpectedTypeException;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class ExceptionHandler {


    @org.springframework.web.bind.annotation.ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<APIResponse<Object>> handleValidation(MethodArgumentNotValidException exception) {
        APIResponse<Object> apiResponse = new APIResponse<>();

        String enumkey = exception.getFieldError().getDefaultMessage();

        ErrorCode errorCode;

        try {
             errorCode = ErrorCode.valueOf(enumkey);
        }catch (IllegalArgumentException e) {
            errorCode=  ErrorCode.INVALID_CODE;
        }




        apiResponse.setCode(errorCode.getCode());
        apiResponse.setMessage(errorCode.getMessage());

        return  ResponseEntity
                .status(errorCode.getHttpStatus())
                .body(apiResponse);
    }
    @org.springframework.web.bind.annotation.ExceptionHandler(AccessDeniedException.class)
    public ResponseEntity<APIResponse<Object>> handleAccessDinedException(AccessDeniedException exception) {
        ErrorCode errorCode = ErrorCode.UNAUTHORIZED;
        APIResponse<Object> apiResponse = new APIResponse<>();
        apiResponse.setCode(errorCode.getCode());
        apiResponse.setMessage(errorCode.getMessage());

        return  ResponseEntity
                .status(errorCode.getHttpStatus())
                .body(apiResponse);
    }


    @org.springframework.web.bind.annotation.ExceptionHandler(GlobalException.class)
    public ResponseEntity<APIResponse<Object>> globalException(GlobalException exception) {
        ErrorCode errorCode = exception.getErrorCode();
        APIResponse<Object> apiResponse = new APIResponse<>();
        apiResponse.setCode(errorCode.getCode());
        apiResponse.setMessage(errorCode.getMessage());

        return  ResponseEntity
                .status(errorCode.getHttpStatus())
                .body(apiResponse);
    }

//    @org.springframework.web.bind.annotation.ExceptionHandler(HttpMessageNotReadableException.class)
//    public ResponseEntity<APIResponse<Object>> httpMessageNotReadableException(HttpMessageNotReadableException exception) {
//        APIResponse<Object> apiResponse = new APIResponse<>();
//        apiResponse.setCode(ErrorCode.NOT_FOUND_ENUM.getCode());
//        apiResponse.setMessage(ErrorCode.NOT_FOUND_ENUM.getMessage());
//        return  ResponseEntity
//                .status(ErrorCode.NOT_FOUND_ENUM.getHttpStatus())
//                .body(apiResponse);
//    }


}
