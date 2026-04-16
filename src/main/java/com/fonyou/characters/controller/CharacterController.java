package com.fonyou.characters.controller;

import com.fonyou.characters.dto.PageableResponseDto;
import com.fonyou.characters.dto.RequestDto;
import com.fonyou.characters.dto.ResponseDto;
import com.fonyou.characters.service.CharacterService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/personajes")
@RequiredArgsConstructor
public class CharacterController {

  private final CharacterService characterService;

  @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
  public ResponseEntity<ResponseDto> createCharacter(@RequestPart("personaje") RequestDto character,
      @RequestPart("imagen") MultipartFile image) throws Exception {
    var response = characterService.createCharacter(character, image);
    return new ResponseEntity<>(
        new ResponseDto(HttpStatus.CREATED.value(), "Personaje creado exitosamente", response),
        HttpStatus.CREATED);
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<ResponseDto> deleteCharacterById(@PathVariable Long id) {
    characterService.deleteCharacterById(id);
    return new ResponseEntity<>(
        new ResponseDto(HttpStatus.OK.value(), "Personaje eliminado exitosamente", null),
        HttpStatus.OK);
  }

  @PutMapping(value = "/{id}", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
  public ResponseEntity<ResponseDto> updateCharacterById(
      @PathVariable Long id, @RequestPart("personaje") RequestDto character,
      @RequestPart(value = "imagen", required = false) MultipartFile image) throws Exception {
    var response = characterService.updateCharacterById(id, character, image);
    return new ResponseEntity<>(
        new ResponseDto(HttpStatus.OK.value(), "Personaje actualizado exitosamente", response),
        HttpStatus.OK);
  }

  @GetMapping(produces = MediaType.APPLICATION_JSON_VALUE)
  public ResponseEntity<PageableResponseDto> getAllCharacters(
      @RequestParam(value = "page", defaultValue = "0") int page,
      @RequestParam(value = "size", defaultValue = "10") int size,
      @RequestParam(value = "sortBy", defaultValue = "name") String sortBy,
      @RequestParam(value = "sortDir", defaultValue = "asc") String sortDir) {
    var response = characterService.getAllCharacters(page, size, sortBy, sortDir);
    return new ResponseEntity<>(response, HttpStatus.OK);
  }

  @GetMapping("/{id}")
  public ResponseEntity<ResponseDto> getCharacterById(@PathVariable Long id) {
    var response = characterService.getCharacterById(id);
    return new ResponseEntity<>(
        new ResponseDto(HttpStatus.OK.value(), "Personaje encontrado exitosamente", response),
        HttpStatus.OK);
  }
}