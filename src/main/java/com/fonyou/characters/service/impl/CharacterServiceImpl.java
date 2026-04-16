package com.fonyou.characters.service.impl;

import com.fonyou.characters.dto.PageableResponseDto;
import com.fonyou.characters.dto.RequestDto;
import com.fonyou.characters.exception.NotFoundException;
import com.fonyou.characters.model.CharacterModel;
import com.fonyou.characters.repository.CharacterRepository;
import com.fonyou.characters.service.CharacterService;
import com.fonyou.characters.util.ImageProperties;
import java.io.IOException;
import java.util.stream.Collectors;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
@RequiredArgsConstructor
@Slf4j
public class CharacterServiceImpl implements CharacterService {

  private final ImageProperties imageProperties;
  private final CharacterRepository characterRepository;

  @Override
  public RequestDto createCharacter(RequestDto requestDto, MultipartFile image)
      throws IOException {

    if (image == null || image.isEmpty()) {
      throw new RuntimeException("La imagen es obligatoria");
    }

    String extension = getExtension(image.getOriginalFilename()).toLowerCase();

    if (!imageProperties.getAllowedExtensions().contains(extension)) {
      throw new RuntimeException("image inválida");
    }

    CharacterModel character = new CharacterModel();
    character.setName(requestDto.getName());
    character.setDescription(requestDto.getDescription());
    character.setIdentification(requestDto.getIdentification());
    character.setRole(requestDto.getRole());
    character.setImage(image.getBytes());
    character.setImageType(image.getContentType());
    CharacterModel model = characterRepository.save(character);
    log.info("Personaje creado con ID: {}", model.getId());
    return buildDto(model);
  }

  @Override
  public RequestDto getCharacterById(Long id) {
    log.info("Personaje {} no está en cache, obteniendo de la base de datos", id);
    var character = characterRepository.findById(id)
        .orElseThrow(() -> new NotFoundException("Personaje no encontrado: " + id, 404));
    return buildDto(character);
  }

  @Override
  public PageableResponseDto getAllCharacters(int page, int size, String sortBy, String sortDir) {
    String validSortBy = validarCampoOrdenamiento(sortBy);
    Sort.Direction direction =
        "desc".equalsIgnoreCase(sortDir) ? Sort.Direction.DESC : Sort.Direction.ASC;
    Sort sort = Sort.by(direction, validSortBy);
    Pageable pageable = PageRequest.of(page, size, sort);
    Page<CharacterModel> characterPage = characterRepository.findAll(pageable);
    var characterList = characterPage.getContent()
        .stream()
        .map(this::buildDto)
        .collect(Collectors.toList());
    PageableResponseDto response = new PageableResponseDto();
    response.setContent(characterList);
    response.setPageNumber(characterPage.getNumber());
    response.setPageSize(characterPage.getSize());
    response.setTotalElements(characterPage.getTotalElements());
    response.setTotalPages(characterPage.getTotalPages());
    response.setLastPage(characterPage.isLast());
    return response;
  }

  @Override
  public void deleteCharacterById(Long id) {
    var character = characterRepository.findById(id)
        .orElseThrow(() -> new NotFoundException("Personaje no encontrado: " + id, 404));
    characterRepository.deleteById(character.getId());
    log.info("Personaje {} eliminado y cache limpiado", id);
  }

  @Override
  public RequestDto updateCharacterById(Long id, RequestDto requestDto, MultipartFile image)
      throws IOException {
    var character = characterRepository.findById(id)
        .orElseThrow(() -> new NotFoundException("Personaje no encontrado: " + id, 404));
    character.setName(requestDto.getName());
    character.setDescription(requestDto.getDescription());
    character.setIdentification(requestDto.getIdentification());
    character.setRole(requestDto.getRole());
    if (image != null && !image.isEmpty()) {
      String extension = getExtension(image.getOriginalFilename()).toLowerCase();
      if (!imageProperties.getAllowedExtensions().contains(extension)) {
        throw new RuntimeException("image inválida");
      }
      character.setImage(image.getBytes());
      character.setImageType(image.getContentType());
    }
    CharacterModel model = characterRepository.save(character);
    RequestDto dto = buildDto(model);
    log.info("Personaje {} actualizado...", id);
    return dto;
  }

  private RequestDto buildDto(CharacterModel model) {
    RequestDto dto = new RequestDto();
    dto.setId(model.getId());
    dto.setName(model.getName());
    dto.setDescription(model.getDescription());
    dto.setImageType(model.getImageType());
    dto.setImage(model.getImage());
    dto.setCreatedAt(model.getCreatedAt().toString());
    dto.setIdentification(model.getIdentification());
    dto.setRole(model.getRole());
    return dto;
  }

  private String getExtension(String fileName) {
    if (fileName == null || !fileName.contains(".")) {
      throw new RuntimeException("Archivo sin extensión");
    }
    return fileName.substring(fileName.lastIndexOf(".") + 1).trim();
  }

  private String validarCampoOrdenamiento(String sortBy) {
    if ("createdAt".equalsIgnoreCase(sortBy) || "fecha".equalsIgnoreCase(sortBy)) {
      return "createdAt";
    }
    return "name";
  }
}