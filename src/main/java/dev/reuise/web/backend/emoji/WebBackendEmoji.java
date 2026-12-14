package dev.reuise.web.backend.emoji;
import dev.reuise.web.backend.WebBackendComponent;
import dev.reuise.web.backend.text.WebBackendInlineText;
import dev.reuise.web.core.emoji.WebEmoji;
public interface WebBackendEmoji extends WebBackendInlineText , WebEmoji , WebBackendEmojiPart , WebBackendComponent {
    WebBackendEmoji getComponent();
}
