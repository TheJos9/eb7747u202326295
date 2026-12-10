package com.coldchain.storage.platform.interfaces.rest;

import com.coldchain.storage.platform.u202312188.interfaces.rest.dto.ApiErrorResponse;
import org.springframework.context.MessageSource; import org.springframework.http.*; import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.http.converter.HttpMessageNotReadableException; import org.springframework.web.bind.annotation.*; import java.util.Locale;

@RestControllerAdvice
public class GlobalExceptionHandler {
    private final MessageSource messages; public GlobalExceptionHandler(MessageSource messages){this.messages=messages;}
    @ExceptionHandler({MethodArgumentNotValidException.class,HttpMessageNotReadableException.class})
    public ResponseEntity<ApiErrorResponse> badRequest(Exception ex,Locale locale){return ResponseEntity.badRequest().body(new ApiErrorResponse(400,messages.getMessage("request.invalid",null,"Invalid request data",locale)));}
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiErrorResponse> unexpected(Exception ex,Locale locale){return ResponseEntity.internalServerError().body(new ApiErrorResponse(500,messages.getMessage("error.unexpected",null,"Unexpected internal error",locale)));}
}
