package dev.reuise.web.backend.chat;
import dev.reuise.core.ComponentPart;
import dev.reuise.core.ComponentType;
import dev.reuise.core.CoreComponent;
import dev.reuise.core.CoreComponentOptions;
import dev.reuise.core.Interaction;
import dev.reuise.core.RootComponent;
import dev.reuise.core.State;
import dev.reuise.core.layout.BackdropFilter;
import dev.reuise.core.layout.CoreContainerOptions;
import dev.reuise.core.option.OptionApplicator;
import dev.reuise.core.theme.Theme;
import dev.reuise.web.backend.WebBackendComponentFactory;
import dev.reuise.web.backend.WebBackendComponentType;
import dev.reuise.web.backend.basecomponent.WebBackendBaseComponentPart;
import dev.reuise.web.backend.button.WebBackendButton;
import dev.reuise.web.backend.floating.WebBackendFloatingPanel;
import dev.reuise.web.backend.input.WebBackendBasicInputField;
import dev.reuise.web.backend.layout.WebBackendContainer;
import dev.reuise.web.backend.layout.WebBackendContainerPart;
import dev.reuise.web.backend.parentcomponent.WebBackendParentComponentPart;
import dev.reuise.web.backend.text.WebBackendParagraph;
import dev.reuise.web.core.WebRootComponent;
import dev.reuise.web.core.chat.DefaultWebChatBoxPart;
import dev.reuise.web.core.hydration.ClientConfigurationSource;
import dev.reuise.webstyles.Style;
import dev.reuise.webstyles.StyleBuilder;
import dev.reuise.webstyles.StyleSheetFactory;
import java.io.PrintWriter;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
// Option: Animation - WEB
// Option: Padding - CORE
// Option: PaddingTop - CORE
// Option: PaddingRight - CORE
// Option: PaddingBottom - CORE
// Option: PaddingLeft - CORE
// Option: Position - CORE
// Option: Inset - CORE
// Option: BackdropFilter - CORE
// Option: Children - CORE
// Option: Hydrate - WEB_BACKEND
// Option: Id - WEB
// Option: TagName - WEB
// Option: XmlNamespace - WEB
// Option: Tooltip - WEB
// Option: BaseStyleClass - WEB
// Option: Attributes - WEB
// Option: StyleClasses - WEB
// Option: Data - WEB
// Option: Style - WEB
// Option: InlineStyle - WEB
// Option: LinkLocale - WEB
// Option: Rehydration - WEB
// Option: ContentEditable - WEB
// Option: StoreInElementOptions - WEB
// Option: Mounted - CORE
// Option: Margin - CORE
// Option: MarginTop - CORE
// Option: MarginRight - CORE
// Option: MarginBottom - CORE
// Option: MarginLeft - CORE
// Option: Width - CORE
// Option: MinWidth - CORE
// Option: MaxWidth - CORE
// Option: Height - CORE
// Option: MinHeight - CORE
// Option: MaxHeight - CORE
// Option: RequiredLayoutComponent - CORE
// Option: Parent - CORE
// Option: LocaleContext - CORE
// Option: LinkUrlResolver - CORE
// Option: Wrapper - CORE
// Option: Theme - CORE
// Option: Visible - CORE
// Option: Enabled - CORE
// Option: Focused - CORE
// Option: Debug - CORE
// Option: DebugId - CORE
// base comp: container
// add composition for container: startAnimation
// add composition for container: cancelAnimation
// add composition for container: addMarkdown
// base comp: parentComponent
// base comp: baseComponent
// add composition for baseComponent: writeTo
// add composition for baseComponent: writeStartTag
// add composition for baseComponent: writeStartTag
// add composition for baseComponent: writeStartTag
// add composition for baseComponent: writeEndTag
// add composition for baseComponent: writeEndTag
// add composition for baseComponent: isRehydrated
// add composition for baseComponent: getComputedStyle
// add composition for baseComponent: addOrRemoveStyleClass
// add composition for baseComponent: hasStyleClass
// add composition for baseComponent: removeStyleClass
// add composition for baseComponent: setAttribute
// add composition for baseComponent: removeAttribute
// add composition for baseComponent: getAttribute
// add composition for baseComponent: hasAttribute
// add composition for baseComponent: setData
// add composition for baseComponent: getData
// add composition for baseComponent: hasData
// add composition for baseComponent: setAria
// add composition for baseComponent: getAria
// add composition for baseComponent: hasAria
// add composition for baseComponent: getUniqueId
// add composition for baseComponent: getUniqueStyleClass
// add composition for baseComponent: getStyleSheetId
// add composition for baseComponent: getStyleStates
// add composition for baseComponent: setStyleSheetFactory
// add composition for baseComponent: getStyle
// add composition for baseComponent: hasWrapper
// add composition for baseComponent: isInitialized
// add composition for baseComponent: log
// add composition for baseComponent: removeFromParent
public abstract class DefaultWebBackendChatBox<S extends DefaultWebBackendChatBox<S, O>, O extends WebBackendChatBoxOptions> extends DefaultWebChatBoxPart<S, O> implements ClientConfigurationSource , WebBackendChatBox , WebBackendComponentType<S, O> {
    protected final WebBackendContainerPart containerPart;

    protected final WebBackendParentComponentPart parentComponentPart;

    protected final WebBackendBaseComponentPart baseComponentPart;

    private static final Map<Class<?>, CoreComponentOptions> clientConfigurationDefaults = new java.util.concurrent.ConcurrentHashMap<>();

    protected DefaultWebBackendChatBox(O options) {
        super(options);
        if (options.getComponent() == null)
            options.setComponent(self());

        containerPart = options.getComponentFactory().createContainer(((CoreContainerOptions) (options.getContainerPart())));
        parentComponentPart = containerPart.getParentComponentPart();
        baseComponentPart = parentComponentPart.getBaseComponentPart();
        addPart(ComponentPart.Type.BASE, containerPart);
    }

    @Override
    public S setBackdropFilter(BackdropFilter backdropFilter, Object value) {
        this.containerPart.setBackdropFilter(backdropFilter, value);
        return self();
    }

    public S startAnimation() {
        containerPart.startAnimation();
        return self();
    }

    public S cancelAnimation() {
        containerPart.cancelAnimation();
        return self();
    }

    public S addMarkdown(String markdown) {
        containerPart.addMarkdown(markdown);
        return self();
    }

    public WebBackendContainerPart getContainerPart() {
        return containerPart;
    }

    @Override
    public RootComponent getRootComponent() {
        return containerPart.getRootComponent();
    }

    @Override
    public void setRootComponent(RootComponent rootComponent) {
        super.setRootComponent(rootComponent);
        this.containerPart.setRootComponent(rootComponent);
        if (floatingPanel != null)
            floatingPanel.setRootComponent(rootComponent);

        if (chatContent != null)
            chatContent.setRootComponent(rootComponent);

        if (messages != null)
            messages.setRootComponent(rootComponent);

        if (loadingIndicator != null)
            loadingIndicator.setRootComponent(rootComponent);

        if (errorDisplay != null)
            errorDisplay.setRootComponent(rootComponent);

        if (retryButton != null)
            retryButton.setRootComponent(rootComponent);

        if (handoffDisplay != null)
            handoffDisplay.setRootComponent(rootComponent);

        if (requestHumanButton != null)
            requestHumanButton.setRootComponent(rootComponent);

        if (composerArea != null)
            composerArea.setRootComponent(rootComponent);

        if (composer != null)
            composer.setRootComponent(rootComponent);

        if (sendButton != null)
            sendButton.setRootComponent(rootComponent);

        if (stopButton != null)
            stopButton.setRootComponent(rootComponent);

    }

    @Override
    public Theme getTheme() {
        return containerPart.getTheme();
    }

    @Override
    public S setTheme(Theme theme) {
        super.setTheme(theme);
        if (floatingPanel != null)
            floatingPanel.setTheme(theme);

        if (chatContent != null)
            chatContent.setTheme(theme);

        if (messages != null)
            messages.setTheme(theme);

        if (loadingIndicator != null)
            loadingIndicator.setTheme(theme);

        if (errorDisplay != null)
            errorDisplay.setTheme(theme);

        if (retryButton != null)
            retryButton.setTheme(theme);

        if (handoffDisplay != null)
            handoffDisplay.setTheme(theme);

        if (requestHumanButton != null)
            requestHumanButton.setTheme(theme);

        if (composerArea != null)
            composerArea.setTheme(theme);

        if (composer != null)
            composer.setTheme(theme);

        if (sendButton != null)
            sendButton.setTheme(theme);

        if (stopButton != null)
            stopButton.setTheme(theme);

        this.containerPart.setTheme(theme);
        return self();
    }

    public WebBackendParentComponentPart getParentComponentPart() {
        return parentComponentPart;
    }

    @Override
    public boolean isHydrate() {
        return baseComponentPart.isHydrate();
    }

    @Override
    public S setHydrate(Boolean hydrate) {
        this.baseComponentPart.setHydrate(hydrate);
        return self();
    }

    @Override
    public S setRehydration(String rehydration, Boolean canFail) {
        this.baseComponentPart.setRehydration(rehydration, canFail);
        return self();
    }

    @Override
    public S setRehydration(String selector, CoreComponent parent) {
        this.baseComponentPart.setRehydration(selector, parent);
        return self();
    }

    @Override
    public S setRehydration(String selector, CoreComponent parent, Boolean canFail) {
        this.baseComponentPart.setRehydration(selector, parent, canFail);
        return self();
    }

    public void writeStartTag(PrintWriter writer) {
        containerPart.writeStartTag(writer);
    }

    public void writeStartTag(PrintWriter writer, String tagName, boolean close) {
        containerPart.writeStartTag(writer, tagName, close);
    }

    public void writeStartTag(PrintWriter writer, boolean close) {
        containerPart.writeStartTag(writer, close);
    }

    public void writeEndTag(PrintWriter writer) {
        containerPart.writeEndTag(writer);
    }

    public void writeEndTag(PrintWriter writer, String tagName) {
        containerPart.writeEndTag(writer, tagName);
    }

    public boolean isRehydrated() {
        if (containerPart == null)
            return false;

        return containerPart.isRehydrated();
    }

    public Style getComputedStyle() {
        return containerPart.getComputedStyle();
    }

    public S addOrRemoveStyleClass(String styleClass, boolean add) {
        containerPart.addOrRemoveStyleClass(styleClass, add);
        return self();
    }

    public boolean hasStyleClass(String styleClass) {
        return containerPart.hasStyleClass(styleClass);
    }

    public S removeStyleClass(String styleClass) {
        containerPart.removeStyleClass(styleClass);
        return self();
    }

    public S setAttribute(String attribute, String value) {
        containerPart.setAttribute(attribute, value);
        return self();
    }

    public S setAttribute(String attribute) {
        containerPart.setAttribute(attribute);
        return self();
    }

    public S removeAttribute(String attribute) {
        containerPart.removeAttribute(attribute);
        return self();
    }

    public String getAttribute(String attribute) {
        return containerPart.getAttribute(attribute);
    }

    public boolean hasAttribute(String attribute) {
        return containerPart.hasAttribute(attribute);
    }

    public S setData(String data, String value) {
        containerPart.setData(data, value);
        return self();
    }

    public String getData(String data) {
        return containerPart.getData(data);
    }

    public boolean hasData(String data) {
        return containerPart.hasData(data);
    }

    public S setAria(String attribute, String value) {
        containerPart.setAria(attribute, value);
        return self();
    }

    public String getAria(String attribute) {
        return containerPart.getAria(attribute);
    }

    public boolean hasAria(String attribute) {
        return containerPart.hasAria(attribute);
    }

    public String getUniqueId() {
        return containerPart.getUniqueId();
    }

    public String getUniqueStyleClass() {
        return containerPart.getUniqueStyleClass();
    }

    public String getStyleSheetId() {
        return containerPart.getStyleSheetId();
    }

    public String getStyleSheetId(State state) {
        return containerPart.getStyleSheetId(state);
    }

    public Set<State> getStyleStates() {
        return containerPart.getStyleStates();
    }

    public void setStyleSheetFactory(StyleSheetFactory styleSheetFactory) {
        containerPart.setStyleSheetFactory(styleSheetFactory);
    }

    public Style getStyle(State state, Interaction interaction) {
        return containerPart.getStyle(state, interaction);
    }

    public Style getStyle(Interaction interaction) {
        return containerPart.getStyle(interaction);
    }

    public boolean hasWrapper() {
        return containerPart.hasWrapper();
    }

    public boolean isInitialized() {
        return containerPart.isInitialized();
    }

    public void log(Object obj) {
        containerPart.log(obj);
    }

    public void removeFromParent() {
        containerPart.removeFromParent();
    }

    @Override
    public WebBackendComponentFactory getComponentFactory() {
        return ((WebBackendComponentFactory) (baseComponentPart.getComponentFactory()));
    }

    public WebBackendBaseComponentPart getBaseComponentPart() {
        return baseComponentPart;
    }

    @Override
    public void addPart(ComponentPart.Type type, ComponentPart part) {
        baseComponentPart.addPart(type, part);
    }

    @Override
    public <C extends ComponentType<?, T>, T extends CoreComponentOptions> void initialize(C component, T options) {
        setupReferences();
        baseComponentPart.initialize(component, options);
    }

    @Override
    public WebBackendChatBox getComponent() {
        return ((WebBackendChatBox) (baseComponentPart.getComponent()));
    }

    public boolean onPreInitialize(O options) {
        if (!super.onPreInitialize(options))
            return false;

        return true;
    }

    public void onInitialize(O options) {
        super.onInitialize(options);
    }

    public void onCreate(O options) {
        super.onCreate(options);
    }

    public void applyOptions(O options, OptionApplicator applicator, Collection<State> states) {
        super.applyOptions(options, applicator, states);
    }

    public void onInitializeComponentType(RootComponent rootComponent) {
        if (isRehydrated() || ((WebRootComponent) (rootComponent)).isComponentTypeRegistered(getComponent().getClass()))
            return;

        super.onInitializeComponentType(rootComponent);
        containerPart.onInitializeComponentType(rootComponent);
        onInitializeCommonStyle(((WebRootComponent) (rootComponent)).getCommonStyles());
    }

    @Override
    public WebBackendFloatingPanel getFloatingPanel() {
        return ((WebBackendFloatingPanel) (super.getFloatingPanel()));
    }

    @Override
    public WebBackendContainer getChatContent() {
        return ((WebBackendContainer) (super.getChatContent()));
    }

    @Override
    public WebBackendContainer getMessages() {
        return ((WebBackendContainer) (super.getMessages()));
    }

    @Override
    public WebBackendParagraph getLoadingIndicator() {
        return ((WebBackendParagraph) (super.getLoadingIndicator()));
    }

    @Override
    public WebBackendParagraph getErrorDisplay() {
        return ((WebBackendParagraph) (super.getErrorDisplay()));
    }

    @Override
    public WebBackendButton getRetryButton() {
        return ((WebBackendButton) (super.getRetryButton()));
    }

    @Override
    public WebBackendParagraph getHandoffDisplay() {
        return ((WebBackendParagraph) (super.getHandoffDisplay()));
    }

    @Override
    public WebBackendButton getRequestHumanButton() {
        return ((WebBackendButton) (super.getRequestHumanButton()));
    }

    @Override
    public WebBackendContainer getComposerArea() {
        return ((WebBackendContainer) (super.getComposerArea()));
    }

    @Override
    public WebBackendBasicInputField getComposer() {
        return ((WebBackendBasicInputField) (super.getComposer()));
    }

    @Override
    public WebBackendButton getSendButton() {
        return ((WebBackendButton) (super.getSendButton()));
    }

    @Override
    public WebBackendButton getStopButton() {
        return ((WebBackendButton) (super.getStopButton()));
    }

    public void onInitializeCommonStyle(StyleBuilder commonStyles) {
        super.onInitializeCommonStyle(commonStyles);
    }

    @Override
    public void writeTo(PrintWriter writer) {
        writeStartTag(writer);
        parentComponentPart.writeTo(writer);
        writeEndTag(writer);
    }

    public String getClientConfigurationType() {
        return "ChatBox";
    }

    public boolean isClientHydrationRequired() {
        return true;
    }

    public void synchronizeClientAttributes() {
        dev.reuise.core.CoreComponentOptions defaults = clientConfigurationDefaults.computeIfAbsent(getComponentFactory().getClass(), ignored -> getComponentFactory().createChatBoxOptions());
        Object value0 = isLoading(); if (value0 == null) removeAttribute("data-loading"); else if (!java.util.Objects.equals(value0, Boolean.TRUE.equals(defaults.getOptionValue("loading"))) || getAttribute("data-loading") != null) setData("loading", value0.toString());;
        Object value1 = getErrorMessage(); if (value1 == null) removeAttribute("data-errormessage"); else if (!java.util.Objects.equals(value1, defaults.getOptionValue("errorMessage")) || getAttribute("data-errormessage") != null) setData("errorMessage", value1.toString());;
        Object value2 = getHandoffStatus(); if (value2 == null) removeAttribute("data-handoffstatus"); else if (!java.util.Objects.equals(value2, defaults.getOptionValue("handoffStatus")) || getAttribute("data-handoffstatus") != null) setData("handoffStatus", value2.toString());;
        Object value3 = getHandoffMessage(); if (value3 == null) removeAttribute("data-handoffmessage"); else if (!java.util.Objects.equals(value3, defaults.getOptionValue("handoffMessage")) || getAttribute("data-handoffmessage") != null) setData("handoffMessage", value3.toString());;
        Object value4 = getHandoffRequestedLabel(); if (value4 == null) removeAttribute("data-handoffrequestedlabel"); else if (!java.util.Objects.equals(value4, defaults.getOptionValue("handoffRequestedLabel")) || getAttribute("data-handoffrequestedlabel") != null) setData("handoffRequestedLabel", value4.toString());;
        Object value5 = getHandoffConnectedLabel(); if (value5 == null) removeAttribute("data-handoffconnectedlabel"); else if (!java.util.Objects.equals(value5, defaults.getOptionValue("handoffConnectedLabel")) || getAttribute("data-handoffconnectedlabel") != null) setData("handoffConnectedLabel", value5.toString());;
        Object value6 = getHandoffUnavailableLabel(); if (value6 == null) removeAttribute("data-handoffunavailablelabel"); else if (!java.util.Objects.equals(value6, defaults.getOptionValue("handoffUnavailableLabel")) || getAttribute("data-handoffunavailablelabel") != null) setData("handoffUnavailableLabel", value6.toString());;
        Object value7 = getMessagesLabel(); if (value7 == null) removeAttribute("data-messageslabel"); else if (!java.util.Objects.equals(value7, defaults.getOptionValue("messagesLabel")) || getAttribute("data-messageslabel") != null) setData("messagesLabel", value7.toString());;
        Object value8 = getComposerLabel(); if (value8 == null) removeAttribute("data-composerlabel"); else if (!java.util.Objects.equals(value8, defaults.getOptionValue("composerLabel")) || getAttribute("data-composerlabel") != null) setData("composerLabel", value8.toString());;
        Object value9 = getComposerPlaceholder(); if (value9 == null) removeAttribute("data-composerplaceholder"); else if (!java.util.Objects.equals(value9, defaults.getOptionValue("composerPlaceholder")) || getAttribute("data-composerplaceholder") != null) setData("composerPlaceholder", value9.toString());;
        Object value10 = getSendLabel(); if (value10 == null) removeAttribute("data-sendlabel"); else if (!java.util.Objects.equals(value10, defaults.getOptionValue("sendLabel")) || getAttribute("data-sendlabel") != null) setData("sendLabel", value10.toString());;
        Object value11 = getStopLabel(); if (value11 == null) removeAttribute("data-stoplabel"); else if (!java.util.Objects.equals(value11, defaults.getOptionValue("stopLabel")) || getAttribute("data-stoplabel") != null) setData("stopLabel", value11.toString());;
        Object value12 = getRetryLabel(); if (value12 == null) removeAttribute("data-retrylabel"); else if (!java.util.Objects.equals(value12, defaults.getOptionValue("retryLabel")) || getAttribute("data-retrylabel") != null) setData("retryLabel", value12.toString());;
        Object value13 = getRequestHumanLabel(); if (value13 == null) removeAttribute("data-requesthumanlabel"); else if (!java.util.Objects.equals(value13, defaults.getOptionValue("requestHumanLabel")) || getAttribute("data-requesthumanlabel") != null) setData("requestHumanLabel", value13.toString());;
        Object value14 = getLoadingLabel(); if (value14 == null) removeAttribute("data-loadinglabel"); else if (!java.util.Objects.equals(value14, defaults.getOptionValue("loadingLabel")) || getAttribute("data-loadinglabel") != null) setData("loadingLabel", value14.toString());;
    }

    public Map<String, Object> getClientConfiguration() {
        dev.reuise.core.CoreComponentOptions defaults = clientConfigurationDefaults.computeIfAbsent(getComponentFactory().getClass(), ignored -> getComponentFactory().createChatBoxOptions());
        java.util.Map<String, Object> values = new java.util.LinkedHashMap<>();
        if (getAnimation() != null) values.put("animation", dev.reuise.web.core.hydration.ClientConfiguration.encodeAnimation(getAnimation()));
        java.util.List<java.util.Map<String, Object>> states = new java.util.ArrayList<>(); java.util.Set<dev.reuise.core.State> hydrationStates = new java.util.LinkedHashSet<>(getStyleStates()); hydrationStates.addAll(((dev.reuise.core.option.OptionStateTracker) getBaseComponentPart()).getRecordedOptionStates()); for (dev.reuise.core.State state : hydrationStates) { if (state == null) continue; java.util.Map<String, Object> stateValues = new java.util.LinkedHashMap<>(); if (!stateValues.isEmpty()) states.add(dev.reuise.web.core.hydration.ClientConfiguration.state(state, stateValues)); };
        return dev.reuise.web.core.hydration.ClientConfiguration.compact(values, states);
    }
}
