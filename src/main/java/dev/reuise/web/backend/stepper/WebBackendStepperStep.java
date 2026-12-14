package dev.reuise.web.backend.stepper;
import dev.reuise.core.ComponentAnimation;
import dev.reuise.web.backend.WebBackendComponent;
import dev.reuise.web.backend.layout.WebBackendContainer;
import dev.reuise.web.core.stepper.WebStepperStep;
public interface WebBackendStepperStep extends WebStepperStep , WebBackendStepperStepPart , WebBackendComponent , WebBackendContainer {
    WebBackendStepperStep getComponent();

    WebBackendStepperStep setAnimation(ComponentAnimation animation);

    WebBackendStepperStep startAnimation();

    WebBackendStepperStep cancelAnimation();
}
