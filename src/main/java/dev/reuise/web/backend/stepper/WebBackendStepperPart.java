package dev.reuise.web.backend.stepper;
import dev.reuise.web.backend.WebBackendComponentPart;
import dev.reuise.web.backend.layout.WebBackendContainerPart;
import dev.reuise.web.core.stepper.WebStepperPart;
public interface WebBackendStepperPart extends WebBackendStepperFeatures , WebStepperPart , WebBackendComponentPart , WebBackendContainerPart {
    WebBackendContainerPart getContainerPart();
}
