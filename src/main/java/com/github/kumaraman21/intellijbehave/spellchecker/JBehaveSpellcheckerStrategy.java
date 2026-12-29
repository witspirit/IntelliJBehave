package com.github.kumaraman21.intellijbehave.spellchecker;

import com.github.kumaraman21.intellijbehave.highlighter.StoryTokenType;
import com.intellij.lang.ASTNode;
import com.intellij.psi.PsiElement;
import com.intellij.psi.impl.source.tree.LeafElement;
import com.intellij.spellchecker.tokenizer.SpellcheckingStrategy;
import com.intellij.spellchecker.tokenizer.Tokenizer;
import org.jetbrains.annotations.NotNull;

/**
 * Provides spellchecking support for .story files.
 */
public class JBehaveSpellcheckerStrategy extends SpellcheckingStrategy {
    @NotNull
    public Tokenizer getTokenizer(PsiElement element) {
        if (element instanceof LeafElement) {
            ASTNode node = element.getNode();
            if (node != null && node.getElementType() instanceof StoryTokenType) {
                return TEXT_TOKENIZER;
            }
        }

        return super.getTokenizer(element);
    }
}
