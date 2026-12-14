package dev.reuise.web.backend.media;
import dev.reuise.core.ComponentPart;
import dev.reuise.core.ComponentType;
import dev.reuise.core.CoreComponent;
import dev.reuise.core.CoreComponentOptions;
import dev.reuise.core.Interaction;
import dev.reuise.core.RootComponent;
import dev.reuise.core.State;
import dev.reuise.core.media.CoreMediaPlayerOptions;
import dev.reuise.core.option.OptionApplicator;
import dev.reuise.core.theme.Theme;
import dev.reuise.web.backend.WebBackendComponentFactory;
import dev.reuise.web.backend.WebBackendComponentType;
import dev.reuise.web.backend.basecomponent.WebBackendBaseComponentPart;
import dev.reuise.web.backend.parentcomponent.WebBackendParentComponentPart;
import dev.reuise.web.core.WebRootComponent;
import dev.reuise.web.core.hydration.ClientConfigurationSource;
import dev.reuise.web.core.media.DefaultWebVideoPlayerPart;
import dev.reuise.webstyles.Style;
import dev.reuise.webstyles.StyleBuilder;
import dev.reuise.webstyles.StyleSheetFactory;
import java.io.PrintWriter;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
// Option: Autoplay - CORE
// Option: Controls - CORE
// Option: Loop - CORE
// Option: Muted - CORE
// Option: Url - CORE
// Option: TextTracks - CORE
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
// base comp: mediaPlayer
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
public abstract class DefaultWebBackendVideoPlayer<S extends DefaultWebBackendVideoPlayer<S, O>, O extends WebBackendVideoPlayerOptions> extends DefaultWebVideoPlayerPart<S, O> implements WebBackendVideoPlayer , ClientConfigurationSource , WebBackendComponentType<S, O> {
    protected final WebBackendMediaPlayerPart mediaPlayerPart;

    protected final WebBackendParentComponentPart parentComponentPart;

    protected final WebBackendBaseComponentPart baseComponentPart;

    private static final Map<Class<?>, CoreComponentOptions> clientConfigurationDefaults = new java.util.concurrent.ConcurrentHashMap<>();

    protected DefaultWebBackendVideoPlayer(O options) {
        super(options);
        if (options.getComponent() == null)
            options.setComponent(self());

        mediaPlayerPart = options.getComponentFactory().createMediaPlayer(((CoreMediaPlayerOptions) (options.getMediaPlayerPart())));
        parentComponentPart = mediaPlayerPart.getParentComponentPart();
        baseComponentPart = parentComponentPart.getBaseComponentPart();
        addPart(ComponentPart.Type.BASE, mediaPlayerPart);
    }

    @Override
    public void refreshTextTracks() {
        this.mediaPlayerPart.refreshTextTracks();
    }

    public WebBackendMediaPlayerPart getMediaPlayerPart() {
        return mediaPlayerPart;
    }

    @Override
    public RootComponent getRootComponent() {
        return mediaPlayerPart.getRootComponent();
    }

    @Override
    public void setRootComponent(RootComponent rootComponent) {
        this.mediaPlayerPart.setRootComponent(rootComponent);
    }

    @Override
    public Theme getTheme() {
        return mediaPlayerPart.getTheme();
    }

    @Override
    public S setTheme(Theme theme) {
        this.mediaPlayerPart.setTheme(theme);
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

    public void writeTo(PrintWriter writer) {
        mediaPlayerPart.writeTo(writer);
    }

    public void writeStartTag(PrintWriter writer) {
        mediaPlayerPart.writeStartTag(writer);
    }

    public void writeStartTag(PrintWriter writer, String tagName, boolean close) {
        mediaPlayerPart.writeStartTag(writer, tagName, close);
    }

    public void writeStartTag(PrintWriter writer, boolean close) {
        mediaPlayerPart.writeStartTag(writer, close);
    }

    public void writeEndTag(PrintWriter writer) {
        mediaPlayerPart.writeEndTag(writer);
    }

    public void writeEndTag(PrintWriter writer, String tagName) {
        mediaPlayerPart.writeEndTag(writer, tagName);
    }

    public boolean isRehydrated() {
        if (mediaPlayerPart == null)
            return false;

        return mediaPlayerPart.isRehydrated();
    }

    public Style getComputedStyle() {
        return mediaPlayerPart.getComputedStyle();
    }

    public S addOrRemoveStyleClass(String styleClass, boolean add) {
        mediaPlayerPart.addOrRemoveStyleClass(styleClass, add);
        return self();
    }

    public boolean hasStyleClass(String styleClass) {
        return mediaPlayerPart.hasStyleClass(styleClass);
    }

    public S removeStyleClass(String styleClass) {
        mediaPlayerPart.removeStyleClass(styleClass);
        return self();
    }

    public S setAttribute(String attribute, String value) {
        mediaPlayerPart.setAttribute(attribute, value);
        return self();
    }

    public S setAttribute(String attribute) {
        mediaPlayerPart.setAttribute(attribute);
        return self();
    }

    public S removeAttribute(String attribute) {
        mediaPlayerPart.removeAttribute(attribute);
        return self();
    }

    public String getAttribute(String attribute) {
        return mediaPlayerPart.getAttribute(attribute);
    }

    public boolean hasAttribute(String attribute) {
        return mediaPlayerPart.hasAttribute(attribute);
    }

    public S setData(String data, String value) {
        mediaPlayerPart.setData(data, value);
        return self();
    }

    public String getData(String data) {
        return mediaPlayerPart.getData(data);
    }

    public boolean hasData(String data) {
        return mediaPlayerPart.hasData(data);
    }

    public S setAria(String attribute, String value) {
        mediaPlayerPart.setAria(attribute, value);
        return self();
    }

    public String getAria(String attribute) {
        return mediaPlayerPart.getAria(attribute);
    }

    public boolean hasAria(String attribute) {
        return mediaPlayerPart.hasAria(attribute);
    }

    public String getUniqueId() {
        return mediaPlayerPart.getUniqueId();
    }

    public String getUniqueStyleClass() {
        return mediaPlayerPart.getUniqueStyleClass();
    }

    public String getStyleSheetId() {
        return mediaPlayerPart.getStyleSheetId();
    }

    public String getStyleSheetId(State state) {
        return mediaPlayerPart.getStyleSheetId(state);
    }

    public Set<State> getStyleStates() {
        return mediaPlayerPart.getStyleStates();
    }

    public void setStyleSheetFactory(StyleSheetFactory styleSheetFactory) {
        mediaPlayerPart.setStyleSheetFactory(styleSheetFactory);
    }

    public Style getStyle(State state, Interaction interaction) {
        return mediaPlayerPart.getStyle(state, interaction);
    }

    public Style getStyle(Interaction interaction) {
        return mediaPlayerPart.getStyle(interaction);
    }

    public boolean hasWrapper() {
        return mediaPlayerPart.hasWrapper();
    }

    public boolean isInitialized() {
        return mediaPlayerPart.isInitialized();
    }

    public void log(Object obj) {
        mediaPlayerPart.log(obj);
    }

    public void removeFromParent() {
        mediaPlayerPart.removeFromParent();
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
    public WebBackendVideoPlayer getComponent() {
        return ((WebBackendVideoPlayer) (baseComponentPart.getComponent()));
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
        mediaPlayerPart.onInitializeComponentType(rootComponent);
        onInitializeCommonStyle(((WebRootComponent) (rootComponent)).getCommonStyles());
    }

    public void onInitializeCommonStyle(StyleBuilder commonStyles) {
        super.onInitializeCommonStyle(commonStyles);
    }

    public String getClientConfigurationType() {
        return "VideoPlayer";
    }

    public boolean isClientHydrationRequired() {
        return true;
    }

    public void synchronizeClientAttributes() {
        dev.reuise.core.CoreComponentOptions defaults = clientConfigurationDefaults.computeIfAbsent(getComponentFactory().getClass(), ignored -> getComponentFactory().createVideoPlayerOptions());
        Object value0 = isClickToPlay(); if (value0 == null) removeAttribute("data-clicktoplay"); else if (!java.util.Objects.equals(value0, Boolean.TRUE.equals(defaults.getOptionValue("clickToPlay"))) || getAttribute("data-clicktoplay") != null) setData("clickToPlay", value0.toString());;
        Object value1 = getPreload(); if (value1 == null) removeAttribute("data-preload"); else if (!java.util.Objects.equals(value1, defaults.getOptionValue("preload")) || getAttribute("data-preload") != null) setData("preload", value1.toString());;
        Object value2 = isPlaysInline(); if (value2 == null) removeAttribute("data-playsinline"); else if (!java.util.Objects.equals(value2, Boolean.TRUE.equals(defaults.getOptionValue("playsInline"))) || getAttribute("data-playsinline") != null) setData("playsInline", value2.toString());;
        Object value3 = getAspectRatio(); if (value3 == null) removeAttribute("data-aspectratio"); else if (!java.util.Objects.equals(value3, defaults.getOptionValue("aspectRatio")) || getAttribute("data-aspectratio") != null) setData("aspectRatio", value3.toString());;
        Object value4 = getObjectFit(); if (value4 == null) removeAttribute("data-objectfit"); else if (!java.util.Objects.equals(value4, defaults.getOptionValue("objectFit")) || getAttribute("data-objectfit") != null) setData("objectFit", value4.toString());;
        Object value5 = getPlayLabel(); if (value5 == null) removeAttribute("data-playlabel"); else if (!java.util.Objects.equals(value5, defaults.getOptionValue("playLabel")) || getAttribute("data-playlabel") != null) setData("playLabel", value5.toString());;
        Object value6 = getMobilePoster(); if (value6 == null) removeAttribute("data-mobileposter"); else if (!java.util.Objects.equals(value6, defaults.getOptionValue("mobilePoster")) || getAttribute("data-mobileposter") != null) setData("mobilePoster", value6.toString());;
        Object value7 = getMobilePosterBreakpoint(); if (value7 == null) removeAttribute("data-mobileposterbreakpoint"); else if (!java.util.Objects.equals(value7, defaults.getOptionValue("mobilePosterBreakpoint")) || getAttribute("data-mobileposterbreakpoint") != null) setData("mobilePosterBreakpoint", value7.toString());;
        Object value8 = getStartTime(); if (value8 == null) removeAttribute("data-starttime"); else if (!java.util.Objects.equals(value8, defaults.getOptionValue("startTime")) || getAttribute("data-starttime") != null) setData("startTime", value8.toString());;
        Object value9 = getEndTime(); if (value9 == null) removeAttribute("data-endtime"); else if (!java.util.Objects.equals(value9, defaults.getOptionValue("endTime")) || getAttribute("data-endtime") != null) setData("endTime", value9.toString());;
        Object value10 = isBackground(); if (value10 == null) removeAttribute("data-background"); else if (!java.util.Objects.equals(value10, Boolean.TRUE.equals(defaults.getOptionValue("background"))) || getAttribute("data-background") != null) setData("background", value10.toString());;
        Object value11 = isPauseWhenOffscreen(); if (value11 == null) removeAttribute("data-pausewhenoffscreen"); else if (!java.util.Objects.equals(value11, Boolean.TRUE.equals(defaults.getOptionValue("pauseWhenOffscreen"))) || getAttribute("data-pausewhenoffscreen") != null) setData("pauseWhenOffscreen", value11.toString());;
        Object value12 = isExclusivePlayback(); if (value12 == null) removeAttribute("data-exclusiveplayback"); else if (!java.util.Objects.equals(value12, Boolean.TRUE.equals(defaults.getOptionValue("exclusivePlayback"))) || getAttribute("data-exclusiveplayback") != null) setData("exclusivePlayback", value12.toString());;
        Object value13 = isShowDuration(); if (value13 == null) removeAttribute("data-showduration"); else if (!java.util.Objects.equals(value13, Boolean.TRUE.equals(defaults.getOptionValue("showDuration"))) || getAttribute("data-showduration") != null) setData("showDuration", value13.toString());;
        Object value14 = getDurationLabel(); if (value14 == null) removeAttribute("data-durationlabel"); else if (!java.util.Objects.equals(value14, defaults.getOptionValue("durationLabel")) || getAttribute("data-durationlabel") != null) setData("durationLabel", value14.toString());;
        Object value15 = getMaxFrameWidth(); if (value15 == null) removeAttribute("data-maxframewidth"); else if (!java.util.Objects.equals(value15, defaults.getOptionValue("maxFrameWidth")) || getAttribute("data-maxframewidth") != null) setData("maxFrameWidth", value15.toString());;
    }

    public Map<String, Object> getClientConfiguration() {
        dev.reuise.core.CoreComponentOptions defaults = clientConfigurationDefaults.computeIfAbsent(getComponentFactory().getClass(), ignored -> getComponentFactory().createVideoPlayerOptions());
        java.util.Map<String, Object> values = new java.util.LinkedHashMap<>();
        dev.reuise.web.core.hydration.ClientConfiguration.putDifferent(values, "autoplay", isAutoplay(), Boolean.TRUE.equals(defaults.getOptionValue("autoplay")));
        dev.reuise.web.core.hydration.ClientConfiguration.putDifferent(values, "controls", isControls(), Boolean.TRUE.equals(defaults.getOptionValue("controls")));
        dev.reuise.web.core.hydration.ClientConfiguration.putDifferent(values, "loop", isLoop(), Boolean.TRUE.equals(defaults.getOptionValue("loop")));
        dev.reuise.web.core.hydration.ClientConfiguration.putDifferent(values, "muted", isMuted(), Boolean.TRUE.equals(defaults.getOptionValue("muted")));
        java.util.List<java.util.Map<String, Object>> states = new java.util.ArrayList<>(); java.util.Set<dev.reuise.core.State> hydrationStates = new java.util.LinkedHashSet<>(getStyleStates()); hydrationStates.addAll(((dev.reuise.core.option.OptionStateTracker) getBaseComponentPart()).getRecordedOptionStates()); for (dev.reuise.core.State state : hydrationStates) { if (state == null) continue; java.util.Map<String, Object> stateValues = new java.util.LinkedHashMap<>(); if (!stateValues.isEmpty()) states.add(dev.reuise.web.core.hydration.ClientConfiguration.state(state, stateValues)); };
        return dev.reuise.web.core.hydration.ClientConfiguration.compact(values, states);
    }
}
