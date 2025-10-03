package com.ujfang111.jcconf2025.demo.adapter.repository.entity;

import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.ColumnDefault;

import java.time.Instant;

@Data
@Entity
@Table(name = "WIZARD")
public class Wizard {
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Id
  @Column(name = "ID")
  private Long id;

  @Column(name = "WIZARD_LABEL", nullable = false, length = 64)
  private String wizardLabel;

  @Column(name = "WIZARD_NAME", nullable = false, length = 128)
  private String wizardName;

  @ColumnDefault("'Live'")
  @Column(name = "STATUS", nullable = false, length = 32)
  private String status;

  @Column(name = "VAULT_NUMBER", length = 128)
  private String vaultNumber;

  @Column(name = "BLOOD_STATUS", length = 128)
  private String bloodStatus;

  @ColumnDefault("CURRENT_TIMESTAMP")
  @Column(name = "CREATED_AT")
  private Instant createdAt;

  @ColumnDefault("CURRENT_TIMESTAMP")
  @Column(name = "UPDATED_AT")
  private Instant updatedAt;
}
