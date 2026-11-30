package eu.wohlben.qits.stt;

import com.tngtech.archunit.core.importer.ImportOption;
import com.tngtech.archunit.junit.AnalyzeClasses;
import com.tngtech.archunit.junit.ArchTest;
import com.tngtech.archunit.junit.ArchTests;
import eu.wohlben.qits.archrules.IdRules;

/**
 * The platform's shared ArchUnit rules over this component — {@code domain} included, which is why
 * this lives in {@code service}, the one classpath that carries both modules (qits-2910). {@link
 * IdRules} refuses {@code UUID.randomUUID()} outside a method annotated {@code @RandomUuid}.
 */
@AnalyzeClasses(packages = "eu.wohlben.qits.stt", importOptions = ImportOption.DoNotIncludeTests.class)
class ArchRulesTest {

  @ArchTest static final ArchTests IDS = ArchTests.in(IdRules.class);
}
