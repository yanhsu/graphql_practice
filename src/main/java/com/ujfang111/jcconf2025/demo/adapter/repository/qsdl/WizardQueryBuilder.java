package com.ujfang111.jcconf2025.demo.adapter.repository.qsdl;

import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.dsl.Expressions;
import com.querydsl.core.types.dsl.StringPath;
import com.querydsl.jpa.JPAExpressions;
import com.ujfang111.jcconf2025.demo.adapter.repository.entity.Wizard;
import com.ujfang111.jcconf2025.demo.config.qdsl.support.graphql.Criterion;
import com.ujfang111.jcconf2025.demo.config.qdsl.support.graphql.Filter;
import com.ujfang111.jcconf2025.demo.config.qdsl.support.graphql.GraphqlFilterBridge;
import com.ujfang111.jcconf2025.demo.config.security.UserSecurityContextHolder;
import org.springframework.stereotype.Component;

import java.util.List;

import static com.ujfang111.jcconf2025.demo.adapter.repository.qsdl.QueryConstants.*;

@Component
public class WizardQueryBuilder {

  private final GraphqlFilterBridge graphqlFilterBridge;

  public WizardQueryBuilder(GraphqlFilterBridge graphqlFilterBridge) {
    this.graphqlFilterBridge = graphqlFilterBridge;
  }

  public Predicate build(Filter filter) {
    BooleanBuilder predicate = (BooleanBuilder) graphqlFilterBridge.toPredicate(filter.toRootCriteria(), Wizard.class);

    for (String key : WizardRootMapper.keySet()) {
      List<Criterion> criteria = filter.toNodeCriteria(key);
      if (criteria.isEmpty())
        continue;
      predicate.and(buildSubPredicate(key, criteria));
    }

//    predicate.and(regionScopePredicate(Q_WIZARD.wizardLabel));

    return predicate;
  }

  private Predicate buildSubPredicate(String node, List<Criterion> criteria) {
    Predicate predicate = graphqlFilterBridge.toPredicate(criteria, WizardRootMapper.get(node));
    return switch (node) {
      case WIZARD_PROFILE -> profileCondition(predicate);
      case WIZARD_AFFILIATIONS -> affiliationCondition(predicate);
      case WIZARD_SPELLS -> spellCondition(predicate);
      case WIZARD_QUESTS -> questsCondition(predicate);
      default -> throw new IllegalArgumentException("Unknown counterparty node: " + node);
    };
  }


  public static final String WIZARD_PROFILE = "profile";
  public static final String WIZARD_AFFILIATIONS = "affiliations";
  public static final String WIZARD_SPELLS = "spells";
  public static final String WIZARD_QUESTS = "quests";

  public static Predicate profileCondition(Predicate subPredicate) {
    return Q_WIZARD.wizardLabel.in(
            JPAExpressions.selectDistinct(Q_PROFILE.wizardLabel)
                    .from(Q_PROFILE).where(subPredicate)
    );
  }

  public static Predicate affiliationCondition(Predicate subPredicate) {
    return Q_WIZARD.wizardLabel.in(
            JPAExpressions.selectDistinct(Q_HOUSE_AFFILIATION.wizardLabel)
                    .from(Q_HOUSE_AFFILIATION).where(subPredicate)
    );
  }

  public static Predicate spellCondition(Predicate subPredicate) {
    return Q_WIZARD.wizardLabel.in(
            JPAExpressions.selectDistinct(Q_SPELL.wizardLabel)
                    .from(Q_SPELL).where(subPredicate)
    );
  }

  public static Predicate questsCondition(Predicate subPredicate) {
    return Q_WIZARD.wizardLabel.in(
            JPAExpressions.selectDistinct(Q_QUEST_CONTRACT.wizardLabel)
                    .from(Q_QUEST_CONTRACT).where(subPredicate)
    );
  }

  public static Predicate regionScopePredicate(StringPath wizardLabel) {
    // UserSecurityContextHolder Data is resolved from OAuth2 Authentication Principal (JWT/OIDC claims).
    List<String> allowRegions = UserSecurityContextHolder.getContext().regions();

    // Fail-closed: no regions → no data
    if (allowRegions.isEmpty()) {
      return Expressions.FALSE.isTrue(); // deny all
    }

    return wizardLabel.in(
            JPAExpressions.selectDistinct(Q_HOUSE_AFFILIATION.wizardLabel)
                    .from(Q_HOUSE_AFFILIATION)
                    .where(Q_HOUSE_AFFILIATION.region.in(allowRegions)));
  }
}