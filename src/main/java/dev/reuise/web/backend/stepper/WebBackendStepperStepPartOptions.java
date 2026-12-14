package dev.reuise.web.backend.stepper;
import dev.reuise.core.State;
import dev.reuise.core.option.ComponentCreator;
import dev.reuise.web.backend.WebBackendComponentFactory;
import dev.reuise.web.backend.layout.WebBackendContainer;
import dev.reuise.web.backend.layout.WebBackendContainerOptions;
import dev.reuise.web.backend.layout.WebBackendContainerPartOptions;
import dev.reuise.web.backend.text.WebBackendInlineText;
import dev.reuise.web.backend.text.WebBackendInlineTextOptions;
import dev.reuise.web.core.stepper.WebStepperStepPartOptions;
public interface WebBackendStepperStepPartOptions extends WebStepperStepPartOptions {
    WebBackendContainerPartOptions getContainerPart();

    <T> void setDefaultOption(String option, T value);

    <T> void setDefaultOption(String option, T value, boolean force);

    <T> void setDefaultOption(String option, T value, State state);

    <T> void setDefaultOption(String option, T value, State state, boolean force);

    WebBackendStepperStepPartOptions setControlCreator(ComponentCreator<? extends WebBackendContainer, ? extends WebBackendContainerOptions> controlCreator);

    WebBackendStepperStepPartOptions setMarkerCreator(ComponentCreator<? extends WebBackendContainer, ? extends WebBackendContainerOptions> markerCreator);

    WebBackendStepperStepPartOptions setTextCreator(ComponentCreator<? extends WebBackendInlineText, ? extends WebBackendInlineTextOptions> textCreator);

    WebBackendStepperStepPartOptions setConnectorCreator(ComponentCreator<? extends WebBackendContainer, ? extends WebBackendContainerOptions> connectorCreator);

    WebBackendComponentFactory getComponentFactory();

    WebBackendStepperStep getComponent();
}
