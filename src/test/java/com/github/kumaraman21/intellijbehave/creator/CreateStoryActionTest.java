package com.github.kumaraman21.intellijbehave.creator;

import static org.assertj.core.api.Assertions.assertThat;

import com.intellij.openapi.command.WriteCommandAction;
import com.intellij.openapi.fileEditor.FileEditorManager;
import com.intellij.testFramework.fixtures.BasePlatformTestCase;

/**
 * Test for {@link CreateStoryAction}.
 */
public class CreateStoryActionTest extends BasePlatformTestCase {

    public void testCreateAndOpenStoryFile() throws Exception {
        var directory = myFixture.getFile() != null
            ? myFixture.getFile().getContainingDirectory()
            : myFixture.addFileToProject("stories/existing.txt", "").getContainingDirectory();

        WriteCommandAction.writeCommandAction(getProject()).compute(() -> new CreateStoryAction().create("tea", directory));

        assertThat(directory.findFile("tea.story")).isNotNull();
        assertThat(FileEditorManager.getInstance(getProject()).getSelectedFiles())
            .extracting("name")
            .containsExactly("tea.story");
    }
}
