package dev.reuise.web.backend.emoji;
import dev.reuise.web.backend.WebBackendComponentPart;
import dev.reuise.web.backend.text.WebBackendInlineTextPart;
import dev.reuise.web.core.emoji.WebEmojiPart;
public interface WebBackendEmojiPart extends WebEmojiPart , WebBackendComponentPart , WebBackendEmojiFeatures , WebBackendInlineTextPart {
    WebBackendInlineTextPart getInlineTextPart();
}
