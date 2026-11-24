package dev.reuise.web.backend.view;
import dev.reuise.core.ComponentPart;
import dev.reuise.core.ComponentType;
import dev.reuise.core.CoreComponent;
import dev.reuise.core.CoreComponentOptions;
import dev.reuise.core.Interaction;
import dev.reuise.core.RootComponent;
import dev.reuise.core.State;
import dev.reuise.core.layout.BackdropFilter;
import dev.reuise.core.option.OptionApplicator;
import dev.reuise.core.theme.Theme;
import dev.reuise.core.view.CoreViewOptions;
import dev.reuise.web.backend.WebBackendComponentFactory;
import dev.reuise.web.backend.WebBackendComponentType;
import dev.reuise.web.backend.basecomponent.WebBackendBaseComponentPart;
import dev.reuise.web.backend.layout.WebBackendContainerPart;
import dev.reuise.web.backend.layout.WebBackendFlexContainerPart;
import dev.reuise.web.backend.parentcomponent.WebBackendParentComponentPart;
import dev.reuise.web.core.WebRootComponent;
import dev.reuise.web.core.hydration.ClientConfigurationSource;
import dev.reuise.web.core.view.DefaultWebSheetViewPart;
import dev.reuise.web.core.view.RevealOptions;
import dev.reuise.webstyles.Style;
import dev.reuise.webstyles.StyleBuilder;
import dev.reuise.webstyles.StyleSheetFactory;
import java.io.PrintWriter;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
// Option: Parameters - WEB
// Option: ContentType - WEB
// Option: Title - CORE
// Option: Revealed - CORE
// Option: Direction - CORE
// Option: JustifyContent - CORE
// Option: AlignItems - CORE
// Option: ColumnGap - CORE
// Option: RowGap - CORE
// Option: Gap - CORE
// Option: Wrap - CORE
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
// base comp: view
// add composition for view: getParameter
// add composition for view: onReveal
// add composition for view: onHide
// base comp: flexContainer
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
public abstract class DefaultWebBackendSheetView<S extends DefaultWebBackendSheetView<S, O>, O extends WebBackendSheetViewOptions> extends DefaultWebSheetViewPart<S, O> implements ClientConfigurationSource , WebBackendSheetView , WebBackendComponentType<S, O> {
    protected final WebBackendViewPart viewPart;

    protected final WebBackendFlexContainerPart flexContainerPart;

    protected final WebBackendContainerPart containerPart;

    protected final WebBackendParentComponentPart parentComponentPart;

    protected final WebBackendBaseComponentPart baseComponentPart;

    private static final Map<Class<?>, CoreComponentOptions> clientConfigurationDefaults = new java.util.concurrent.ConcurrentHashMap<>();

    protected DefaultWebBackendSheetView(O options) {
        super(options);
        if (options.getComponent() == null)
            options.setComponent(self());

        viewPart = options.getComponentFactory().createView(((CoreViewOptions) (options.getViewPart())));
        flexContainerPart = viewPart.getFlexContainerPart();
        containerPart = flexContainerPart.getContainerPart();
        parentComponentPart = containerPart.getParentComponentPart();
        baseComponentPart = parentComponentPart.getBaseComponentPart();
        addPart(ComponentPart.Type.BASE, viewPart);
    }

    public String getParameter(String parameter) {
        return viewPart.getParameter(parameter);
    }

    public void onReveal(RevealOptions revealOptions) {
        viewPart.onReveal(revealOptions);
    }

    public void onHide() {
        viewPart.onHide();
    }

    public WebBackendViewPart getViewPart() {
        return viewPart;
    }

    @Override
    public RootComponent getRootComponent() {
        return viewPart.getRootComponent();
    }

    @Override
    public void setRootComponent(RootComponent rootComponent) {
        this.viewPart.setRootComponent(rootComponent);
    }

    @Override
    public Theme getTheme() {
        return viewPart.getTheme();
    }

    @Override
    public S setTheme(Theme theme) {
        this.viewPart.setTheme(theme);
        return self();
    }

    public WebBackendFlexContainerPart getFlexContainerPart() {
        return flexContainerPart;
    }

    @Override
    public S setBackdropFilter(BackdropFilter backdropFilter, Object value) {
        this.containerPart.setBackdropFilter(backdropFilter, value);
        return self();
    }

    public S startAnimation() {
        viewPart.startAnimation();
        return self();
    }

    public S cancelAnimation() {
        viewPart.cancelAnimation();
        return self();
    }

    public S addMarkdown(String markdown) {
        viewPart.addMarkdown(markdown);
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
        viewPart.writeStartTag(writer);
    }

    public void writeStartTag(PrintWriter writer, String tagName, boolean close) {
        viewPart.writeStartTag(writer, tagName, close);
    }

    public void writeStartTag(PrintWriter writer, boolean close) {
        viewPart.writeStartTag(writer, close);
    }

    public void writeEndTag(PrintWriter writer) {
        viewPart.writeEndTag(writer);
    }

    public void writeEndTag(PrintWriter writer, String tagName) {
        viewPart.writeEndTag(writer, tagName);
    }

    public boolean isRehydrated() {
        if (viewPart == null)
            return false;

        return viewPart.isRehydrated();
    }

    public Style getComputedStyle() {
        return viewPart.getComputedStyle();
    }

    public S addOrRemoveStyleClass(String styleClass, boolean add) {
        viewPart.addOrRemoveStyleClass(styleClass, add);
        return self();
    }

    public boolean hasStyleClass(String styleClass) {
        return viewPart.hasStyleClass(styleClass);
    }

    public S removeStyleClass(String styleClass) {
        viewPart.removeStyleClass(styleClass);
        return self();
    }

    public S setAttribute(String attribute, String value) {
        viewPart.setAttribute(attribute, value);
        return self();
    }

    public S setAttribute(String attribute) {
        viewPart.setAttribute(attribute);
        return self();
    }

    public S removeAttribute(String attribute) {
        viewPart.removeAttribute(attribute);
        return self();
    }

    public String getAttribute(String attribute) {
        return viewPart.getAttribute(attribute);
    }

    public boolean hasAttribute(String attribute) {
        return viewPart.hasAttribute(attribute);
    }

    public S setData(String data, String value) {
        viewPart.setData(data, value);
        return self();
    }

    public String getData(String data) {
        return viewPart.getData(data);
    }

    public boolean hasData(String data) {
        return viewPart.hasData(data);
    }

    public S setAria(String attribute, String value) {
        viewPart.setAria(attribute, value);
        return self();
    }

    public String getAria(String attribute) {
        return viewPart.getAria(attribute);
    }

    public boolean hasAria(String attribute) {
        return viewPart.hasAria(attribute);
    }

    public String getUniqueId() {
        return viewPart.getUniqueId();
    }

    public String getUniqueStyleClass() {
        return viewPart.getUniqueStyleClass();
    }

    public String getStyleSheetId() {
        return viewPart.getStyleSheetId();
    }

    public String getStyleSheetId(State state) {
        return viewPart.getStyleSheetId(state);
    }

    public Set<State> getStyleStates() {
        return viewPart.getStyleStates();
    }

    public void setStyleSheetFactory(StyleSheetFactory styleSheetFactory) {
        viewPart.setStyleSheetFactory(styleSheetFactory);
    }

    public Style getStyle(State state, Interaction interaction) {
        return viewPart.getStyle(state, interaction);
    }

    public Style getStyle(Interaction interaction) {
        return viewPart.getStyle(interaction);
    }

    public boolean hasWrapper() {
        return viewPart.hasWrapper();
    }

    public boolean isInitialized() {
        return viewPart.isInitialized();
    }

    public void log(Object obj) {
        viewPart.log(obj);
    }

    public void removeFromParent() {
        viewPart.removeFromParent();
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
    public WebBackendSheetView getComponent() {
        return ((WebBackendSheetView) (baseComponentPart.getComponent()));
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
        viewPart.onInitializeComponentType(rootComponent);
        onInitializeCommonStyle(((WebRootComponent) (rootComponent)).getCommonStyles());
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
        return "SheetView";
    }

    public boolean isClientHydrationRequired() {
        return true;
    }

    public void synchronizeClientAttributes() {
    }

    public Map<String, Object> getClientConfiguration() {
        dev.reuise.core.CoreComponentOptions defaults = clientConfigurationDefaults.computeIfAbsent(getComponentFactory().getClass(), ignored -> getComponentFactory().createSheetViewOptions());
        java.util.Map<String, Object> values = new java.util.LinkedHashMap<>();
        dev.reuise.web.core.hydration.ClientConfiguration.putDifferent(values, "direction", getDirection(), defaults.getOptionValue("direction"));
        dev.reuise.web.core.hydration.ClientConfiguration.putDifferent(values, "justifyContent", getJustifyContent(), defaults.getOptionValue("justifyContent"));
        dev.reuise.web.core.hydration.ClientConfiguration.putDifferent(values, "alignItems", getAlignItems(), defaults.getOptionValue("alignItems"));
        dev.reuise.web.core.hydration.ClientConfiguration.putDifferent(values, "columnGap", getColumnGap(), defaults.getOptionValue("columnGap"));
        dev.reuise.web.core.hydration.ClientConfiguration.putDifferent(values, "rowGap", getRowGap(), defaults.getOptionValue("rowGap"));
        dev.reuise.web.core.hydration.ClientConfiguration.putDifferent(values, "gap", getGap(), defaults.getOptionValue("gap"));
        dev.reuise.web.core.hydration.ClientConfiguration.putDifferent(values, "wrap", isWrap(), Boolean.TRUE.equals(defaults.getOptionValue("wrap")));
        dev.reuise.web.core.hydration.ClientConfiguration.putDifferent(values, "title", getTitle(), defaults.getOptionValue("title"));
        dev.reuise.web.core.hydration.ClientConfiguration.putDifferent(values, "revealed", isRevealed(), Boolean.TRUE.equals(defaults.getOptionValue("revealed")));
        dev.reuise.web.core.hydration.ClientConfiguration.putDifferent(values, "size", getSize(), defaults.getOptionValue("size"));
        dev.reuise.web.core.hydration.ClientConfiguration.putDifferent(values, "minSize", getMinSize(), defaults.getOptionValue("minSize"));
        dev.reuise.web.core.hydration.ClientConfiguration.putDifferent(values, "maxSize", getMaxSize(), defaults.getOptionValue("maxSize"));
        if (getAnimation() != null) values.put("animation", dev.reuise.web.core.hydration.ClientConfiguration.encodeAnimation(getAnimation()));
        java.util.List<java.util.Map<String, Object>> states = new java.util.ArrayList<>(); java.util.Set<dev.reuise.core.State> hydrationStates = new java.util.LinkedHashSet<>(getStyleStates()); hydrationStates.addAll(((dev.reuise.core.option.OptionStateTracker) getBaseComponentPart()).getRecordedOptionStates()); for (dev.reuise.core.State state : hydrationStates) { if (state == null) continue; java.util.Map<String, Object> stateValues = new java.util.LinkedHashMap<>(); if (getDirection(state) != null) dev.reuise.web.core.hydration.ClientConfiguration.putStateDifferent(stateValues, "direction", getDirection(state), defaults, state); if (getJustifyContent(state) != null) dev.reuise.web.core.hydration.ClientConfiguration.putStateDifferent(stateValues, "justifyContent", getJustifyContent(state), defaults, state); if (getAlignItems(state) != null) dev.reuise.web.core.hydration.ClientConfiguration.putStateDifferent(stateValues, "alignItems", getAlignItems(state), defaults, state); if (getColumnGap(state) != null) dev.reuise.web.core.hydration.ClientConfiguration.putStateDifferent(stateValues, "columnGap", getColumnGap(state), defaults, state); if (getRowGap(state) != null) dev.reuise.web.core.hydration.ClientConfiguration.putStateDifferent(stateValues, "rowGap", getRowGap(state), defaults, state); if (getGap(state) != null) dev.reuise.web.core.hydration.ClientConfiguration.putStateDifferent(stateValues, "gap", getGap(state), defaults, state); if (((dev.reuise.core.option.OptionStateTracker) getBaseComponentPart()).hasRecordedOptionState("wrap", state)) dev.reuise.web.core.hydration.ClientConfiguration.putStateDifferent(stateValues, "wrap", ((dev.reuise.core.option.OptionStateTracker) getBaseComponentPart()).getRecordedOptionStateValue("wrap", state), defaults, state); if (!stateValues.isEmpty()) states.add(dev.reuise.web.core.hydration.ClientConfiguration.state(state, stateValues)); };
        return dev.reuise.web.core.hydration.ClientConfiguration.compact(values, states);
    }
}
