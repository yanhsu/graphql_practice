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
@Table(name = "WIZARD_HOUSE_AFFILIATION")
public class WizardHouseAffiliation {
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Id
  @Column(name = "ID")
  private Long id;

  @Size(max = 64)
  @NotNull
  @Column(name = "WIZARD_LABEL", nullable = false, length = 64)
  private String wizardLabel;

  @Size(max = 64)
  @NotNull
  @Column(name = "HOUSE_NAME", nullable = false, length = 64)
  private String houseName;

  @Size(max = 64)
  @NotNull
  @Column(name = "REGION", nullable = false, length = 64)
  private String region;

  @Column(name = "START_DATE")
  private LocalDate startDate;

  @Column(name = "END_DATE")
  private LocalDate endDate;

  @ColumnDefault("CURRENT_TIMESTAMP")
  @Column(name = "UPDATED_AT")
  private Instant updatedAt;

}
