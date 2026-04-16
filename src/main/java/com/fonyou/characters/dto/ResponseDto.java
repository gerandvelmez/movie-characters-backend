package com.fonyou.characters.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class ResponseDto {

  private int codeResponse;
  private String responseDescription;
  private RequestDto requestDto;
}
