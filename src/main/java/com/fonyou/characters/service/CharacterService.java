package com.fonyou.characters.service;

import com.fonyou.characters.dto.PageableResponseDto;
import com.fonyou.characters.dto.RequestDto;
import java.io.IOException;
import org.springframework.web.multipart.MultipartFile;

public interface CharacterService {

  RequestDto createCharacter(RequestDto requestDto, MultipartFile image) throws IOException;

  RequestDto getCharacterById(Long id);

  PageableResponseDto getAllCharacters(int page, int size, String sortBy, String sortDir);

  void deleteCharacterById(Long id);

  RequestDto updateCharacterById(Long id, RequestDto requestDto, MultipartFile image)
      throws IOException;
}
