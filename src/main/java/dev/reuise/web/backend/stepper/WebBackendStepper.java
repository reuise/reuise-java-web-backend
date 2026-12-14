package dev.reuise.web.backend.stepper;
import dev.reuise.core.ComponentAnimation;
import dev.reuise.web.backend.WebBackendComponent;
import dev.reuise.web.backend.layout.WebBackendContainer;
import dev.reuise.web.core.stepper.WebStepper;
public interface WebBackendStepper extends WebBackendStepperPart , WebBackendComponent , WebStepper , WebBackendContainer {
    WebBackendStepper getComponent();

    WebBackendStepper setAnimation(ComponentAnimation animation);

    WebBackendStepper startAnimation();

    WebBackendStepper cancelAnimation();
}
