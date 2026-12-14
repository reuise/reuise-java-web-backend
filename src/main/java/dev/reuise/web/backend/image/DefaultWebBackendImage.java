package dev.reuise.web.backend.image;
import dev.reuise.core.ComponentAnimation;
import dev.reuise.core.ComponentPart;
import dev.reuise.core.ComponentType;
import dev.reuise.core.CoreComponent;
import dev.reuise.core.CoreComponentOptions;
import dev.reuise.core.Interaction;
import dev.reuise.core.RootComponent;
import dev.reuise.core.State;
import dev.reuise.core.basecomponent.CoreBaseComponentOptions;
import dev.reuise.core.image.ImagePlacement;
import dev.reuise.core.option.OptionApplicator;
import dev.reuise.core.theme.Theme;
import dev.reuise.web.backend.WebBackendComponentFactory;
import dev.reuise.web.backend.WebBackendComponentType;
import dev.reuise.web.backend.WebBackendRootScope;
import dev.reuise.web.backend.basecomponent.WebBackendBaseComponentPart;
import dev.reuise.web.backend.document.DefaultWebBackendDocument;
import dev.reuise.web.backend.link.WebBackendLink;
import dev.reuise.web.core.WebRootComponent;
import dev.reuise.web.core.hydration.ClientConfigurationSource;
import dev.reuise.web.core.image.DefaultWebImagePart;
import dev.reuise.web.core.image.ImageLoadedFade;
import dev.reuise.web.core.image.ImagePlacementStyles;
import dev.reuise.web.core.style.StyleOptions;
import dev.reuise.webstyles.Style;
import dev.reuise.webstyles.StyleBuilder;
import dev.reuise.webstyles.StyleSheetFactory;
import java.io.PrintWriter;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;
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
public abstract class DefaultWebBackendImage<S extends DefaultWebBackendImage<S, O>, O extends WebBackendImageOptions> extends DefaultWebImagePart<S, O> implements ClientConfigurationSource , WebBackendComponentType<S, O> , WebBackendImage {
    @Override
    public S setAnimation(ComponentAnimation animation) {
        super.setAnimation(animation);
        if (ImageLoadedFade.isLoaded(animation))
            registerLoader(loaderRoot());

        return self();
    }

    private RootComponent loaderRoot() {
        RootComponent root = getRootComponent();
        return root != null ? root : WebBackendRootScope.get();
    }

    @SuppressWarnings("rawtypes")
    private static void registerLoader(RootComponent root) {
        if ((root instanceof DefaultWebBackendDocument) && (!hasLoader(root)))
            ((DefaultWebBackendDocument) (root)).addScript(ImageLoadedFade.LOADER);

    }

    @SuppressWarnings("rawtypes")
    private static boolean hasLoader(RootComponent root) {
        if (!(root instanceof DefaultWebBackendDocument))
            return false;

        List<?> scripts = ((DefaultWebBackendDocument) (root)).getScript();
        return (scripts != null) && scripts.contains(ImageLoadedFade.LOADER);
    }

    protected final WebBackendBaseComponentPart baseComponentPart;

    private static final Map<Class<?>, CoreComponentOptions> clientConfigurationDefaults = new java.util.concurrent.ConcurrentHashMap<>();

    protected DefaultWebBackendImage(O options) {
        super(options);
        if (options.getComponent() == null)
            options.setComponent(self());

        baseComponentPart = options.getComponentFactory().createBaseComponent(((CoreBaseComponentOptions) (options.getBaseComponentPart())));
        addPart(ComponentPart.Type.BASE, baseComponentPart);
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

    // Implementation
    public void writeTo(PrintWriter writer) {
        ComponentAnimation animation = getAnimation();
        if (ImageLoadedFade.isLoaded(animation)) {
            setAttribute(ImageLoadedFade.ATTRIBUTE, ImageLoadedFade.PENDING);
            setAttribute(ImageLoadedFade.TIMING_ATTRIBUTE, ImageLoadedFade.timing(animation));
            // Without a head registration the loader runs inline, still before the image is parsed.
            if (!hasLoader(loaderRoot()))
                writer.write(("<script>" + ImageLoadedFade.LOADER) + "</script>");

        } else {
            removeAttribute(ImageLoadedFade.ATTRIBUTE);
            removeAttribute(ImageLoadedFade.TIMING_ATTRIBUTE);
        }
        ImagePlacement placement = getPlacement();
        if (placement == null) {
            writeStartTag(writer, true);
            return;
        }
        Style original = getInlineStyle();
        StyleOptions style = new StyleOptions();
        ImagePlacementStyles.apply(style, placement, false);
        if (original != null)
            style.append(original);

        setInlineStyle(style);
        try {
            writeStartTag(writer, true);
        } finally {
            setInlineStyle(original);
        }
    }

    public void writeStartTag(PrintWriter writer) {
        baseComponentPart.writeStartTag(writer);
    }

    public void writeStartTag(PrintWriter writer, String tagName, boolean close) {
        baseComponentPart.writeStartTag(writer, tagName, close);
    }

    public void writeStartTag(PrintWriter writer, boolean close) {
        baseComponentPart.writeStartTag(writer, close);
    }

    public void writeEndTag(PrintWriter writer) {
        baseComponentPart.writeEndTag(writer);
    }

    public void writeEndTag(PrintWriter writer, String tagName) {
        baseComponentPart.writeEndTag(writer, tagName);
    }

    public boolean isRehydrated() {
        if (baseComponentPart == null)
            return false;

        return baseComponentPart.isRehydrated();
    }

    public Style getComputedStyle() {
        return baseComponentPart.getComputedStyle();
    }

    public S addOrRemoveStyleClass(String styleClass, boolean add) {
        baseComponentPart.addOrRemoveStyleClass(styleClass, add);
        return self();
    }

    public boolean hasStyleClass(String styleClass) {
        return baseComponentPart.hasStyleClass(styleClass);
    }

    public S removeStyleClass(String styleClass) {
        baseComponentPart.removeStyleClass(styleClass);
        return self();
    }

    public S setAttribute(String attribute, String value) {
        baseComponentPart.setAttribute(attribute, value);
        return self();
    }

    public S setAttribute(String attribute) {
        baseComponentPart.setAttribute(attribute);
        return self();
    }

    public S removeAttribute(String attribute) {
        baseComponentPart.removeAttribute(attribute);
        return self();
    }

    public String getAttribute(String attribute) {
        return baseComponentPart.getAttribute(attribute);
    }

    public boolean hasAttribute(String attribute) {
        return baseComponentPart.hasAttribute(attribute);
    }

    public S setData(String data, String value) {
        baseComponentPart.setData(data, value);
        return self();
    }

    public String getData(String data) {
        return baseComponentPart.getData(data);
    }

    public boolean hasData(String data) {
        return baseComponentPart.hasData(data);
    }

    public S setAria(String attribute, String value) {
        baseComponentPart.setAria(attribute, value);
        return self();
    }

    public String getAria(String attribute) {
        return baseComponentPart.getAria(attribute);
    }

    public boolean hasAria(String attribute) {
        return baseComponentPart.hasAria(attribute);
    }

    public String getUniqueId() {
        return baseComponentPart.getUniqueId();
    }

    public String getUniqueStyleClass() {
        return baseComponentPart.getUniqueStyleClass();
    }

    public String getStyleSheetId() {
        return baseComponentPart.getStyleSheetId();
    }

    public String getStyleSheetId(State state) {
        return baseComponentPart.getStyleSheetId(state);
    }

    public Set<State> getStyleStates() {
        return baseComponentPart.getStyleStates();
    }

    public void setStyleSheetFactory(StyleSheetFactory styleSheetFactory) {
        baseComponentPart.setStyleSheetFactory(styleSheetFactory);
    }

    public Style getStyle(State state, Interaction interaction) {
        return baseComponentPart.getStyle(state, interaction);
    }

    public Style getStyle(Interaction interaction) {
        return baseComponentPart.getStyle(interaction);
    }

    public boolean hasWrapper() {
        return baseComponentPart.hasWrapper();
    }

    public boolean isInitialized() {
        return baseComponentPart.isInitialized();
    }

    public void log(Object obj) {
        baseComponentPart.log(obj);
    }

    public void removeFromParent() {
        baseComponentPart.removeFromParent();
    }

    @Override
    public WebBackendComponentFactory getComponentFactory() {
        return ((WebBackendComponentFactory) (baseComponentPart.getComponentFactory()));
    }

    public WebBackendBaseComponentPart getBaseComponentPart() {
        return baseComponentPart;
    }

    @Override
    public RootComponent getRootComponent() {
        return baseComponentPart.getRootComponent();
    }

    // Implementation
    @Override
    public void setRootComponent(RootComponent rootComponent) {
        super.setRootComponent(rootComponent);
        this.baseComponentPart.setRootComponent(rootComponent);
        if (ImageLoadedFade.isLoaded(getAnimation()))
            registerLoader(rootComponent);

    }

    @Override
    public Theme getTheme() {
        return baseComponentPart.getTheme();
    }

    @Override
    public S setTheme(Theme theme) {
        super.setTheme(theme);
        this.baseComponentPart.setTheme(theme);
        return self();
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
    public WebBackendImage getComponent() {
        return ((WebBackendImage) (baseComponentPart.getComponent()));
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
        baseComponentPart.onInitializeComponentType(rootComponent);
        onInitializeCommonStyle(((WebRootComponent) (rootComponent)).getCommonStyles());
    }

    @Override
    public WebBackendLink getLink() {
        return ((WebBackendLink) (super.getLink()));
    }

    public void onInitializeCommonStyle(StyleBuilder commonStyles) {
        super.onInitializeCommonStyle(commonStyles);
    }

    public String getClientConfigurationType() {
        return "Image";
    }

    public boolean isClientHydrationRequired() {
        if (getAnimation() != null) return true; return false;
    }

    public void synchronizeClientAttributes() {
    }

    public Map<String, Object> getClientConfiguration() {
        dev.reuise.core.CoreComponentOptions defaults = clientConfigurationDefaults.computeIfAbsent(getComponentFactory().getClass(), ignored -> getComponentFactory().createImageOptions());
        java.util.Map<String, Object> values = new java.util.LinkedHashMap<>();
        dev.reuise.web.core.hydration.ClientConfiguration.putDifferent(values, "intrinsicWidth", getIntrinsicWidth(), defaults.getOptionValue("intrinsicWidth"));
        dev.reuise.web.core.hydration.ClientConfiguration.putDifferent(values, "intrinsicHeight", getIntrinsicHeight(), defaults.getOptionValue("intrinsicHeight"));
        dev.reuise.web.core.hydration.ClientConfiguration.putDifferent(values, "loading", getLoading(), defaults.getOptionValue("loading"));
        dev.reuise.web.core.hydration.ClientConfiguration.putDifferent(values, "decoding", getDecoding(), defaults.getOptionValue("decoding"));
        dev.reuise.web.core.hydration.ClientConfiguration.putDifferent(values, "fetchPriority", getFetchPriority(), defaults.getOptionValue("fetchPriority"));
        dev.reuise.web.core.hydration.ClientConfiguration.putDifferent(values, "sizes", getSizes(), defaults.getOptionValue("sizes"));
        dev.reuise.web.core.hydration.ClientConfiguration.putDifferent(values, "srcSet", getSrcSet(), defaults.getOptionValue("srcSet"));
        dev.reuise.web.core.hydration.ClientConfiguration.putDifferent(values, "linkUrl", getLinkUrl(), defaults.getOptionValue("linkUrl"));
        if (getAnimation() != null) values.put("animation", dev.reuise.web.core.hydration.ClientConfiguration.encodeAnimation(getAnimation()));
        java.util.List<java.util.Map<String, Object>> states = new java.util.ArrayList<>(); java.util.Set<dev.reuise.core.State> hydrationStates = new java.util.LinkedHashSet<>(getStyleStates()); hydrationStates.addAll(((dev.reuise.core.option.OptionStateTracker) getBaseComponentPart()).getRecordedOptionStates()); for (dev.reuise.core.State state : hydrationStates) { if (state == null) continue; java.util.Map<String, Object> stateValues = new java.util.LinkedHashMap<>(); if (!stateValues.isEmpty()) states.add(dev.reuise.web.core.hydration.ClientConfiguration.state(state, stateValues)); };
        return dev.reuise.web.core.hydration.ClientConfiguration.compact(values, states);
    }
}
