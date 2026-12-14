package dev.reuise.web.backend.stepper;
import dev.reuise.web.backend.WebBackendComponentPart;
import dev.reuise.web.backend.layout.WebBackendContainer;
import dev.reuise.web.backend.layout.WebBackendContainerPart;
import dev.reuise.web.backend.text.WebBackendInlineText;
import dev.reuise.web.core.stepper.WebStepperStepPart;
public interface WebBackendStepperStepPart extends WebStepperStepPart , WebBackendComponentPart , WebBackendContainerPart , WebBackendStepperStepFeatures {
    WebBackendContainer getControl();

    WebBackendContainer getMarker();

    WebBackendInlineText getText();

    WebBackendContainer getConnector();

    WebBackendContainerPart getContainerPart();
}
