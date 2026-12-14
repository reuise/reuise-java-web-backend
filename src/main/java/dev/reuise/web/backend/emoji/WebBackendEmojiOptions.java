package dev.reuise.web.backend.emoji;
import dev.reuise.web.backend.WebBackendComponentOptions;
import dev.reuise.web.backend.basecomponent.WebBackendBaseComponentPartOptions;
import dev.reuise.web.backend.parentcomponent.WebBackendParentComponentPartOptions;
import dev.reuise.web.backend.text.WebBackendInlineTextOptions;
import dev.reuise.web.backend.text.WebBackendInlineTextPartOptions;
import dev.reuise.web.backend.text.WebBackendTextPartOptions;
import dev.reuise.web.core.emoji.WebEmojiOptions;
// Todo: Clean up unneeded interfaces
public interface WebBackendEmojiOptions extends WebBackendInlineTextOptions , WebBackendBaseComponentPartOptions , WebBackendInlineTextPartOptions , WebBackendComponentOptions , WebBackendTextPartOptions , WebBackendParentComponentPartOptions , WebBackendEmojiPartOptions , WebEmojiOptions {
    WebBackendInlineTextPartOptions getInlineTextPart();

    WebBackendTextPartOptions getTextPart();

    WebBackendParentComponentPartOptions getParentComponentPart();

    WebBackendBaseComponentPartOptions getBaseComponentPart();
}
