package dev.reuise.web.backend.carousel;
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
import dev.reuise.web.backend.layout.WebBackendContainer;
import dev.reuise.web.backend.layout.WebBackendContainerPart;
import dev.reuise.web.backend.parentcomponent.WebBackendParentComponentPart;
import dev.reuise.web.backend.text.WebBackendInlineText;
import dev.reuise.web.core.WebRootComponent;
import dev.reuise.web.core.carousel.DefaultWebCarouselPart;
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
public abstract class DefaultWebBackendCarousel<S extends DefaultWebBackendCarousel<S, O>, O extends WebBackendCarouselOptions> extends DefaultWebCarouselPart<S, O> implements ClientConfigurationSource , WebBackendCarousel , WebBackendComponentType<S, O> {
    protected final WebBackendContainerPart containerPart;

    protected final WebBackendParentComponentPart parentComponentPart;

    protected final WebBackendBaseComponentPart baseComponentPart;

    private static final Map<Class<?>, CoreComponentOptions> clientConfigurationDefaults = new java.util.concurrent.ConcurrentHashMap<>();

    protected DefaultWebBackendCarousel(O options) {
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
        if (viewport != null)
            viewport.setRootComponent(rootComponent);

        if (slider != null)
            slider.setRootComponent(rootComponent);

        if (navigation != null)
            navigation.setRootComponent(rootComponent);

        if (previousButton != null)
            previousButton.setRootComponent(rootComponent);

        if (indicators != null)
            indicators.setRootComponent(rootComponent);

        if (nextButton != null)
            nextButton.setRootComponent(rootComponent);

        if (autoplayButton != null)
            autoplayButton.setRootComponent(rootComponent);

        if (announcement != null)
            announcement.setRootComponent(rootComponent);

    }

    @Override
    public Theme getTheme() {
        return containerPart.getTheme();
    }

    @Override
    public S setTheme(Theme theme) {
        super.setTheme(theme);
        if (viewport != null)
            viewport.setTheme(theme);

        if (slider != null)
            slider.setTheme(theme);

        if (navigation != null)
            navigation.setTheme(theme);

        if (previousButton != null)
            previousButton.setTheme(theme);

        if (indicators != null)
            indicators.setTheme(theme);

        if (nextButton != null)
            nextButton.setTheme(theme);

        if (autoplayButton != null)
            autoplayButton.setTheme(theme);

        if (announcement != null)
            announcement.setTheme(theme);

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
    public WebBackendCarousel getComponent() {
        return ((WebBackendCarousel) (baseComponentPart.getComponent()));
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
    public WebBackendContainer getViewport() {
        return ((WebBackendContainer) (super.getViewport()));
    }

    @Override
    public WebBackendContainer getSlider() {
        return ((WebBackendContainer) (super.getSlider()));
    }

    @Override
    public WebBackendContainer getNavigation() {
        return ((WebBackendContainer) (super.getNavigation()));
    }

    @Override
    public WebBackendButton getPreviousButton() {
        return ((WebBackendButton) (super.getPreviousButton()));
    }

    @Override
    public WebBackendContainer getIndicators() {
        return ((WebBackendContainer) (super.getIndicators()));
    }

    @Override
    public WebBackendButton getNextButton() {
        return ((WebBackendButton) (super.getNextButton()));
    }

    @Override
    public WebBackendButton getAutoplayButton() {
        return ((WebBackendButton) (super.getAutoplayButton()));
    }

    @Override
    public WebBackendInlineText getAnnouncement() {
        return ((WebBackendInlineText) (super.getAnnouncement()));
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
        return "Carousel";
    }

    public boolean isClientHydrationRequired() {
        return true;
    }

    public void synchronizeClientAttributes() {
        dev.reuise.core.CoreComponentOptions defaults = clientConfigurationDefaults.computeIfAbsent(getComponentFactory().getClass(), ignored -> getComponentFactory().createCarouselOptions());
        Object value0 = getActiveIndex(); if (value0 == null) removeAttribute("data-activeindex"); else if (!java.util.Objects.equals(value0, defaults.getOptionValue("activeIndex")) || getAttribute("data-activeindex") != null) setData("activeIndex", value0.toString());;
        Object value1 = getDefaultActiveIndex(); if (value1 == null) removeAttribute("data-defaultactiveindex"); else if (!java.util.Objects.equals(value1, defaults.getOptionValue("defaultActiveIndex")) || getAttribute("data-defaultactiveindex") != null) setData("defaultActiveIndex", value1.toString());;
        Object value2 = getGroupSize(); if (value2 == null) removeAttribute("data-groupsize"); else if (!java.util.Objects.equals(value2, defaults.getOptionValue("groupSize")) || getAttribute("data-groupsize") != null) setData("groupSize", value2.toString());;
        Object value3 = getAlign(); if (value3 == null) removeAttribute("data-align"); else if (!java.util.Objects.equals(value3, defaults.getOptionValue("align")) || getAttribute("data-align") != null) setData("align", value3.toString());;
        Object value4 = isWhitespace(); if (value4 == null) removeAttribute("data-whitespace"); else if (!java.util.Objects.equals(value4, Boolean.TRUE.equals(defaults.getOptionValue("whitespace"))) || getAttribute("data-whitespace") != null) setData("whitespace", value4.toString());;
        Object value5 = isCircular(); if (value5 == null) removeAttribute("data-circular"); else if (!java.util.Objects.equals(value5, Boolean.TRUE.equals(defaults.getOptionValue("circular"))) || getAttribute("data-circular") != null) setData("circular", value5.toString());;
        Object value6 = isDraggable(); if (value6 == null) removeAttribute("data-draggable"); else if (!java.util.Objects.equals(value6, Boolean.TRUE.equals(defaults.getOptionValue("draggable"))) || getAttribute("data-draggable") != null) setData("draggable", value6.toString());;
        Object value7 = isAutoplay(); if (value7 == null) removeAttribute("data-autoplay"); else if (!java.util.Objects.equals(value7, Boolean.TRUE.equals(defaults.getOptionValue("autoplay"))) || getAttribute("data-autoplay") != null) setData("autoplay", value7.toString());;
        Object value8 = getAutoplayInterval(); if (value8 == null) removeAttribute("data-autoplayinterval"); else if (!java.util.Objects.equals(value8, defaults.getOptionValue("autoplayInterval")) || getAttribute("data-autoplayinterval") != null) setData("autoplayInterval", value8.toString());;
        Object value9 = isPaused(); if (value9 == null) removeAttribute("data-paused"); else if (!java.util.Objects.equals(value9, Boolean.TRUE.equals(defaults.getOptionValue("paused"))) || getAttribute("data-paused") != null) setData("paused", value9.toString());;
        Object value10 = getTransitionMillis(); if (value10 == null) removeAttribute("data-transitionmillis"); else if (!java.util.Objects.equals(value10, defaults.getOptionValue("transitionMillis")) || getAttribute("data-transitionmillis") != null) setData("transitionMillis", value10.toString());;
        Object value11 = isShowNavigation(); if (value11 == null) removeAttribute("data-shownavigation"); else if (!java.util.Objects.equals(value11, Boolean.TRUE.equals(defaults.getOptionValue("showNavigation"))) || getAttribute("data-shownavigation") != null) setData("showNavigation", value11.toString());;
        Object value12 = isShowIndicators(); if (value12 == null) removeAttribute("data-showindicators"); else if (!java.util.Objects.equals(value12, Boolean.TRUE.equals(defaults.getOptionValue("showIndicators"))) || getAttribute("data-showindicators") != null) setData("showIndicators", value12.toString());;
        Object value13 = getActiveDotColor(); if (value13 == null) removeAttribute("data-activedotcolor"); else if (!java.util.Objects.equals(value13, defaults.getOptionValue("activeDotColor")) || getAttribute("data-activedotcolor") != null) setData("activeDotColor", value13.toString());;
        Object value14 = getGap(); if (value14 == null) removeAttribute("data-gap"); else if (!java.util.Objects.equals(value14, defaults.getOptionValue("gap")) || getAttribute("data-gap") != null) setData("gap", value14.toString());;
        Object value15 = getLabel(); if (value15 == null) removeAttribute("data-label"); else if (!java.util.Objects.equals(value15, defaults.getOptionValue("label")) || getAttribute("data-label") != null) setData("label", value15.toString());;
        Object value16 = getPreviousLabel(); if (value16 == null) removeAttribute("data-previouslabel"); else if (!java.util.Objects.equals(value16, defaults.getOptionValue("previousLabel")) || getAttribute("data-previouslabel") != null) setData("previousLabel", value16.toString());;
        Object value17 = getNextLabel(); if (value17 == null) removeAttribute("data-nextlabel"); else if (!java.util.Objects.equals(value17, defaults.getOptionValue("nextLabel")) || getAttribute("data-nextlabel") != null) setData("nextLabel", value17.toString());;
        Object value18 = getPlayLabel(); if (value18 == null) removeAttribute("data-playlabel"); else if (!java.util.Objects.equals(value18, defaults.getOptionValue("playLabel")) || getAttribute("data-playlabel") != null) setData("playLabel", value18.toString());;
        Object value19 = getPauseLabel(); if (value19 == null) removeAttribute("data-pauselabel"); else if (!java.util.Objects.equals(value19, defaults.getOptionValue("pauseLabel")) || getAttribute("data-pauselabel") != null) setData("pauseLabel", value19.toString());;
        Object value20 = getPageLabel(); if (value20 == null) removeAttribute("data-pagelabel"); else if (!java.util.Objects.equals(value20, defaults.getOptionValue("pageLabel")) || getAttribute("data-pagelabel") != null) setData("pageLabel", value20.toString());;
    }

    public Map<String, Object> getClientConfiguration() {
        dev.reuise.core.CoreComponentOptions defaults = clientConfigurationDefaults.computeIfAbsent(getComponentFactory().getClass(), ignored -> getComponentFactory().createCarouselOptions());
        java.util.Map<String, Object> values = new java.util.LinkedHashMap<>();
        if (getAnimation() != null) values.put("animation", dev.reuise.web.core.hydration.ClientConfiguration.encodeAnimation(getAnimation()));
        java.util.List<java.util.Map<String, Object>> states = new java.util.ArrayList<>(); java.util.Set<dev.reuise.core.State> hydrationStates = new java.util.LinkedHashSet<>(getStyleStates()); hydrationStates.addAll(((dev.reuise.core.option.OptionStateTracker) getBaseComponentPart()).getRecordedOptionStates()); for (dev.reuise.core.State state : hydrationStates) { if (state == null) continue; java.util.Map<String, Object> stateValues = new java.util.LinkedHashMap<>(); if (!stateValues.isEmpty()) states.add(dev.reuise.web.core.hydration.ClientConfiguration.state(state, stateValues)); };
        return dev.reuise.web.core.hydration.ClientConfiguration.compact(values, states);
    }
}
