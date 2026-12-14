package dev.reuise.web.backend.emoji;
import dev.reuise.core.State;
import dev.reuise.web.backend.WebBackendComponentFactory;
import dev.reuise.web.backend.text.WebBackendInlineTextPartOptions;
import dev.reuise.web.core.emoji.WebEmojiPartOptions;
public interface WebBackendEmojiPartOptions extends WebEmojiPartOptions {
    WebBackendInlineTextPartOptions getInlineTextPart();

    <T> void setDefaultOption(String option, T value);

    <T> void setDefaultOption(String option, T value, boolean force);

    <T> void setDefaultOption(String option, T value, State state);

    <T> void setDefaultOption(String option, T value, State state, boolean force);

    WebBackendComponentFactory getComponentFactory();

    WebBackendEmoji getComponent();
}
