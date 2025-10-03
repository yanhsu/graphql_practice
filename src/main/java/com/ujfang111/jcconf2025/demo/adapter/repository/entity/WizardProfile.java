package com.ujfang111.jcconf2025.demo.adapter.repository.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;
import org.hibernate.annotations.ColumnDefault;

import java.time.Instant;

@Data
@Entity
@Table(name = "WIZARD_PROFILE")
public class WizardProfile {
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Id
  @Column(name = "ID")
  private Long id;

  @Size(max = 64)
  @NotNull
  @Column(name = "WIZARD_LABEL", nullable = false, length = 64)
  private String wizardLabel;

  @Size(max = 64)
  @Column(name = "WAND_CORE", length = 64)
  private String wandCore;

  @Size(max = 64)
  @Column(name = "PET", length = 64)
  private String pet;

  @Size(max = 64)
  @Column(name = "SPECIALTY", length = 64)
  private String specialty;

  @ColumnDefault("CURRENT_TIMESTAMP")
  @Column(name = "UPDATED_AT")
  private Instant updatedAt;

}
