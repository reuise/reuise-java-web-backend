package dev.reuise.web.backend.pageheader;
import dev.reuise.web.backend.WebBackendComponentPart;
import dev.reuise.web.backend.button.WebBackendIconButton;
import dev.reuise.web.backend.layout.WebBackendContainer;
import dev.reuise.web.backend.parentcomponent.WebBackendParentComponentPart;
import dev.reuise.web.backend.text.WebBackendHeading;
import dev.reuise.web.backend.text.WebBackendTextBlock;
import dev.reuise.web.core.pageheader.WebPageHeaderPart;
public interface WebBackendPageHeaderPart extends WebPageHeaderPart , WebBackendPageHeaderFeatures , WebBackendComponentPart , WebBackendParentComponentPart {
    WebBackendContainer getContainer();

    WebBackendIconButton getNavigationButton();

    WebBackendContainer getHeadingContainer();

    WebBackendContainer getHeadingRow();

    WebBackendHeading getHeadingComponent();

    WebBackendContainer getBadgesContainer();

    WebBackendTextBlock getSubHeadingComponent();

    WebBackendContainer getActionsContainer();

    WebBackendParentComponentPart getParentComponentPart();
}
