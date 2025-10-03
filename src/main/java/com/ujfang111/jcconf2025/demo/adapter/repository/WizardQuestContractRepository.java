package com.ujfang111.jcconf2025.demo.adapter.repository;

import com.ujfang111.jcconf2025.demo.adapter.repository.entity.QWizardQuestContract;
import com.ujfang111.jcconf2025.demo.adapter.repository.entity.WizardQuestContract;
import com.ujfang111.jcconf2025.demo.config.qdsl.QuerydslBinderEnhancer;
import org.springframework.data.querydsl.QuerydslPredicateExecutor;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface WizardQuestContractRepository extends CrudRepository<WizardQuestContract, Long>,
        PagingAndSortingRepository<WizardQuestContract, Long>,
        QuerydslPredicateExecutor<WizardQuestContract>, QuerydslBinderEnhancer<QWizardQuestContract> {
    List<WizardQuestContract> findAllByWizardLabelIn(List<String> labels);
}
