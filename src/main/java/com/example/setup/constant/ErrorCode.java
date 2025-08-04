package com.example.setup.constant;

import lombok.Getter;
import org.springframework.http.HttpStatus;

@Getter
public enum ErrorCode {
    /* ================== ERROR_ENUM ================= */
    EMAIL_EXITED(org.apache.http.HttpStatus.SC_BAD_REQUEST, "email existed!",HttpStatus.BAD_REQUEST),
    PHONE_EXITED(org.apache.http.HttpStatus.SC_BAD_REQUEST, "phone existed!",HttpStatus.BAD_REQUEST),
    INVALID_CREDENTIALS(org.apache.http.HttpStatus.SC_BAD_REQUEST, "Username or password invalid!",HttpStatus.BAD_REQUEST),
    PASSWORD_TOO_SHORT(org.apache.http.HttpStatus.SC_BAD_REQUEST, "Password must be at least 6 characters long!",HttpStatus.BAD_REQUEST),
    INVALID_PHONE_NUMBER(org.apache.http.HttpStatus.SC_BAD_REQUEST, "Invalid phone number!",HttpStatus.BAD_REQUEST),
    INVALID_EMAIL(org.apache.http.HttpStatus.SC_BAD_REQUEST, "Invalid email address!",HttpStatus.BAD_REQUEST),
    FULL_NAME_REQUIRED(org.apache.http.HttpStatus.SC_BAD_REQUEST, "Full name cannot be blank!",HttpStatus.BAD_REQUEST),
    EMPTY_TOKEN(org.apache.http.HttpStatus.SC_UNAUTHORIZED, "Empty token!",HttpStatus.UNAUTHORIZED),
    EXPIRED_TOKEN(org.apache.http.HttpStatus.SC_UNAUTHORIZED, "Expired token!",HttpStatus.UNAUTHORIZED),
    INVALID_TOKEN(org.apache.http.HttpStatus.SC_UNAUTHORIZED, "Invalid token!",HttpStatus.UNAUTHORIZED),
    NOT_MATCH_TOKEN(org.apache.http.HttpStatus.SC_UNAUTHORIZED, "token does not match locally computed signature!",HttpStatus.UNAUTHORIZED),
    INVALID_CODE(org.apache.http.HttpStatus.SC_BAD_REQUEST, "Invalid message code!",HttpStatus.BAD_REQUEST),
    OTHER(org.apache.http.HttpStatus.SC_BAD_REQUEST, null,HttpStatus.BAD_REQUEST),
    NOT_FOUND_ENUM(org.apache.http.HttpStatus.SC_NOT_FOUND, "Field enum not found",HttpStatus.NOT_FOUND),
    UNCATEGORIZED_EXCEPTION(org.apache.http.HttpStatus.SC_INTERNAL_SERVER_ERROR, null,HttpStatus.INTERNAL_SERVER_ERROR),
    UNAUTHENTICATED(org.apache.http.HttpStatus.SC_UNAUTHORIZED, "Unauthenticated!",HttpStatus.UNAUTHORIZED),
    UNAUTHORIZED(org.apache.http.HttpStatus.SC_FORBIDDEN, "You do not have permission!",HttpStatus.FORBIDDEN),
    NOT_FOUND(org.apache.http.HttpStatus.SC_NOT_FOUND, "Not found!",HttpStatus.NOT_FOUND),;


    /* =========================================== */
    private final int code;
    private final String message;
    private final HttpStatus httpStatus;

    ErrorCode(int code, String message, HttpStatus httpStatus) {
        this.code = code;
        this.message = message;
        this.httpStatus = httpStatus;
    }


}
