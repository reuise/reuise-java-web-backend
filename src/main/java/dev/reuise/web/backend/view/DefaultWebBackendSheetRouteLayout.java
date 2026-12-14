package dev.reuise.web.backend.view;
import dev.reuise.core.ComponentAnimation;
import dev.reuise.core.ComponentPart;
import dev.reuise.core.ComponentType;
import dev.reuise.core.CoreComponent;
import dev.reuise.core.CoreComponentOptions;
import dev.reuise.core.Interaction;
import dev.reuise.core.RootComponent;
import dev.reuise.core.State;
import dev.reuise.core.layout.BackdropFilter;
import dev.reuise.core.layout.CoreSheetLayoutOptions;
import dev.reuise.core.option.OptionApplicator;
import dev.reuise.core.theme.Theme;
import dev.reuise.core.view.SheetSize;
import dev.reuise.web.backend.WebBackendComponentFactory;
import dev.reuise.web.backend.WebBackendComponentType;
import dev.reuise.web.backend.basecomponent.WebBackendBaseComponentPart;
import dev.reuise.web.backend.layout.WebBackendContainer;
import dev.reuise.web.backend.layout.WebBackendContainerPart;
import dev.reuise.web.backend.layout.WebBackendSheetLayoutPart;
import dev.reuise.web.backend.parentcomponent.WebBackendParentComponentPart;
import dev.reuise.web.backend.splitcontainer.WebBackendSplitContainerDivider;
import dev.reuise.web.backend.splitcontainer.WebBackendSplitContainerPanel;
import dev.reuise.web.backend.splitcontainer.WebBackendSplitContainerPart;
import dev.reuise.web.core.WebRootComponent;
import dev.reuise.web.core.hydration.ClientConfigurationSource;
import dev.reuise.web.core.view.DefaultWebSheetRouteLayoutPart;
import dev.reuise.webstyles.Style;
import dev.reuise.webstyles.StyleBuilder;
import dev.reuise.webstyles.StyleSheetFactory;
import java.io.PrintWriter;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
// Option: Direction - CORE
// Option: ReverseDirection - CORE
// Option: Resizable - CORE
// Option: SplitPosition - CORE
// Option: MinSplitPosition - CORE
// Option: MaxSplitPosition - CORE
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
// base comp: sheetLayout
// add composition for sheetLayout: setSheetSize
// add composition for sheetLayout: setMinSheetSize
// add composition for sheetLayout: setMaxSheetSize
// base comp: splitContainer
// add composition for splitContainer: setPanelAnimation
// add composition for splitContainer: startPanelAnimation
// add composition for splitContainer: cancelPanelAnimation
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
public abstract class DefaultWebBackendSheetRouteLayout<S extends DefaultWebBackendSheetRouteLayout<S, O>, O extends WebBackendSheetRouteLayoutOptions> extends DefaultWebSheetRouteLayoutPart<S, O> implements ClientConfigurationSource , WebBackendComponentType<S, O> , WebBackendSheetRouteLayout {
    protected final WebBackendSheetLayoutPart sheetLayoutPart;

    protected final WebBackendSplitContainerPart splitContainerPart;

    protected final WebBackendContainerPart containerPart;

    protected final WebBackendParentComponentPart parentComponentPart;

    protected final WebBackendBaseComponentPart baseComponentPart;

    private static final Map<Class<?>, CoreComponentOptions> clientConfigurationDefaults = new java.util.concurrent.ConcurrentHashMap<>();

    protected DefaultWebBackendSheetRouteLayout(O options) {
        super(options);
        if (options.getComponent() == null)
            options.setComponent(self());

        sheetLayoutPart = options.getComponentFactory().createSheetLayout(((CoreSheetLayoutOptions) (options.getSheetLayoutPart())));
        splitContainerPart = sheetLayoutPart.getSplitContainerPart();
        containerPart = splitContainerPart.getContainerPart();
        parentComponentPart = containerPart.getParentComponentPart();
        baseComponentPart = parentComponentPart.getBaseComponentPart();
        addPart(ComponentPart.Type.BASE, sheetLayoutPart);
    }

    public S setSheetSize(Object sheetSize) {
        sheetLayoutPart.setSheetSize(sheetSize);
        return self();
    }

    public S setSheetSize(SheetSize sheetSize) {
        sheetLayoutPart.setSheetSize(sheetSize);
        return self();
    }

    public S setMinSheetSize(Object minSheetSize) {
        sheetLayoutPart.setMinSheetSize(minSheetSize);
        return self();
    }

    public S setMaxSheetSize(Object maxSheetSize) {
        sheetLayoutPart.setMaxSheetSize(maxSheetSize);
        return self();
    }

    public WebBackendSheetLayoutPart getSheetLayoutPart() {
        return sheetLayoutPart;
    }

    @Override
    public RootComponent getRootComponent() {
        return sheetLayoutPart.getRootComponent();
    }

    @Override
    public void setRootComponent(RootComponent rootComponent) {
        super.setRootComponent(rootComponent);
        this.sheetLayoutPart.setRootComponent(rootComponent);
        if (routeLayout != null)
            routeLayout.setRootComponent(rootComponent);

    }

    @Override
    public Theme getTheme() {
        return sheetLayoutPart.getTheme();
    }

    @Override
    public S setTheme(Theme theme) {
        super.setTheme(theme);
        if (routeLayout != null)
            routeLayout.setTheme(theme);

        this.sheetLayoutPart.setTheme(theme);
        return self();
    }

    public S setPanelAnimation(ComponentAnimation animation) {
        sheetLayoutPart.setPanelAnimation(animation);
        return self();
    }

    public S startPanelAnimation() {
        sheetLayoutPart.startPanelAnimation();
        return self();
    }

    public S cancelPanelAnimation() {
        sheetLayoutPart.cancelPanelAnimation();
        return self();
    }

    public WebBackendSplitContainerPart getSplitContainerPart() {
        return splitContainerPart;
    }

    @Override
    public WebBackendContainer getContainer() {
        return splitContainerPart.getContainer();
    }

    @Override
    public WebBackendSplitContainerPanel getStartPanel() {
        return splitContainerPart.getStartPanel();
    }

    @Override
    public WebBackendSplitContainerDivider getDivider() {
        return splitContainerPart.getDivider();
    }

    @Override
    public WebBackendSplitContainerPanel getEndPanel() {
        return splitContainerPart.getEndPanel();
    }

    @Override
    public S setBackdropFilter(BackdropFilter backdropFilter, Object value) {
        this.containerPart.setBackdropFilter(backdropFilter, value);
        return self();
    }

    public S startAnimation() {
        sheetLayoutPart.startAnimation();
        return self();
    }

    public S cancelAnimation() {
        sheetLayoutPart.cancelAnimation();
        return self();
    }

    public S addMarkdown(String markdown) {
        sheetLayoutPart.addMarkdown(markdown);
        return self();
    }

    public WebBackendContainerPart getContainerPart() {
        return containerPart;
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
        sheetLayoutPart.writeStartTag(writer);
    }

    public void writeStartTag(PrintWriter writer, String tagName, boolean close) {
        sheetLayoutPart.writeStartTag(writer, tagName, close);
    }

    public void writeStartTag(PrintWriter writer, boolean close) {
        sheetLayoutPart.writeStartTag(writer, close);
    }

    public void writeEndTag(PrintWriter writer) {
        sheetLayoutPart.writeEndTag(writer);
    }

    public void writeEndTag(PrintWriter writer, String tagName) {
        sheetLayoutPart.writeEndTag(writer, tagName);
    }

    public boolean isRehydrated() {
        if (sheetLayoutPart == null)
            return false;

        return sheetLayoutPart.isRehydrated();
    }

    public Style getComputedStyle() {
        return sheetLayoutPart.getComputedStyle();
    }

    public S addOrRemoveStyleClass(String styleClass, boolean add) {
        sheetLayoutPart.addOrRemoveStyleClass(styleClass, add);
        return self();
    }

    public boolean hasStyleClass(String styleClass) {
        return sheetLayoutPart.hasStyleClass(styleClass);
    }

    public S removeStyleClass(String styleClass) {
        sheetLayoutPart.removeStyleClass(styleClass);
        return self();
    }

    public S setAttribute(String attribute, String value) {
        sheetLayoutPart.setAttribute(attribute, value);
        return self();
    }

    public S setAttribute(String attribute) {
        sheetLayoutPart.setAttribute(attribute);
        return self();
    }

    public S removeAttribute(String attribute) {
        sheetLayoutPart.removeAttribute(attribute);
        return self();
    }

    public String getAttribute(String attribute) {
        return sheetLayoutPart.getAttribute(attribute);
    }

    public boolean hasAttribute(String attribute) {
        return sheetLayoutPart.hasAttribute(attribute);
    }

    public S setData(String data, String value) {
        sheetLayoutPart.setData(data, value);
        return self();
    }

    public String getData(String data) {
        return sheetLayoutPart.getData(data);
    }

    public boolean hasData(String data) {
        return sheetLayoutPart.hasData(data);
    }

    public S setAria(String attribute, String value) {
        sheetLayoutPart.setAria(attribute, value);
        return self();
    }

    public String getAria(String attribute) {
        return sheetLayoutPart.getAria(attribute);
    }

    public boolean hasAria(String attribute) {
        return sheetLayoutPart.hasAria(attribute);
    }

    public String getUniqueId() {
        return sheetLayoutPart.getUniqueId();
    }

    public String getUniqueStyleClass() {
        return sheetLayoutPart.getUniqueStyleClass();
    }

    public String getStyleSheetId() {
        return sheetLayoutPart.getStyleSheetId();
    }

    public String getStyleSheetId(State state) {
        return sheetLayoutPart.getStyleSheetId(state);
    }

    public Set<State> getStyleStates() {
        return sheetLayoutPart.getStyleStates();
    }

    public void setStyleSheetFactory(StyleSheetFactory styleSheetFactory) {
        sheetLayoutPart.setStyleSheetFactory(styleSheetFactory);
    }

    public Style getStyle(State state, Interaction interaction) {
        return sheetLayoutPart.getStyle(state, interaction);
    }

    public Style getStyle(Interaction interaction) {
        return sheetLayoutPart.getStyle(interaction);
    }

    public boolean hasWrapper() {
        return sheetLayoutPart.hasWrapper();
    }

    public boolean isInitialized() {
        return sheetLayoutPart.isInitialized();
    }

    public void log(Object obj) {
        sheetLayoutPart.log(obj);
    }

    public void removeFromParent() {
        sheetLayoutPart.removeFromParent();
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
    public WebBackendSheetRouteLayout getComponent() {
        return ((WebBackendSheetRouteLayout) (baseComponentPart.getComponent()));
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
        sheetLayoutPart.onInitializeComponentType(rootComponent);
        onInitializeCommonStyle(((WebRootComponent) (rootComponent)).getCommonStyles());
    }

    @Override
    public WebBackendRouteLayout getRouteLayout() {
        return ((WebBackendRouteLayout) (super.getRouteLayout()));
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
        return "SheetRouteLayout";
    }

    public boolean isClientHydrationRequired() {
        if (isResizable()) return true; if (getAnimation() != null) return true; return false;
    }

    public void synchronizeClientAttributes() {
        dev.reuise.core.CoreComponentOptions defaults = clientConfigurationDefaults.computeIfAbsent(getComponentFactory().getClass(), ignored -> getComponentFactory().createSheetRouteLayoutOptions());
        Object value0 = getDirection(); if (value0 == null) removeAttribute("data-direction"); else if (!java.util.Objects.equals(value0, defaults.getOptionValue("direction")) || getAttribute("data-direction") != null) setData("direction", value0.toString());;
        Object value1 = isReverseDirection(); if (value1 == null) removeAttribute("data-reversedirection"); else if (!java.util.Objects.equals(value1, Boolean.TRUE.equals(defaults.getOptionValue("reverseDirection"))) || getAttribute("data-reversedirection") != null) setData("reverseDirection", value1.toString());;
        Object value2 = isResizable(); if (value2 == null) removeAttribute("data-resizable"); else if (!java.util.Objects.equals(value2, Boolean.TRUE.equals(defaults.getOptionValue("resizable"))) || getAttribute("data-resizable") != null) setData("resizable", value2.toString());;
    }

    public Map<String, Object> getClientConfiguration() {
        dev.reuise.core.CoreComponentOptions defaults = clientConfigurationDefaults.computeIfAbsent(getComponentFactory().getClass(), ignored -> getComponentFactory().createSheetRouteLayoutOptions());
        java.util.Map<String, Object> values = new java.util.LinkedHashMap<>();
        dev.reuise.web.core.hydration.ClientConfiguration.putDifferent(values, "minSplitPosition", getMinSplitPosition(), defaults.getOptionValue("minSplitPosition"));
        dev.reuise.web.core.hydration.ClientConfiguration.putDifferent(values, "maxSplitPosition", getMaxSplitPosition(), defaults.getOptionValue("maxSplitPosition"));
        if (getAnimation() != null) values.put("animation", dev.reuise.web.core.hydration.ClientConfiguration.encodeAnimation(getAnimation()));
        java.util.List<java.util.Map<String, Object>> states = new java.util.ArrayList<>(); java.util.Set<dev.reuise.core.State> hydrationStates = new java.util.LinkedHashSet<>(getStyleStates()); hydrationStates.addAll(((dev.reuise.core.option.OptionStateTracker) getBaseComponentPart()).getRecordedOptionStates()); for (dev.reuise.core.State state : hydrationStates) { if (state == null) continue; java.util.Map<String, Object> stateValues = new java.util.LinkedHashMap<>(); if (((dev.reuise.core.option.OptionStateTracker) getBaseComponentPart()).hasRecordedOptionState("direction", state)) dev.reuise.web.core.hydration.ClientConfiguration.putStateDifferent(stateValues, "direction", getDirection(state), defaults, state); if (((dev.reuise.core.option.OptionStateTracker) getBaseComponentPart()).hasRecordedOptionState("reverseDirection", state)) dev.reuise.web.core.hydration.ClientConfiguration.putStateDifferent(stateValues, "reverseDirection", ((dev.reuise.core.option.OptionStateTracker) getBaseComponentPart()).getRecordedOptionStateValue("reverseDirection", state), defaults, state); if (((dev.reuise.core.option.OptionStateTracker) getBaseComponentPart()).hasRecordedOptionState("minSplitPosition", state)) dev.reuise.web.core.hydration.ClientConfiguration.putStateDifferent(stateValues, "minSplitPosition", getMinSplitPosition(state), defaults, state); if (((dev.reuise.core.option.OptionStateTracker) getBaseComponentPart()).hasRecordedOptionState("maxSplitPosition", state)) dev.reuise.web.core.hydration.ClientConfiguration.putStateDifferent(stateValues, "maxSplitPosition", getMaxSplitPosition(state), defaults, state); if (!stateValues.isEmpty()) states.add(dev.reuise.web.core.hydration.ClientConfiguration.state(state, stateValues)); };
        return dev.reuise.web.core.hydration.ClientConfiguration.compact(values, states);
    }
}
