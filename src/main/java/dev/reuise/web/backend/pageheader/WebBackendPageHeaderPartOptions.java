package dev.reuise.web.backend.pageheader;
import dev.reuise.core.State;
import dev.reuise.core.option.ComponentCreator;
import dev.reuise.web.backend.WebBackendComponentFactory;
import dev.reuise.web.backend.button.WebBackendIconButton;
import dev.reuise.web.backend.button.WebBackendIconButtonOptions;
import dev.reuise.web.backend.layout.WebBackendContainer;
import dev.reuise.web.backend.layout.WebBackendContainerOptions;
import dev.reuise.web.backend.parentcomponent.WebBackendParentComponentPartOptions;
import dev.reuise.web.backend.text.WebBackendHeading;
import dev.reuise.web.backend.text.WebBackendHeadingOptions;
import dev.reuise.web.backend.text.WebBackendTextBlock;
import dev.reuise.web.backend.text.WebBackendTextBlockOptions;
import dev.reuise.web.core.pageheader.WebPageHeaderPartOptions;
public interface WebBackendPageHeaderPartOptions extends WebPageHeaderPartOptions {
    WebBackendParentComponentPartOptions getParentComponentPart();

    <T> void setDefaultOption(String option, T value);

    <T> void setDefaultOption(String option, T value, boolean force);

    <T> void setDefaultOption(String option, T value, State state);

    <T> void setDefaultOption(String option, T value, State state, boolean force);

    WebBackendPageHeaderPartOptions setContainerCreator(ComponentCreator<? extends WebBackendContainer, ? extends WebBackendContainerOptions> containerCreator);

    WebBackendPageHeaderPartOptions setNavigationButtonCreator(ComponentCreator<? extends WebBackendIconButton, ? extends WebBackendIconButtonOptions> navigationButtonCreator);

    WebBackendPageHeaderPartOptions setHeadingContainerCreator(ComponentCreator<? extends WebBackendContainer, ? extends WebBackendContainerOptions> headingContainerCreator);

    WebBackendPageHeaderPartOptions setHeadingRowCreator(ComponentCreator<? extends WebBackendContainer, ? extends WebBackendContainerOptions> headingRowCreator);

    WebBackendPageHeaderPartOptions setHeadingComponentCreator(ComponentCreator<? extends WebBackendHeading, ? extends WebBackendHeadingOptions> headingComponentCreator);

    WebBackendPageHeaderPartOptions setBadgesContainerCreator(ComponentCreator<? extends WebBackendContainer, ? extends WebBackendContainerOptions> badgesContainerCreator);

    WebBackendPageHeaderPartOptions setSubHeadingComponentCreator(ComponentCreator<? extends WebBackendTextBlock, ? extends WebBackendTextBlockOptions> subHeadingComponentCreator);

    WebBackendPageHeaderPartOptions setActionsContainerCreator(ComponentCreator<? extends WebBackendContainer, ? extends WebBackendContainerOptions> actionsContainerCreator);

    WebBackendComponentFactory getComponentFactory();

    WebBackendPageHeader getComponent();
}
