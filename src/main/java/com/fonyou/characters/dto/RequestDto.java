package com.fonyou.characters.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class RequestDto {

  private Long id;
  @JsonProperty("nombre")
  private String name;
  @JsonProperty("identificacion")
  private String identification;
  private String imageType;
  @JsonProperty("fecha_creacion")
  private String createdAt;
  private byte[] image;
  @JsonProperty("rol")
  private String role;
  @JsonProperty("descripcion")
  private String description;
}