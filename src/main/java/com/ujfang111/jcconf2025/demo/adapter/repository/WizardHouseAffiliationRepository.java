package com.ujfang111.jcconf2025.demo.adapter.repository;

import com.ujfang111.jcconf2025.demo.adapter.repository.entity.QWizardHouseAffiliation;
import com.ujfang111.jcconf2025.demo.adapter.repository.entity.WizardHouseAffiliation;
import com.ujfang111.jcconf2025.demo.config.qdsl.QuerydslBinderEnhancer;
import org.springframework.data.querydsl.QuerydslPredicateExecutor;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface WizardHouseAffiliationRepository
    extends CrudRepository<WizardHouseAffiliation, Long>,
    PagingAndSortingRepository<WizardHouseAffiliation, Long>,
    QuerydslPredicateExecutor<WizardHouseAffiliation>,
    QuerydslBinderEnhancer<QWizardHouseAffiliation> {
    List<WizardHouseAffiliation> findAllByWizardLabelIn(List<String> labels);
}
