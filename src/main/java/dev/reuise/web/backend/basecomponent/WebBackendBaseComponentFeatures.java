package dev.reuise.web.backend.basecomponent;
import dev.reuise.web.core.basecomponent.WebBaseComponentFeatures;
public interface WebBackendBaseComponentFeatures extends WebBaseComponentFeatures {
    boolean isHydrate();

    WebBackendBaseComponentFeatures setHydrate(Boolean hydrate);
}
