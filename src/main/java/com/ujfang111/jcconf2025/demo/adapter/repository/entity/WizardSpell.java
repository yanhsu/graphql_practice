package com.ujfang111.jcconf2025.demo.adapter.repository.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;
import org.hibernate.annotations.ColumnDefault;

import java.time.Instant;
import java.time.LocalDate;

@Data
@Entity
@Table(name = "WIZARD_SPELL")
public class WizardSpell {
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Id
  @Column(name = "ID")
  private Long id;

  @Size(max = 64)
  @NotNull
  @Column(name = "WIZARD_LABEL", nullable = false, length = 64)
  private String wizardLabel;

  @Size(max = 128)
  @NotNull
  @Column(name = "SPELL_NAME", nullable = false, length = 128)
  private String spellName;

  @NotNull
  @ColumnDefault("1")
  @Column(name = "LEVEL", nullable = false)
  private Integer level;

  @Column(name = "LEARNED_AT")
  private LocalDate learnedAt;

  @ColumnDefault("CURRENT_TIMESTAMP")
  @Column(name = "UPDATED_AT")
  private Instant updatedAt;

}
