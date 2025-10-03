package com.ujfang111.jcconf2025.demo.adapter.repository.qsdl;

import com.google.common.collect.ImmutableMap;
import com.ujfang111.jcconf2025.demo.adapter.repository.entity.*;

import java.util.Map;

public class QueryConstants {
  public static final String WIZARD_PROFILE = "profile";
  public static final String WIZARD_AFFILIATIONS = "affiliations";
  public static final String WIZARD_SPELLS = "spells";
  public static final String WIZARD_QUESTS = "quests";

  public static final QWizard Q_WIZARD = QWizard.wizard;
  public static final QWizardProfile Q_PROFILE = QWizardProfile.wizardProfile;
  public static final QWizardHouseAffiliation Q_HOUSE_AFFILIATION = QWizardHouseAffiliation.wizardHouseAffiliation;
  public static final QWizardSpell Q_SPELL = QWizardSpell.wizardSpell;
  public static final QWizardQuestContract Q_QUEST_CONTRACT = QWizardQuestContract.wizardQuestContract;

  public static final Map<String, Class<?>> WizardRootMapper =
      ImmutableMap.<String, Class<?>>builder().put(WIZARD_PROFILE, WizardProfile.class)
          .put(WIZARD_AFFILIATIONS, WizardHouseAffiliation.class)
          .put(WIZARD_SPELLS, WizardSpell.class).put(WIZARD_QUESTS, WizardQuestContract.class)
          .build();
}
