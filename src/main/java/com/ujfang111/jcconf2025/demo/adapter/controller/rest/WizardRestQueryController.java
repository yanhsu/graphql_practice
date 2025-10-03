//package com.ujfang111.jcconf2025.demo.adapter.controller.rest;
//
//
//import com.ujfang111.jcconf2025.demo.adapter.repository.*;
//import com.ujfang111.jcconf2025.demo.adapter.repository.entity.Wizard;
//import jakarta.persistence.EntityManager;
//import jakarta.persistence.criteria.CriteriaBuilder;
//import jakarta.persistence.criteria.CriteriaQuery;
//import jakarta.persistence.criteria.Predicate;
//import jakarta.persistence.criteria.Root;
//import org.springframework.data.domain.Page;
//import org.springframework.data.domain.Pageable;
//import org.springframework.data.querydsl.binding.QuerydslPredicate;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.RequestMapping;
//import org.springframework.web.bind.annotation.RestController;
//
//import java.util.List;
//
//import static com.ujfang111.jcconf2025.demo.adapter.repository.qsdl.QueryConstants.*;
//import static com.ujfang111.jcconf2025.demo.adapter.repository.qsdl.QueryConstants.Q_HOUSE_AFFILIATION;
//
//@RequestMapping(path = "/rest")
//@RestController
//public class WizardRestQueryController {
//
//  final WizardRepository wizardRepository;
//  final WizardHouseAffiliationRepository wizardHouseAffiliationRepository;
//  final WizardProfileRepository wizardProfileRepository;
//  final WizardQuestContractRepository wizardQuestContractRepository;
//  final WizardSpellRepository wizardSpellRepository;
//  final EntityManager entityManager;
//
//  public WizardRestQueryController(WizardRepository wizardRepository,
//                                   WizardHouseAffiliationRepository wizardHouseAffiliationRepository,
//                                   WizardProfileRepository wizardProfileRepository,
//                                   WizardQuestContractRepository wizardQuestContractRepository,
//                                   WizardSpellRepository wizardSpellRepository, EntityManager entityManager) {
//    this.wizardRepository = wizardRepository;
//    this.wizardHouseAffiliationRepository = wizardHouseAffiliationRepository;
//    this.wizardProfileRepository = wizardProfileRepository;
//    this.wizardQuestContractRepository = wizardQuestContractRepository;
//    this.wizardSpellRepository = wizardSpellRepository;
//      this.entityManager = entityManager;
//  }
//
//  @GetMapping("/wizard/querydsl/demo")
//  public ResponseEntity<List<Wizard>> getWizard() {
//
////    Predicate predicate = Q_WIZARD.wizardLabel.like("Harry")
////            .and(Q_WIZARD.status.eq("Live"));
////    Iterable<Wizard> result = wizardRepository.findAll(predicate);
//
//    CriteriaBuilder cb = entityManager.getCriteriaBuilder();
//
//    CriteriaQuery<Wizard> cq = cb.createQuery(Wizard.class);
//    Root<Wizard> wizard = cq.from(Wizard.class);
//
//    Predicate byLabel = cb.like(wizard.get("wizardLabel"), "%Harry%");
//    Predicate byStatus = cb.equal(wizard.get("status"), "Live");
//
//    cq.select(wizard).where(cb.and(byLabel, byStatus));
//
//    List<Wizard> wizards = entityManager.createQuery(cq).getResultList();
//
//
//    wizards.get(0);
//
//
//    return null;
//
//
//
//
//  }
//
//
//›
//
//
//}
