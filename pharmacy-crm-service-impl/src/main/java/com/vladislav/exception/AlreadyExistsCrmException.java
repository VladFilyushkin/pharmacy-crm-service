package com.vladislav.exception;

public class AlreadyExistsCrmException extends RuntimeException {

  public AlreadyExistsCrmException(String message) {
    super(message);
  }
}
