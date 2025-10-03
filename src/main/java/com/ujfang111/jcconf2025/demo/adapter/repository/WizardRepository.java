package com.ujfang111.jcconf2025.demo.adapter.repository;

import com.ujfang111.jcconf2025.demo.adapter.repository.entity.QWizard;
import com.ujfang111.jcconf2025.demo.adapter.repository.entity.Wizard;
import com.ujfang111.jcconf2025.demo.config.qdsl.QuerydslBinderEnhancer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.querydsl.QuerydslPredicateExecutor;
import org.springframework.stereotype.Repository;

@Repository
public interface WizardRepository
    extends JpaRepository<Wizard,Long>, QuerydslPredicateExecutor<Wizard>,
        QuerydslBinderEnhancer<QWizard> {
}
