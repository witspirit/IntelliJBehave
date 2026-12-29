package com.github.kumaraman21.intellijbehave.kotlin.support.services;

import static com.intellij.openapi.application.ReadAction.computeBlocking;
import static org.assertj.core.api.Assertions.assertThat;

import com.github.kumaraman21.intellijbehave.ContentEntryTestBase;
import com.intellij.codeInsight.AnnotationUtil;
import com.intellij.psi.util.QualifiedName;
import org.junit.jupiter.api.Test;

/**
 * Test for {@link KotlinAnnotationsLoader}.
 */
class KotlinAnnotationsLoaderTest extends ContentEntryTestBase {

    @Override
    protected String getTestDataPath() {
        return "src/test/testData/kotlinannotations";
    }

    @Test
    void shouldFindStepAnnotationsInEveryKindOfDeclaration() {
        copySrcDirectoryToProject();
        getFixture().copyFileToProject("main/kotlin/ShapedStepDefs.kt");
        var scope = getFixture().getModule().getModuleWithDependenciesAndLibrariesScope(true);

        var stepTexts = computeBlocking(() -> KotlinAnnotationsLoader
            .getAnnotations(QualifiedName.fromDottedString("org.jbehave.core.annotations.Given"), getFixture().getProject(), scope)
            .stream()
            .map(annotation -> AnnotationUtil.getStringAttributeValue(annotation, "value"))
            .toList());

        assertThat(stepTexts).containsExactlyInAnyOrder(
            "top level", "in class", "in nested class", "in companion", "in object");
    }
}
