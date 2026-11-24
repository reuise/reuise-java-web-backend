package dev.reuise.web.backend.pageheader;
import dev.reuise.web.backend.WebBackendComponent;
import dev.reuise.web.backend.parentcomponent.WebBackendParentComponent;
import dev.reuise.web.core.pageheader.WebPageHeader;
public interface WebBackendPageHeader extends WebBackendPageHeaderPart , WebPageHeader , WebBackendParentComponent , WebBackendComponent {
    WebBackendPageHeader getComponent();
}
