package com.vladislav.advice;

import com.vladislav.exception.BadRequestException;
import com.vladislav.exception.NotFoundCrmException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
@Order(Ordered.HIGHEST_PRECEDENCE)
@Slf4j
public class GlobalExceptionHandler {

  @ExceptionHandler(NotFoundCrmException.class)
  @ResponseStatus(HttpStatus.BAD_REQUEST)
  public String handleNotFoundCrmException(NotFoundCrmException notFoundCrmException) {
    log.error("Not found exception: {}", notFoundCrmException.getMessage());
    return notFoundCrmException.getMessage();
  }

  @ExceptionHandler(BadRequestException.class)
  @ResponseStatus(HttpStatus.BAD_REQUEST)
  public String handleBadRequestException(BadRequestException badRequestException) {
    log.error("Bad request exception: {}", badRequestException.getMessage());
    return badRequestException.getMessage();
  }

}
