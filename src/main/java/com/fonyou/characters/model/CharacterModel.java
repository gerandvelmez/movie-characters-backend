package com.fonyou.characters.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import java.time.LocalDateTime;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "personajes")
public class CharacterModel {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;
  @Column(name = "nombre")
  private String name;
  @Column(name = "identificacion")
  private String identification;
  @Lob
  @Column(columnDefinition = "LONGBLOB", name = "imagen")
  private byte[] image;
  @Column(name = "imagen_tipo")
  private String imageType;
  @Column(name = "rol")
  private String role;
  @Column(name = "descripcion")
  private String description;
  @Column(name = "fecha_creacion")
  private LocalDateTime createdAt;

  @PrePersist
  public void prePersist() {
    this.createdAt = LocalDateTime.now();
  }
}