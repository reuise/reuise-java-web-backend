package dev.reuise.web.backend.card;
import dev.reuise.core.ComponentPart;
import dev.reuise.core.ComponentType;
import dev.reuise.core.CoreComponent;
import dev.reuise.core.CoreComponentOptions;
import dev.reuise.core.Interaction;
import dev.reuise.core.RootComponent;
import dev.reuise.core.ScreenSizeValues;
import dev.reuise.core.State;
import dev.reuise.core.layout.BackdropFilter;
import dev.reuise.core.layout.CoreContainerOptions;
import dev.reuise.core.option.OptionApplicator;
import dev.reuise.core.theme.Theme;
import dev.reuise.web.backend.WebBackendComponentFactory;
import dev.reuise.web.backend.WebBackendComponentType;
import dev.reuise.web.backend.basecomponent.WebBackendBaseComponentPart;
import dev.reuise.web.backend.layout.WebBackendContainer;
import dev.reuise.web.backend.layout.WebBackendContainerPart;
import dev.reuise.web.backend.parentcomponent.WebBackendParentComponentPart;
import dev.reuise.web.core.WebRootComponent;
import dev.reuise.web.core.card.DefaultWebCardGridPart;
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
public abstract class DefaultWebBackendCardGrid<S extends DefaultWebBackendCardGrid<S, O>, O extends WebBackendCardGridOptions> extends DefaultWebCardGridPart<S, O> implements ClientConfigurationSource , WebBackendCardGrid , WebBackendComponentType<S, O> {
    protected final WebBackendContainerPart containerPart;

    protected final WebBackendParentComponentPart parentComponentPart;

    protected final WebBackendBaseComponentPart baseComponentPart;

    private static final Map<Class<?>, CoreComponentOptions> clientConfigurationDefaults = new java.util.concurrent.ConcurrentHashMap<>();

    protected DefaultWebBackendCardGrid(O options) {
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
        if (scrim != null)
            scrim.setRootComponent(rootComponent);

        if (cardContainer != null)
            cardContainer.setRootComponent(rootComponent);

    }

    @Override
    public Theme getTheme() {
        return containerPart.getTheme();
    }

    @Override
    public S setTheme(Theme theme) {
        super.setTheme(theme);
        if (scrim != null)
            scrim.setTheme(theme);

        if (cardContainer != null)
            cardContainer.setTheme(theme);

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
    public WebBackendCardGrid getComponent() {
        return ((WebBackendCardGrid) (baseComponentPart.getComponent()));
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
    public WebBackendContainer getScrim() {
        return ((WebBackendContainer) (super.getScrim()));
    }

    @Override
    public WebBackendContainer getCardContainer() {
        return ((WebBackendContainer) (super.getCardContainer()));
    }

    public void onInitializeCommonStyle(StyleBuilder commonStyles) {
        super.onInitializeCommonStyle(commonStyles);
    }

    @Override
    public S setColumnGapAllStates(Integer columnGap) {
        setColumnGap(ScreenSizeValues.of(columnGap, columnGap));
        setColumnGap(columnGap);
        return self();
    }

    @Override
    public S setRowGapAllStates(Integer rowGap) {
        setRowGap(ScreenSizeValues.of(rowGap, rowGap));
        setRowGap(rowGap);
        return self();
    }

    @Override
    public S setGapAllStates(Integer gap) {
        setGap(ScreenSizeValues.of(gap, gap));
        setGap(gap);
        return self();
    }

    @Override
    public S setCardWidthAllStates(Integer cardWidth) {
        setCardWidth(ScreenSizeValues.of(cardWidth, cardWidth));
        setCardWidth(cardWidth);
        return self();
    }

    @Override
    public S setCardHeightAllStates(Integer cardHeight) {
        setCardHeight(ScreenSizeValues.of(cardHeight, cardHeight));
        setCardHeight(cardHeight);
        return self();
    }

    @Override
    public void writeTo(PrintWriter writer) {
        writeStartTag(writer);
        parentComponentPart.writeTo(writer);
        writeEndTag(writer);
    }

    public String getClientConfigurationType() {
        return "CardGrid";
    }

    public boolean isClientHydrationRequired() {
        return true;
    }

    public void synchronizeClientAttributes() {
        dev.reuise.core.CoreComponentOptions defaults = clientConfigurationDefaults.computeIfAbsent(getComponentFactory().getClass(), ignored -> getComponentFactory().createCardGridOptions());
        Object value0 = getColumnGap(); if (value0 == null) removeAttribute("data-columngap"); else if (!java.util.Objects.equals(value0, defaults.getOptionValue("columnGap")) || getAttribute("data-columngap") != null) setData("columnGap", value0.toString());;
        Object value1 = getRowGap(); if (value1 == null) removeAttribute("data-rowgap"); else if (!java.util.Objects.equals(value1, defaults.getOptionValue("rowGap")) || getAttribute("data-rowgap") != null) setData("rowGap", value1.toString());;
        Object value2 = getCardWidth(); if (value2 == null) removeAttribute("data-cardwidth"); else if (!java.util.Objects.equals(value2, defaults.getOptionValue("cardWidth")) || getAttribute("data-cardwidth") != null) setData("cardWidth", value2.toString());;
        Object value3 = getCardHeight(); if (value3 == null) removeAttribute("data-cardheight"); else if (!java.util.Objects.equals(value3, defaults.getOptionValue("cardHeight")) || getAttribute("data-cardheight") != null) setData("cardHeight", value3.toString());;
        Object value4 = getPositionMode(); if (value4 == null) removeAttribute("data-positionmode"); else if (!java.util.Objects.equals(value4, defaults.getOptionValue("positionMode")) || getAttribute("data-positionmode") != null) setData("positionMode", value4.toString());;
        Object value5 = isAnimationEnabled(); if (value5 == null) removeAttribute("data-animation"); else if (!java.util.Objects.equals(value5, Boolean.TRUE.equals(defaults.getOptionValue("animationEnabled"))) || getAttribute("data-animation") != null) setData("animation", value5.toString()); if (value5 == null) removeAttribute("data-animationenabled"); else if (!java.util.Objects.equals(value5, Boolean.TRUE.equals(defaults.getOptionValue("animationEnabled"))) || getAttribute("data-animationenabled") != null) setData("animationEnabled", value5.toString());;
        Object value6 = isExpandableCards(); if (value6 == null) removeAttribute("data-expandablecards"); else if (!java.util.Objects.equals(value6, Boolean.TRUE.equals(defaults.getOptionValue("expandableCards"))) || getAttribute("data-expandablecards") != null) setData("expandableCards", value6.toString());;
    }

    public Map<String, Object> getClientConfiguration() {
        dev.reuise.core.CoreComponentOptions defaults = clientConfigurationDefaults.computeIfAbsent(getComponentFactory().getClass(), ignored -> getComponentFactory().createCardGridOptions());
        java.util.Map<String, Object> values = new java.util.LinkedHashMap<>();
        dev.reuise.web.core.hydration.ClientConfiguration.putDifferent(values, "gap", getGap(), defaults.getOptionValue("gap"));
        if (getAnimation() != null) values.put("animation", dev.reuise.web.core.hydration.ClientConfiguration.encodeAnimation(getAnimation()));
        java.util.List<java.util.Map<String, Object>> states = new java.util.ArrayList<>(); java.util.Set<dev.reuise.core.State> hydrationStates = new java.util.LinkedHashSet<>(getStyleStates()); hydrationStates.addAll(((dev.reuise.core.option.OptionStateTracker) getBaseComponentPart()).getRecordedOptionStates()); for (dev.reuise.core.State state : hydrationStates) { if (state == null) continue; java.util.Map<String, Object> stateValues = new java.util.LinkedHashMap<>(); if (((dev.reuise.core.option.OptionStateTracker) getBaseComponentPart()).hasRecordedOptionState("columnGap", state)) dev.reuise.web.core.hydration.ClientConfiguration.putStateDifferent(stateValues, "columnGap", getColumnGap(state), defaults, state); if (((dev.reuise.core.option.OptionStateTracker) getBaseComponentPart()).hasRecordedOptionState("rowGap", state)) dev.reuise.web.core.hydration.ClientConfiguration.putStateDifferent(stateValues, "rowGap", getRowGap(state), defaults, state); if (getGap(state) != null) dev.reuise.web.core.hydration.ClientConfiguration.putStateDifferent(stateValues, "gap", getGap(state), defaults, state); if (((dev.reuise.core.option.OptionStateTracker) getBaseComponentPart()).hasRecordedOptionState("cardWidth", state)) dev.reuise.web.core.hydration.ClientConfiguration.putStateDifferent(stateValues, "cardWidth", getCardWidth(state), defaults, state); if (((dev.reuise.core.option.OptionStateTracker) getBaseComponentPart()).hasRecordedOptionState("cardHeight", state)) dev.reuise.web.core.hydration.ClientConfiguration.putStateDifferent(stateValues, "cardHeight", getCardHeight(state), defaults, state); if (!stateValues.isEmpty()) states.add(dev.reuise.web.core.hydration.ClientConfiguration.state(state, stateValues)); };
        return dev.reuise.web.core.hydration.ClientConfiguration.compact(values, states);
    }
}
