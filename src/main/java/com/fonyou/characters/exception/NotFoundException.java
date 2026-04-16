package com.fonyou.characters.exception;

import lombok.Getter;

@Getter
public class NotFoundException extends RuntimeException {

  private final int errorCode;

  public NotFoundException(String message, int code) {
    super(message);
    this.errorCode = code;
  }
}
