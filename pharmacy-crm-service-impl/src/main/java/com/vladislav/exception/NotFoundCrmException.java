package com.vladislav.exception;

public class NotFoundCrmException extends RuntimeException {

  public NotFoundCrmException() {
    super("Object is not found in the database");
  }
}
