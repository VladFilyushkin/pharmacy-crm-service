package com.vladislav.advice;

import com.vladislav.exception.AlreadyExistsCrmException;
import com.vladislav.exception.NotFoundCrmException;
import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
@Order(Ordered.HIGHEST_PRECEDENCE)
public class GlobalExceptionHandler {

  @ExceptionHandler(NotFoundCrmException.class)
  @ResponseStatus(HttpStatus.BAD_REQUEST)
  public String handleNotFoundCrmException(NotFoundCrmException notFoundCrmException) {
    return notFoundCrmException.getMessage();
  }

  @ExceptionHandler(AlreadyExistsCrmException.class)
  @ResponseStatus(HttpStatus.CONFLICT)
  public String alreadyExistsCrmException(AlreadyExistsCrmException alreadyExistsCrmException) {
    return alreadyExistsCrmException.getMessage();

  }
}
