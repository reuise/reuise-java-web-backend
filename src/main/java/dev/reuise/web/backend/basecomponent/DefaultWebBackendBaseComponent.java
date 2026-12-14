package dev.reuise.web.backend.basecomponent;
import dev.reuise.core.ComponentUtils;
import dev.reuise.core.CoreComponent;
import dev.reuise.core.CoreComponentOptions;
import dev.reuise.core.HtmlEscaper;
import dev.reuise.core.LinkUrlResolverState;
import dev.reuise.core.RootComponent;
import dev.reuise.core.ScreenSizeValues;
import dev.reuise.core.State;
import dev.reuise.core.carousel.CoreCarousel;
import dev.reuise.core.carousel.CoreCarouselCard;
import dev.reuise.core.option.OptionApplicator;
import dev.reuise.core.splitcontainer.CoreSplitContainer;
import dev.reuise.core.splitcontainer.CoreSplitContainerPanel;
import dev.reuise.web.backend.WebBackendComponentFactory;
import dev.reuise.web.backend.WebBackendComponentType;
import dev.reuise.web.backend.style.StyleDeduplicationRegistry;
import dev.reuise.web.backend.style.WebBackendStyleSheet;
import dev.reuise.web.core.WebRootComponent;
import dev.reuise.web.core.basecomponent.DefaultWebBaseComponentPart;
import dev.reuise.web.core.document.HydrationJson;
import dev.reuise.web.core.hydration.ClientConfiguration;
import dev.reuise.web.core.hydration.ClientConfigurationSource;
import dev.reuise.webstyles.Style;
import dev.reuise.webstyles.StyleBuilder;
import dev.reuise.webstyles.StyleSheet;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
public abstract class DefaultWebBackendBaseComponent<S extends DefaultWebBackendBaseComponent<S, O>, O extends WebBackendBaseComponentOptions> extends DefaultWebBaseComponentPart<S, O> implements ClientConfigurationSource , WebBackendComponentType<S, O> , WebBackendBaseComponent {
    @Override
    public WebBackendBaseComponent getComponent() {
        return ((WebBackendBaseComponent) (super.getComponent()));
    }

    @Override
    public String getUniqueId() {
        if (uniqueId == null)
            uniqueId = "reuise-B" + ComponentUtils.generateRandomString();

        return uniqueId;
    }

    @Override
    public String getUniqueStyleClass() {
        if (uniqueStyleClass == null)
            uniqueStyleClass = "reuise-style_B" + ComponentUtils.generateRandomString();

        return uniqueStyleClass;
    }

    public Boolean getHydrationOverride() {
        return hydrate;
    }

    private boolean isCarouselContentDependency() {
        CoreComponent parent = getComponent().getParent();
        if ((!(parent instanceof CoreCarousel)) || (getComponent() instanceof CoreCarouselCard))
            return false;

        CoreCarousel carousel = ((CoreCarousel) (parent)).getComponent();
        if ((carousel.getSlider() == null) || (!carousel.getSlider().getChildren().contains(getComponent())))
            return false;

        Object base = carousel.getBaseComponentPart();
        return (base instanceof DefaultWebBackendBaseComponent) && (!Boolean.FALSE.equals(((DefaultWebBackendBaseComponent<?, ?>) (base)).getHydrationOverride()));
    }

    private boolean splitPanelDependency;

    private void markSplitContainerPanels() {
        if (!(getComponent() instanceof CoreSplitContainer))
            return;

        CoreSplitContainer split = ((CoreSplitContainer) (getComponent()));
        boolean dependency = Boolean.TRUE.equals(split.isResizable()) && (!Boolean.FALSE.equals(hydrate));
        for (CoreSplitContainerPanel panel : new CoreSplitContainerPanel[]{ split.getStartPanel(), split.getEndPanel() }) {
            Object base = (panel == null) ? null : panel.getBaseComponentPart();
            // Generation rebinds the raw self type to the composed class, which has different type parameters.
            if (base instanceof DefaultWebBackendBaseComponent)
                ((DefaultWebBackendBaseComponent) (base)).splitPanelDependency = dependency;

        }
    }

    // Resizable split panels publish min/max size as data attributes, so they must be (config-free) islands.
    private boolean isSplitContainerPanelDependency() {
        return splitPanelDependency && (getComponent() instanceof CoreSplitContainerPanel);
    }

    protected void writeStartTag(PrintWriter writer, HtmlWriterOptions.HtmlWriterStartTagOptions opts) {
        markSplitContainerPanels();
        if (getComponent() instanceof ClientConfigurationSource) {
            ClientConfigurationSource source = ((ClientConfigurationSource) (getComponent()));
            if (Boolean.FALSE.equals(hydrate))
                setAttribute(ClientConfiguration.DISABLED_ATTRIBUTE, "false");
            else
                removeAttribute(ClientConfiguration.DISABLED_ATTRIBUTE);

            if (Boolean.TRUE.equals(hydrate) || ((hydrate == null) && ((source.isClientHydrationRequired() || isCarouselContentDependency()) || isSplitContainerPanelDependency()))) {
                source.synchronizeClientAttributes();
                setAttribute(ClientConfiguration.TYPE_ATTRIBUTE, source.getClientConfigurationType());
                Map<String, Object> configuration = source.getClientConfiguration();
                if (configuration.isEmpty())
                    removeAttribute(ClientConfiguration.ATTRIBUTE);
                else
                    setAttribute(ClientConfiguration.ATTRIBUTE, HydrationJson.encode(configuration));

            } else {
                removeAttribute(ClientConfiguration.TYPE_ATTRIBUTE);
                removeAttribute(ClientConfiguration.ATTRIBUTE);
            }
        }
        if (opts.isWriteStyleSheets())
            writeStyleSheets(writer);

        writer.write("<" + opts.getTagName());
        // Id
        if (id != null) {
            writer.write((" id=\"" + HtmlEscaper.attribute(id)) + "\"");
        }
        // Classes
        List<String> allStyleClasses = getAllStyleClasses();
        if ((allStyleClasses != null) && (!allStyleClasses.isEmpty())) {
            writer.write(" class=\"");
            writer.write(HtmlEscaper.attribute(String.join(" ", allStyleClasses)));
            writer.write("\"");
        }
        // Inline style
        if (inlineStyle != null) {
            String cssText = inlineStyle.getCssText();
            if ((cssText != null) && (!cssText.isEmpty())) {
                writer.write(" style=\"");
                writer.write(HtmlEscaper.attribute(cssText));
                writer.write("\"");
            }
        }
        // Attributes
        if (attributes != null) {
            boolean navigation = LinkUrlResolverState.isNavigation(getComponent());
            attributes.entrySet().forEach(a -> {
                if (navigation && LinkUrlResolverState.ORIGINAL_HREF.equalsIgnoreCase(a.getKey()))
                    return;

                writer.write(" " + HtmlEscaper.attributeName(a.getKey()));
                Object value = a.getValue();
                if (value != null) {
                    if (navigation && "href".equalsIgnoreCase(a.getKey())) {
                        String raw = value.toString();
                        writer.write(("=\"" + HtmlEscaper.attribute(LinkUrlResolverState.resolve(((LinkUrlResolverState) (this)), raw))) + "\"");
                        writer.write((((" " + LinkUrlResolverState.ORIGINAL_HREF) + "=\"") + HtmlEscaper.attribute(raw)) + "\"");
                        return;
                    }
                    writer.write("=\"");
                    writer.write(HtmlEscaper.attribute(value.toString()));
                    writer.write("\"");
                }
            });
        }
        /* //Data
        if(data != null) {
        data.entrySet().forEach(d -> {
        writer.write(" data-"+d.getKey()+"=\"");
        String value = d.getValue();
        writer.write(value == null ? "null" : value);
        writer.write("\"");
        });
        }
         */
        // Tooltip
        if (tooltip != null) {
            writer.write((" title=\"" + HtmlEscaper.attribute(tooltip)) + "\"");
        }
        if (opts.isClose())
            writer.write(">");

    }

    private List<String> getAllStyleClasses() {
        List<String> allStyleClasses = null;
        if ((baseStyleClass != null) && (!baseStyleClass.isEmpty())) {
            if (allStyleClasses == null)
                allStyleClasses = new ArrayList<>();

            allStyleClasses.add(baseStyleClass);
        }
        if ((uniqueStyleClass != null) && (!uniqueStyleClass.isEmpty())) {
            if (allStyleClasses == null)
                allStyleClasses = new ArrayList<>();

            allStyleClasses.add(uniqueStyleClass);
        }
        if ((styleClasses != null) && (!styleClasses.isEmpty())) {
            if (allStyleClasses == null)
                allStyleClasses = new ArrayList<>();

            allStyleClasses.addAll(styleClasses);
        }
        return allStyleClasses;
    }

    // Combines every state (base style, each breakpoint, each interaction) of this component
    // into a single payload and writes at most one <style> element for it. Breakpoint content is
    // wrapped in a real CSS @media block instead of relying on the <style media="..."> attribute,
    // since one element can no longer carry a different media condition per state. Identical
    // payloads across components on the same page are deduplicated via
    // StyleDeduplicationRegistry so only the first occurrence emits markup; later identical
    // components simply reuse its class.
    private void writeStyleSheets(PrintWriter writer) {
        if (styles == null)
            return;

        Collection<StyleSheet> styleSheets = styles.getStyleSheets();
        if ((styleSheets == null) || styleSheets.isEmpty())
            return;

        List<StyleSheet> sortedStyleSheets = new ArrayList<>(styleSheets);
        sortedStyleSheets.sort(Comparator.comparing(s -> {
            String stateQuery = s.getStateQuery();
            String stateKey = s.getStateKey();
            return ((stateQuery != null ? stateQuery : "") + "|") + (stateKey != null ? stateKey : "");
        }));
        StringBuilder combined = new StringBuilder();
        sortedStyleSheets.forEach(s -> {
            String cssText = s.getCssText();
            if ((cssText == null) || cssText.isEmpty())
                return;

            String stateQuery = s.getStateQuery();
            if ((stateQuery != null) && (!stateQuery.isEmpty()))
                combined.append("@media ").append(stateQuery).append('{').append(cssText).append('}');
            else
                combined.append(cssText);

        });
        if (combined.length() == 0)
            return;

        String actualCss = combined.toString();
        // The generated content is identical across components except for each one's own random
        // unique style class embedded in its selectors, so normalize that out before hashing.
        String dedupKey = actualCss.replace(getUniqueStyleClass(), "&");
        String sharedStyleClass = StyleDeduplicationRegistry.lookup(dedupKey);
        if (sharedStyleClass != null) {
            uniqueStyleClass = sharedStyleClass;
            return;
        }
        StyleDeduplicationRegistry.register(dedupKey, getUniqueStyleClass());
        writer.write("<style");
        writer.write((" id=\"" + HtmlEscaper.attribute(getStyleSheetId())) + "\"");
        writer.write(">");
        writer.write(actualCss);
        writer.write("</style>");
    }

    @Override
    public S setAttribute(String attribute, String value) {
        HtmlEscaper.attributeName(attribute);
        if (attributes == null)
            attributes = new LinkedHashMap<>();

        attributes.put(svgAttributeName(attribute), value);
        return self();
    }

    @Override
    public S removeAttribute(String attribute) {
        if (attributes == null)
            return self();

        attributes.remove(svgAttributeLookupName(attribute));
        return self();
    }

    @Override
    public boolean hasAttribute(String attribute) {
        if (attributes == null)
            return false;

        return attributes.containsKey(svgAttributeLookupName(attribute));
    }

    @Override
    public String getAttribute(String attribute) {
        if (attributes == null)
            return null;

        return attributes.get(svgAttributeLookupName(attribute));
    }

    private String svgAttributeLookupName(String attribute) {
        return "svg".equalsIgnoreCase(tagName) && "viewBox".equalsIgnoreCase(attribute) ? "viewBox" : attribute;
    }

    private String svgAttributeName(String attribute) {
        return "svg".equalsIgnoreCase(tagName) && "viewBox".equalsIgnoreCase(attribute) ? "viewBox" : attribute.toLowerCase();
    }

    /* @Override
    public S setData(String data, String value) {
    if(this.data == null) this.data = new LinkedHashMap<>();
    this.data.put(data.toLowerCase(), value);
    return self();
    }

    @Override
    public boolean hasData(String data) {
    if(this.data == null) return false;
    return this.data.containsKey(data);
    }

    @Override
    public String getData(String data) {
    if(this.data == null) return null;
    return this.data.get(data);
    }
     */
    @Override
    public void log(Object obj) {
        System.out.println(obj);
    }

    @Override
    public S addOrRemoveStyleClass(String styleClass, boolean add) {
        if (this.styleClasses == null)
            this.styleClasses = new ArrayList<>();

        if (add) {
            if (!this.styleClasses.contains(styleClass))
                this.styleClasses.add(styleClass);

        } else
            this.styleClasses.removeIf(styleClass::equals);

        return self();
    }

    protected Boolean hydrate;

    protected String id;

    protected String tooltip;

    protected String baseStyleClass;

    protected Map<String, String> attributes;

    protected List<String> styleClasses;

    protected Style inlineStyle;

    protected List<String> storeInElementOptions;

    private static final Map<Class<?>, CoreComponentOptions> clientConfigurationDefaults = new java.util.concurrent.ConcurrentHashMap<>();

    protected DefaultWebBackendBaseComponent(O options) {
        super(options);
    }

    // Implementation
    // Implementation
    // Implementation
    public boolean onPreInitialize(O options) {
        styles.setStyleSheetFactory(WebBackendStyleSheet::new);
        return super.onPreInitialize(options);
    }

    // Implementation
    // Implementation
    // Implementation
    public void onInitialize(O options) {
        super.onInitialize(options);
        // Option values
        if (storeInElementOptions != null) {
            for (String opt : storeInElementOptions) {
                // Debug is synchronized by its setter and only emitted when enabled.
                if ("debug".equalsIgnoreCase(opt))
                    continue;

                Object value = options.getOptionValue(opt);
                if (value != null)
                    /* value == null ? "null" : */
                    setData(opt, value.toString());

            }
        }
    }

    public void onCreate(O options) {
        super.onCreate(options);
    }

    public void applyOptions(O options, OptionApplicator applicator, Collection<State> states) {
        super.applyOptions(options, applicator, states);
        WebBackendBaseComponentPart component = ((WebBackendBaseComponentPart) (options.getComponent()));
        if (component == null)
            System.out.println("component is null");

        // Apply options for default state
        applicator.add(options.getHydrateOption(), component::setHydrate);
    }

    public void onInitializeComponentType(RootComponent rootComponent) {
        if (isRehydrated() || ((WebRootComponent) (rootComponent)).isComponentTypeRegistered(getComponent().getClass()))
            return;

        super.onInitializeComponentType(rootComponent);
        onInitializeCommonStyle(((WebRootComponent) (rootComponent)).getCommonStyles());
    }

    public void onInitializeCommonStyle(StyleBuilder commonStyles) {
        super.onInitializeCommonStyle(commonStyles);
    }

    @Override
    public WebBackendComponentFactory getComponentFactory() {
        return ((WebBackendComponentFactory) (super.getComponentFactory()));
    }

    @Override
    public boolean isHydrate() {
        return Boolean.TRUE.equals(hydrate);
    }

    @Override
    public S setHydrate(Boolean hydrate) {
        this.hydrate = hydrate;
        return self();
    }

    @Override
    public String getId() {
        return id;
    }

    @Override
    public S setId(String id) {
        this.id = id;
        return self();
    }

    @Override
    public String getTooltip() {
        return tooltip;
    }

    @Override
    public S setTooltip(String tooltip) {
        this.tooltip = tooltip;
        return self();
    }

    @Override
    public String getBaseStyleClass() {
        return baseStyleClass;
    }

    @Override
    public S setBaseStyleClass(String baseStyleClass) {
        this.baseStyleClass = baseStyleClass;
        return self();
    }

    @Override
    public Map<String, String> getAttributes() {
        return attributes;
    }

    // Implementation
    @Override
    public S setAttributes(Map<String, String> attributes) {
        this.attributes = (attributes == null) ? null : new LinkedHashMap<>(attributes);
        return self();
    }

    @Override
    public List<String> getStyleClasses() {
        return styleClasses;
    }

    @Override
    public S setStyleClasses(List<String> styleClasses) {
        // Create copy of
        this.styleClasses = new ArrayList<String>(styleClasses);
        return self();
    }

    @Override
    public S addStyleClass(String styleClass) {
        if (this.styleClasses == null) {
            setStyleClasses(new ArrayList<String>());
        }
        this.styleClasses.add(styleClass);
        return self();
    }

    @Override
    public S setStyleClass(String styleClass) {
        setStyleClasses(new ArrayList<String>(Arrays.asList(styleClass)));
        return self();
    }

    @Override
    public S setStyleClasses(String... styleClasses) {
        setStyleClasses(new ArrayList<String>(Arrays.asList(styleClasses)));
        return self();
    }

    // Implementation
    @Override
    public S removeStyleClass(String styleClass) {
        if (this.styleClasses == null)
            this.styleClasses = new ArrayList<>();

        this.styleClasses.removeIf(styleClass::equals);
        return self();
    }

    @Override
    public S clearStyleClasses() {
        this.styleClasses.clear();
        return self();
    }

    // Implementation
    @Override
    public boolean hasStyleClass(String styleClass) {
        return (this.styleClasses != null) && this.styleClasses.contains(styleClass);
    }

    @Override
    public S setStyleAllStates(Style style) {
        setStyle(ScreenSizeValues.of(style, style));
        setStyle(style);
        return self();
    }

    @Override
    public Style getInlineStyle() {
        return inlineStyle;
    }

    @Override
    public S setInlineStyle(Style inlineStyle) {
        this.inlineStyle = inlineStyle;
        return self();
    }

    @Override
    public List<String> getStoreInElementOptions() {
        return storeInElementOptions;
    }

    @Override
    public S setStoreInElementOptions(List<String> storeInElementOptions) {
        // Create copy of
        this.storeInElementOptions = new ArrayList<String>(storeInElementOptions);
        return self();
    }

    @Override
    public S addStoreInElementOptions(String storeInElementOptions) {
        if (this.storeInElementOptions == null) {
            setStoreInElementOptions(new ArrayList<String>());
        }
        this.storeInElementOptions.add(storeInElementOptions);
        return self();
    }

    @Override
    public S setStoreInElementOptions(String storeInElementOptions) {
        setStoreInElementOptions(new ArrayList<String>(Arrays.asList(storeInElementOptions)));
        return self();
    }

    @Override
    public S removeStoreInElementOptions(String storeInElementOptions) {
        this.storeInElementOptions.remove(storeInElementOptions);
        return self();
    }

    @Override
    public boolean hasStoreInElementOptions(String storeInElementOptions) {
        return this.storeInElementOptions.contains(storeInElementOptions);
    }

    @Override
    public S setMarginAllStates(Object margin) {
        setMargin(ScreenSizeValues.of(margin, margin));
        setMargin(margin);
        return self();
    }

    @Override
    public S setMarginTopAllStates(Object marginTop) {
        setMarginTop(ScreenSizeValues.of(marginTop, marginTop));
        setMarginTop(marginTop);
        return self();
    }

    @Override
    public S setMarginRightAllStates(Object marginRight) {
        setMarginRight(ScreenSizeValues.of(marginRight, marginRight));
        setMarginRight(marginRight);
        return self();
    }

    @Override
    public S setMarginBottomAllStates(Object marginBottom) {
        setMarginBottom(ScreenSizeValues.of(marginBottom, marginBottom));
        setMarginBottom(marginBottom);
        return self();
    }

    @Override
    public S setMarginLeftAllStates(Object marginLeft) {
        setMarginLeft(ScreenSizeValues.of(marginLeft, marginLeft));
        setMarginLeft(marginLeft);
        return self();
    }

    @Override
    public S setWidthAllStates(Object width) {
        setWidth(ScreenSizeValues.of(width, width));
        setWidth(width);
        return self();
    }

    @Override
    public S setMinWidthAllStates(Object minWidth) {
        setMinWidth(ScreenSizeValues.of(minWidth, minWidth));
        setMinWidth(minWidth);
        return self();
    }

    @Override
    public S setMaxWidthAllStates(Object maxWidth) {
        setMaxWidth(ScreenSizeValues.of(maxWidth, maxWidth));
        setMaxWidth(maxWidth);
        return self();
    }

    @Override
    public S setHeightAllStates(Object height) {
        setHeight(ScreenSizeValues.of(height, height));
        setHeight(height);
        return self();
    }

    @Override
    public S setMinHeightAllStates(Object minHeight) {
        setMinHeight(ScreenSizeValues.of(minHeight, minHeight));
        setMinHeight(minHeight);
        return self();
    }

    @Override
    public S setMaxHeightAllStates(Object maxHeight) {
        setMaxHeight(ScreenSizeValues.of(maxHeight, maxHeight));
        setMaxHeight(maxHeight);
        return self();
    }

    @Override
    public S setVisibleAllStates(Boolean visible) {
        setVisible(ScreenSizeValues.of(visible, visible));
        setVisible(visible);
        return self();
    }

    // Implementation
    public void writeTo(PrintWriter writer) {
        writeStartTag(writer);
        writeEndTag(writer);
    }

    // Implementation
    public void writeStartTag(PrintWriter writer) {
        writeStartTag(writer, true);
    }

    // Implementation
    public void writeStartTag(PrintWriter writer, String tagName, boolean close) {
        writeStartTag(writer, new HtmlWriterOptions.HtmlWriterStartTagOptions().setTagName(tagName).setClose(close));
    }

    // Implementation
    public void writeStartTag(PrintWriter writer, boolean close) {
        writeStartTag(writer, tagName, close);
    }

    // Implementation
    public void writeEndTag(PrintWriter writer) {
        writeEndTag(writer, tagName);
    }

    // Implementation
    public void writeEndTag(PrintWriter writer, String tagName) {
        writer.write(String.format("</%s>", tagName));
    }

    public String getClientConfigurationType() {
        return "BaseComponent";
    }

    public boolean isClientHydrationRequired() {
        return false;
    }

    public void synchronizeClientAttributes() {
    }

    public Map<String, Object> getClientConfiguration() {
        dev.reuise.core.CoreComponentOptions defaults = clientConfigurationDefaults.computeIfAbsent(getComponentFactory().getClass(), ignored -> getComponentFactory().createBaseComponentOptions());
        java.util.Map<String, Object> values = new java.util.LinkedHashMap<>();
        java.util.List<java.util.Map<String, Object>> states = new java.util.ArrayList<>(); java.util.Set<dev.reuise.core.State> hydrationStates = new java.util.LinkedHashSet<>(getStyleStates()); hydrationStates.addAll(((dev.reuise.core.option.OptionStateTracker) this).getRecordedOptionStates()); for (dev.reuise.core.State state : hydrationStates) { if (state == null) continue; java.util.Map<String, Object> stateValues = new java.util.LinkedHashMap<>(); if (!stateValues.isEmpty()) states.add(dev.reuise.web.core.hydration.ClientConfiguration.state(state, stateValues)); };
        return dev.reuise.web.core.hydration.ClientConfiguration.compact(values, states);
    }
}
