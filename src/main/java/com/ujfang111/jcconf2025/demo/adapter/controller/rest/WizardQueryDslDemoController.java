package com.ujfang111.jcconf2025.demo.adapter.controller.rest;

import com.querydsl.core.types.Predicate;
import com.ujfang111.jcconf2025.demo.adapter.repository.*;
import com.ujfang111.jcconf2025.demo.adapter.repository.entity.Wizard;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.querydsl.binding.QuerydslPredicate;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping(path = "/rest")
@RestController
public class WizardQueryDslDemoController {

  final WizardRepository wizardRepository;
  final WizardHouseAffiliationRepository wizardHouseAffiliationRepository;
  final WizardProfileRepository wizardProfileRepository;
  final WizardQuestContractRepository wizardQuestContractRepository;
  final WizardSpellRepository wizardSpellRepository;

  public WizardQueryDslDemoController(WizardRepository wizardRepository,
                                      WizardHouseAffiliationRepository wizardHouseAffiliationRepository,
                                      WizardProfileRepository wizardProfileRepository,
                                      WizardQuestContractRepository wizardQuestContractRepository,
                                      WizardSpellRepository wizardSpellRepository) {
    this.wizardRepository = wizardRepository;
    this.wizardHouseAffiliationRepository = wizardHouseAffiliationRepository;
    this.wizardProfileRepository = wizardProfileRepository;
    this.wizardQuestContractRepository = wizardQuestContractRepository;
    this.wizardSpellRepository = wizardSpellRepository;
  }

  @GetMapping("/wizard/search")
  public ResponseEntity<Page<Wizard>> getWizard
          (@QuerydslPredicate(root = Wizard.class) Predicate predicate, final Pageable pageable) {
    return ResponseEntity.ok(wizardRepository.findAll(predicate, pageable));
  }
  




}
