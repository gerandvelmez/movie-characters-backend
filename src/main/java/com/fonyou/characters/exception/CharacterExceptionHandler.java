package com.fonyou.characters.exception;

import com.fonyou.characters.dto.ErrorDto;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;


@Slf4j
@RestControllerAdvice
public class CharacterExceptionHandler {

  @ExceptionHandler(NotFoundException.class)
  public ResponseEntity<ErrorDto> handleNotFoundException(NotFoundException ex) {
    log.error("NotFoundException: {}", ex.getMessage(), ex);
    return new ResponseEntity<>(
        new ErrorDto(ex.getMessage(), ex.getErrorCode()), HttpStatus.NOT_FOUND);
  }
}