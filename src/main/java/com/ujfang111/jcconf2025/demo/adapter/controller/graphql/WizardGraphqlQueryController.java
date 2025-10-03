package com.ujfang111.jcconf2025.demo.adapter.controller.graphql;

import com.querydsl.core.types.Predicate;
import com.ujfang111.jcconf2025.demo.adapter.repository.*;
import com.ujfang111.jcconf2025.demo.adapter.repository.entity.*;
import com.ujfang111.jcconf2025.demo.adapter.repository.qsdl.WizardQueryBuilder;
import com.ujfang111.jcconf2025.demo.config.qdsl.support.graphql.Filter;
import com.ujfang111.jcconf2025.demo.service.FieldAccessGuard;
import com.ujfang111.jcconf2025.demo.service.FieldAuditGuard;
import graphql.schema.DataFetchingFieldSelectionSet;
import org.springframework.data.domain.Page;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.BatchMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

@Controller
public class WizardGraphqlQueryController {

    final WizardRepository wizardRepository;
    final WizardHouseAffiliationRepository wizardHouseAffiliationRepository;
    final WizardProfileRepository wizardProfileRepository;
    final WizardQuestContractRepository wizardQuestContractRepository;
    final WizardSpellRepository wizardSpellRepository;
    final WizardQueryBuilder wizardQueryBuilder;

    public WizardGraphqlQueryController(WizardRepository wizardRepository,
                                        WizardHouseAffiliationRepository wizardHouseAffiliationRepository,
                                        WizardProfileRepository wizardProfileRepository,
                                        WizardQuestContractRepository wizardQuestContractRepository,
                                        WizardSpellRepository wizardSpellRepository, WizardQueryBuilder wizardQueryBuilder) {
        this.wizardRepository = wizardRepository;
        this.wizardHouseAffiliationRepository = wizardHouseAffiliationRepository;
        this.wizardProfileRepository = wizardProfileRepository;
        this.wizardQuestContractRepository = wizardQuestContractRepository;
        this.wizardSpellRepository = wizardSpellRepository;
        this.wizardQueryBuilder = wizardQueryBuilder;
    }


    @QueryMapping
    Page<Wizard> wizards(@Argument Filter filter,
                                DataFetchingFieldSelectionSet dataFetchingFieldSelectionSet) {
        // ① Field-level access control first (fail-closed)
        FieldAccessGuard.assertAllowed(dataFetchingFieldSelectionSet);

        // ② Ensures traceability for "who queried which fields and when" (compliance / auditing)
        FieldAuditGuard.audit(dataFetchingFieldSelectionSet);

        // ③ Build query predicate from input filter
        Predicate predicate = wizardQueryBuilder.build(filter);
        return wizardRepository.findAll(predicate, filter.toPageable());
    }

    @BatchMapping(typeName = "Wizard", field = "affiliations", maxBatchSize = 1000)
    Map<Wizard, List<WizardHouseAffiliation>> wizardHouseAffiliationMap(List<Wizard> wizards) {
        Map<String, List<WizardHouseAffiliation>> affiliationGroupByLabel =
                wizardHouseAffiliationRepository.findAllByWizardLabelIn(wizards.stream()
                                .map(Wizard::getWizardLabel).toList()).stream()
                        .collect(Collectors.groupingBy(WizardHouseAffiliation::getWizardLabel));

        return wizards.stream().collect(Collectors.toMap(
                Function.identity(),
                wizard -> affiliationGroupByLabel.getOrDefault(wizard.getWizardLabel(), List.of())));
    }

    @BatchMapping(typeName = "Wizard", field = "profile", maxBatchSize = 1000)
    Map<Wizard, WizardProfile> wizardProfileMap(List<Wizard> wizards) {
        return wizardProfileRepository.findAllByWizardLabelIn(wizards.stream()
                        .map(Wizard::getWizardLabel).toList()).parallelStream().collect(Collectors.toMap(
                                wizardProfile -> wizards.parallelStream()
                                        .filter(wizard -> wizard.getWizardLabel().equals(wizardProfile.getWizardLabel()))
                                        .findFirst().get(),
                Function.identity()));
    }

    @BatchMapping(typeName = "Wizard", field = "quests", maxBatchSize = 1000)
    Map<Wizard, List<WizardQuestContract>> wizardQuestMap(List<Wizard> wizards) {
        Map<String, List<WizardQuestContract>> questGroupByLabel =
                wizardQuestContractRepository.findAllByWizardLabelIn(wizards.stream()
                                .map(Wizard::getWizardLabel).toList()).stream()
                        .collect(Collectors.groupingBy(WizardQuestContract::getWizardLabel));

        return wizards.stream().collect(Collectors.toMap(
                Function.identity(),
                wizard -> questGroupByLabel.getOrDefault(wizard.getWizardLabel(), List.of())));
    }

    @BatchMapping(typeName = "Wizard", field = "spells", maxBatchSize = 1000)
    Map<Wizard, List<WizardSpell>> wizardSpellMap(List<Wizard> wizards) {
        Map<String, List<WizardSpell>> spellGroupByLabel =
                wizardSpellRepository.findAllByWizardLabelIn(wizards.stream()
                                .map(Wizard::getWizardLabel).toList()).stream()
                        .collect(Collectors.groupingBy(WizardSpell::getWizardLabel));

        return wizards.stream().collect(Collectors.toMap(
                Function.identity(),
                wizard -> spellGroupByLabel.getOrDefault(wizard.getWizardLabel(), List.of())));
    }
}
