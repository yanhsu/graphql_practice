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
@Table(name = "WIZARD_QUEST_CONTRACT")
public class WizardQuestContract {
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Id
  @Column(name = "ID")
  private Long id;

  @Size(max = 64)
  @NotNull
  @Column(name = "WIZARD_LABEL", nullable = false, length = 64)
  private String wizardLabel;

  @Size(max = 256)
  @NotNull
  @Column(name = "TITLE", nullable = false, length = 256)
  private String title;

  @Size(max = 32)
  @NotNull
  @ColumnDefault("'OPEN'")
  @Column(name = "STATUS", nullable = false, length = 32)
  private String status;

  @NotNull
  @ColumnDefault("0")
  @Column(name = "REWARD", nullable = false)
  private Integer reward;

  @Column(name = "START_DATE")
  private LocalDate startDate;

  @Column(name = "END_DATE")
  private LocalDate endDate;

  @ColumnDefault("CURRENT_TIMESTAMP")
  @Column(name = "UPDATED_AT")
  private Instant updatedAt;

}
