package com.ujfang111.jcconf2025.demo.adapter.repository;

import com.ujfang111.jcconf2025.demo.adapter.repository.entity.QWizardProfile;
import com.ujfang111.jcconf2025.demo.adapter.repository.entity.WizardProfile;
import com.ujfang111.jcconf2025.demo.config.qdsl.QuerydslBinderEnhancer;
import org.springframework.data.querydsl.QuerydslPredicateExecutor;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface WizardProfileRepository
        extends CrudRepository<WizardProfile, Long>, PagingAndSortingRepository<WizardProfile, Long>,
        QuerydslPredicateExecutor<WizardProfile>, QuerydslBinderEnhancer<QWizardProfile> {
    List<WizardProfile> findAllByWizardLabelIn(List<String> labels);
}
