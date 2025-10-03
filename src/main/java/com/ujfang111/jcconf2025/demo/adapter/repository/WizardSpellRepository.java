package com.ujfang111.jcconf2025.demo.adapter.repository;

import com.ujfang111.jcconf2025.demo.adapter.repository.entity.QWizardSpell;
import com.ujfang111.jcconf2025.demo.adapter.repository.entity.WizardSpell;
import com.ujfang111.jcconf2025.demo.config.qdsl.QuerydslBinderEnhancer;
import org.springframework.data.querydsl.QuerydslPredicateExecutor;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface WizardSpellRepository
    extends CrudRepository<WizardSpell, Long>, PagingAndSortingRepository<WizardSpell, Long>,
    QuerydslPredicateExecutor<WizardSpell>, QuerydslBinderEnhancer<QWizardSpell> {
    List<WizardSpell> findAllByWizardLabelIn(List<String> labels);
}
