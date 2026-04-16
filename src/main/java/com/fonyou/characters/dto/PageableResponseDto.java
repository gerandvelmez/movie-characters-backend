package com.fonyou.characters.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class PageableResponseDto {

  @JsonProperty("contenido")
  private List<RequestDto> content;

  @JsonProperty("numero_pagina")
  private int pageNumber;

  @JsonProperty("tamaño_pagina")
  private int pageSize;

  @JsonProperty("total_elementos")
  private long totalElements;

  @JsonProperty("total_paginas")
  private int totalPages;

  @JsonProperty("es_ultima_pagina")
  private boolean isLastPage;
}

