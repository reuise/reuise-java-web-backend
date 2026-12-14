package dev.reuise.web.backend.document;
import dev.reuise.core.ComponentPart;
import dev.reuise.core.ComponentType;
import dev.reuise.core.CoreComponent;
import dev.reuise.core.CoreComponentOptions;
import dev.reuise.core.HtmlEscaper;
import dev.reuise.core.Interaction;
import dev.reuise.core.RootComponent;
import dev.reuise.core.State;
import dev.reuise.core.TextDirection;
import dev.reuise.core.option.OptionApplicator;
import dev.reuise.core.parentcomponent.CoreParentComponentOptions;
import dev.reuise.core.theme.Theme;
import dev.reuise.web.backend.WebBackendComponentFactory;
import dev.reuise.web.backend.WebBackendComponentType;
import dev.reuise.web.backend.basecomponent.WebBackendBaseComponentPart;
import dev.reuise.web.backend.config.ReuiseWebBackendConfig;
import dev.reuise.web.backend.parentcomponent.WebBackendParentComponentPart;
import dev.reuise.web.backend.style.StyleDeduplicationRegistry;
import dev.reuise.web.backend.style.WebBackendStyleSheet;
import dev.reuise.web.core.WebRootComponent;
import dev.reuise.web.core.document.DefaultWebDocumentPart;
import dev.reuise.web.core.document.DocumentIcon;
import dev.reuise.web.core.document.ExternalResource;
import dev.reuise.web.core.document.ExternalScript;
import dev.reuise.web.core.document.ExternalStyleSheet;
import dev.reuise.web.core.document.HydrationJson;
import dev.reuise.web.core.document.ImportMap;
import dev.reuise.web.core.document.Metadata;
import dev.reuise.web.core.document.SectionScrollStyles;
import dev.reuise.web.core.document.StructuredData;
import dev.reuise.web.core.document.StructuredDataType;
import dev.reuise.web.core.hydration.ClientConfigurationSource;
import dev.reuise.web.core.style.CssValues;
import dev.reuise.webstyles.Style;
import dev.reuise.webstyles.StyleBuilder;
import dev.reuise.webstyles.StyleSheet;
import dev.reuise.webstyles.StyleSheetFactory;
import java.io.PrintWriter;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;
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
public abstract class DefaultWebBackendDocument<S extends DefaultWebBackendDocument<S, O>, O extends WebBackendDocumentOptions> extends DefaultWebDocumentPart<S, O> implements ClientConfigurationSource , WebBackendComponentType<S, O> , WebBackendDocument {
    private final List<Map.Entry<String, String>> alternateLanguageLinks = new ArrayList<>();

    private boolean sectionScrollStylesAdded;

    /**
     * Pure CSS, so section links scroll correctly before (or without) hydration.
     */
    private void initializeSectionScrollStyles() {
        if (!isSmoothSectionScroll())
            return;

        if (!sectionScrollStylesAdded) {
            sectionScrollStylesAdded = true;
            SectionScrollStyles.initialize(commonStyles);
        }
        if (sectionScrollOffset != null)
            CssValues.set(commonStyles.addRule("html[data-sectionscrolloffset]"), "--reuise-section-scroll-offset", sectionScrollOffset);

    }

    @Override
    public S addMetadata(String name, String value) {
        return addMetadata(new Metadata(name, value));
    }

    @Override
    public S addPreconnect(String url) {
        return addPreconnect(url, false);
    }

    @Override
    public S addPreconnect(String url, boolean crossOrigin) {
        return addPreconnect(new ExternalResource(url, crossOrigin));
    }

    @Override
    public S addDnsPrefetch(String url) {
        return addDnsPrefetch(new ExternalResource(url));
    }

    private String getStructuredDataTypes(List<StructuredDataType> types) {
        return types.stream().map(this::getStructuredDataType).collect(Collectors.joining(",", "[", "]"));
    }

    private String getStructuredDataType(StructuredDataType type) {
        String properties = getStructuredDataProperties(type);
        return (((("{\"@context\":" + jsonString(type.getContext())) + ",\"@type\":") + jsonString(type.getType())) + (properties.isEmpty() ? "" : "," + properties)) + "}";
    }

    private String getStructuredDataProperties(StructuredDataType type) {
        List<String> properties = new ArrayList<>();
        Map<String, Object> jsonProperties = type.getJsonProperties();
        type.getProperties().entrySet().stream().filter(entry -> !jsonProperties.containsKey(entry.getKey())).map(this::getStructuredDataProperty).forEach(properties::add);
        jsonProperties.forEach((key, value) -> properties.add((jsonString(key) + ":") + HydrationJson.encode(value)));
        return String.join(",", properties);
    }

    private String getStructuredDataProperty(Map.Entry<String, String> e) {
        return (jsonString(e.getKey()) + ":") + jsonString(e.getValue());
    }

    private String jsonString(String value) {
        if (value == null)
            return "null";

        StringBuilder json = new StringBuilder("\"");
        for (int i = 0; i < value.length(); i++) {
            char c = value.charAt(i);
            if ((c == '"') || (c == '\\'))
                json.append('\\').append(c);
            else if (c < 32) {
                String hex = Integer.toHexString(c);
                json.append("\\u");
                for (int padding = hex.length(); padding < 4; padding++)
                    json.append('0');

                json.append(hex);
            } else
                json.append(c);

        }
        return scriptData(json.append('"').toString());
    }

    private String scriptData(String json) {
        return json.replace("<", "\\u003c").replace(">", "\\u003e").replace("&", "\\u0026").replace("?", "\\u2028").replace("?", "\\u2029");
    }

    @Override
    public String getUrlParameter(String urlParameter) {
        return null;
    }

    @Override
    public Map<String, String> getUrlParameters() {
        return null;
    }

    protected final WebBackendParentComponentPart parentComponentPart;

    protected final WebBackendBaseComponentPart baseComponentPart;

    protected String frontendScript;

    protected String viewport;

    protected String canonicalUrl;

    protected List<ExternalStyleSheet> externalStyleSheet;

    protected List<ExternalScript> externalScript;

    protected List<ExternalResource> preconnect;

    protected List<ExternalResource> dnsPrefetch;

    protected List<Metadata> metadata;

    protected List<ImportMap> importMap;

    protected List<String> script;

    protected String manifest;

    protected List<DocumentIcon> icon;

    protected StructuredData structuredData;

    protected String title;

    protected String viewId;

    protected String description;

    protected List<String> keywords;

    protected String themeColor;

    protected Boolean smoothSectionScroll;

    protected String sectionScrollOffset;

    protected String language;

    protected TextDirection textDirection;

    protected String path;

    protected String url;

    protected String charset;

    protected List<StyleSheet> styleSheet;

    protected Map<String, Object> model;

    private static final Map<Class<?>, CoreComponentOptions> clientConfigurationDefaults = new java.util.concurrent.ConcurrentHashMap<>();

    protected DefaultWebBackendDocument(O options) {
        super(options);
        if (options.getComponent() == null)
            options.setComponent(self());

        parentComponentPart = options.getComponentFactory().createParentComponent(((CoreParentComponentOptions) (options.getParentComponentPart())));
        baseComponentPart = parentComponentPart.getBaseComponentPart();
        addPart(ComponentPart.Type.BASE, parentComponentPart);
        commonStyles.setStyleSheetFactory(WebBackendStyleSheet::new);
    }

    public WebBackendParentComponentPart getParentComponentPart() {
        return parentComponentPart;
    }

    @Override
    public RootComponent getRootComponent() {
        return parentComponentPart.getRootComponent();
    }

    @Override
    public void setRootComponent(RootComponent rootComponent) {
        super.setRootComponent(rootComponent);
        this.parentComponentPart.setRootComponent(rootComponent);
        if (body != null)
            body.setRootComponent(rootComponent);

    }

    @Override
    public Theme getTheme() {
        return parentComponentPart.getTheme();
    }

    @Override
    public S setTheme(Theme theme) {
        super.setTheme(theme);
        if (body != null)
            body.setTheme(theme);

        this.parentComponentPart.setTheme(theme);
        return self();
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
        parentComponentPart.writeStartTag(writer);
    }

    public void writeStartTag(PrintWriter writer, String tagName, boolean close) {
        parentComponentPart.writeStartTag(writer, tagName, close);
    }

    public void writeStartTag(PrintWriter writer, boolean close) {
        parentComponentPart.writeStartTag(writer, close);
    }

    public void writeEndTag(PrintWriter writer) {
        parentComponentPart.writeEndTag(writer);
    }

    public void writeEndTag(PrintWriter writer, String tagName) {
        parentComponentPart.writeEndTag(writer, tagName);
    }

    public boolean isRehydrated() {
        if (parentComponentPart == null)
            return false;

        return parentComponentPart.isRehydrated();
    }

    public Style getComputedStyle() {
        return parentComponentPart.getComputedStyle();
    }

    public S addOrRemoveStyleClass(String styleClass, boolean add) {
        parentComponentPart.addOrRemoveStyleClass(styleClass, add);
        return self();
    }

    public boolean hasStyleClass(String styleClass) {
        return parentComponentPart.hasStyleClass(styleClass);
    }

    public S removeStyleClass(String styleClass) {
        parentComponentPart.removeStyleClass(styleClass);
        return self();
    }

    public S setAttribute(String attribute, String value) {
        parentComponentPart.setAttribute(attribute, value);
        return self();
    }

    public S setAttribute(String attribute) {
        parentComponentPart.setAttribute(attribute);
        return self();
    }

    public S removeAttribute(String attribute) {
        parentComponentPart.removeAttribute(attribute);
        return self();
    }

    public String getAttribute(String attribute) {
        return parentComponentPart.getAttribute(attribute);
    }

    public boolean hasAttribute(String attribute) {
        return parentComponentPart.hasAttribute(attribute);
    }

    public S setData(String data, String value) {
        parentComponentPart.setData(data, value);
        return self();
    }

    public String getData(String data) {
        return parentComponentPart.getData(data);
    }

    public boolean hasData(String data) {
        return parentComponentPart.hasData(data);
    }

    public S setAria(String attribute, String value) {
        parentComponentPart.setAria(attribute, value);
        return self();
    }

    public String getAria(String attribute) {
        return parentComponentPart.getAria(attribute);
    }

    public boolean hasAria(String attribute) {
        return parentComponentPart.hasAria(attribute);
    }

    public String getUniqueId() {
        return parentComponentPart.getUniqueId();
    }

    public String getUniqueStyleClass() {
        return parentComponentPart.getUniqueStyleClass();
    }

    public String getStyleSheetId() {
        return parentComponentPart.getStyleSheetId();
    }

    public String getStyleSheetId(State state) {
        return parentComponentPart.getStyleSheetId(state);
    }

    public Set<State> getStyleStates() {
        return parentComponentPart.getStyleStates();
    }

    public void setStyleSheetFactory(StyleSheetFactory styleSheetFactory) {
        parentComponentPart.setStyleSheetFactory(styleSheetFactory);
    }

    public Style getStyle(State state, Interaction interaction) {
        return parentComponentPart.getStyle(state, interaction);
    }

    public Style getStyle(Interaction interaction) {
        return parentComponentPart.getStyle(interaction);
    }

    public boolean hasWrapper() {
        return parentComponentPart.hasWrapper();
    }

    public boolean isInitialized() {
        return parentComponentPart.isInitialized();
    }

    public void log(Object obj) {
        parentComponentPart.log(obj);
    }

    public void removeFromParent() {
        parentComponentPart.removeFromParent();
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
    public WebBackendDocument getComponent() {
        return ((WebBackendDocument) (baseComponentPart.getComponent()));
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
        WebBackendDocumentPart component = ((WebBackendDocumentPart) (options.getComponent()));
        if (component == null)
            System.out.println("component is null");

        // Apply options for default state
        applicator.add(options.getFrontendScriptOption(), component::setFrontendScript);
        applicator.add(options.getViewportOption(), component::setViewport);
        applicator.add(options.getCanonicalUrlOption(), component::setCanonicalUrl);
        applicator.add(options.getExternalStyleSheetOption(), component::setExternalStyleSheet);
        applicator.add(options.getExternalScriptOption(), component::setExternalScript);
        applicator.add(options.getPreconnectOption(), component::setPreconnect);
        applicator.add(options.getDnsPrefetchOption(), component::setDnsPrefetch);
        applicator.add(options.getMetadataOption(), component::setMetadata);
        applicator.add(options.getImportMapOption(), component::setImportMap);
        applicator.add(options.getScriptOption(), component::setScript);
        applicator.add(options.getManifestOption(), component::setManifest);
        applicator.add(options.getIconOption(), component::setIcon);
        applicator.add(options.getStructuredDataOption(), component::setStructuredData);
    }

    public void onInitializeComponentType(RootComponent rootComponent) {
        if (isRehydrated() || ((WebRootComponent) (rootComponent)).isComponentTypeRegistered(getComponent().getClass()))
            return;

        super.onInitializeComponentType(rootComponent);
        parentComponentPart.onInitializeComponentType(rootComponent);
        onInitializeCommonStyle(((WebRootComponent) (rootComponent)).getCommonStyles());
    }

    @Override
    public WebBackendDocumentBody getBody() {
        return ((WebBackendDocumentBody) (super.getBody()));
    }

    public void onInitializeCommonStyle(StyleBuilder commonStyles) {
        super.onInitializeCommonStyle(commonStyles);
    }

    @Override
    public String getFrontendScript() {
        return frontendScript;
    }

    @Override
    public S setFrontendScript(String frontendScript) {
        this.frontendScript = frontendScript;
        return self();
    }

    @Override
    public String getViewport() {
        return viewport;
    }

    @Override
    public S setViewport(String viewport) {
        this.viewport = viewport;
        return self();
    }

    @Override
    public String getCanonicalUrl() {
        return canonicalUrl;
    }

    @Override
    public S setCanonicalUrl(String canonicalUrl) {
        this.canonicalUrl = canonicalUrl;
        return self();
    }

    @Override
    public List<ExternalStyleSheet> getExternalStyleSheet() {
        return externalStyleSheet;
    }

    @Override
    public S setExternalStyleSheet(List<ExternalStyleSheet> externalStyleSheet) {
        // Create copy of
        this.externalStyleSheet = new ArrayList<ExternalStyleSheet>(externalStyleSheet);
        return self();
    }

    @Override
    public S addExternalStyleSheet(ExternalStyleSheet externalStyleSheet) {
        if (this.externalStyleSheet == null) {
            setExternalStyleSheet(new ArrayList<ExternalStyleSheet>());
        }
        this.externalStyleSheet.add(externalStyleSheet);
        return self();
    }

    @Override
    public S setExternalStyleSheet(ExternalStyleSheet externalStyleSheet) {
        setExternalStyleSheet(new ArrayList<ExternalStyleSheet>(Arrays.asList(externalStyleSheet)));
        return self();
    }

    @Override
    public S removeExternalStyleSheet(ExternalStyleSheet externalStyleSheet) {
        this.externalStyleSheet.remove(externalStyleSheet);
        return self();
    }

    @Override
    public S clearExternalStyleSheet() {
        this.externalStyleSheet.clear();
        return self();
    }

    @Override
    public List<ExternalScript> getExternalScript() {
        return externalScript;
    }

    @Override
    public S setExternalScript(List<ExternalScript> externalScript) {
        // Create copy of
        this.externalScript = new ArrayList<ExternalScript>(externalScript);
        return self();
    }

    @Override
    public S addExternalScript(ExternalScript externalScript) {
        if (this.externalScript == null) {
            setExternalScript(new ArrayList<ExternalScript>());
        }
        this.externalScript.add(externalScript);
        return self();
    }

    @Override
    public S setExternalScript(ExternalScript externalScript) {
        setExternalScript(new ArrayList<ExternalScript>(Arrays.asList(externalScript)));
        return self();
    }

    @Override
    public S removeExternalScript(ExternalScript externalScript) {
        this.externalScript.remove(externalScript);
        return self();
    }

    @Override
    public S clearExternalScript() {
        this.externalScript.clear();
        return self();
    }

    @Override
    public List<ExternalResource> getPreconnect() {
        return preconnect;
    }

    @Override
    public S setPreconnect(List<ExternalResource> preconnect) {
        // Create copy of
        this.preconnect = new ArrayList<ExternalResource>(preconnect);
        return self();
    }

    @Override
    public S addPreconnect(ExternalResource preconnect) {
        if (this.preconnect == null) {
            setPreconnect(new ArrayList<ExternalResource>());
        }
        this.preconnect.add(preconnect);
        return self();
    }

    @Override
    public S removePreconnect(ExternalResource preconnect) {
        this.preconnect.remove(preconnect);
        return self();
    }

    @Override
    public S clearPreconnect() {
        this.preconnect.clear();
        return self();
    }

    @Override
    public List<ExternalResource> getDnsPrefetch() {
        return dnsPrefetch;
    }

    @Override
    public S setDnsPrefetch(List<ExternalResource> dnsPrefetch) {
        // Create copy of
        this.dnsPrefetch = new ArrayList<ExternalResource>(dnsPrefetch);
        return self();
    }

    @Override
    public S addDnsPrefetch(ExternalResource dnsPrefetch) {
        if (this.dnsPrefetch == null) {
            setDnsPrefetch(new ArrayList<ExternalResource>());
        }
        this.dnsPrefetch.add(dnsPrefetch);
        return self();
    }

    @Override
    public S removeDnsPrefetch(ExternalResource dnsPrefetch) {
        this.dnsPrefetch.remove(dnsPrefetch);
        return self();
    }

    @Override
    public S clearDnsPrefetch() {
        this.dnsPrefetch.clear();
        return self();
    }

    @Override
    public List<Metadata> getMetadata() {
        return metadata;
    }

    @Override
    public S setMetadata(List<Metadata> metadata) {
        // Create copy of
        this.metadata = new ArrayList<Metadata>(metadata);
        return self();
    }

    @Override
    public S addMetadata(Metadata metadata) {
        if (this.metadata == null) {
            setMetadata(new ArrayList<Metadata>());
        }
        this.metadata.add(metadata);
        return self();
    }

    @Override
    public S removeMetadata(Metadata metadata) {
        this.metadata.remove(metadata);
        return self();
    }

    @Override
    public S clearMetadata() {
        this.metadata.clear();
        return self();
    }

    @Override
    public boolean hasMetadata(Metadata metadata) {
        return this.metadata.contains(metadata);
    }

    @Override
    public List<ImportMap> getImportMap() {
        return importMap;
    }

    @Override
    public S setImportMap(List<ImportMap> importMap) {
        // Create copy of
        this.importMap = new ArrayList<ImportMap>(importMap);
        return self();
    }

    @Override
    public S addImportMap(ImportMap importMap) {
        if (this.importMap == null) {
            setImportMap(new ArrayList<ImportMap>());
        }
        this.importMap.add(importMap);
        return self();
    }

    @Override
    public S setImportMap(ImportMap importMap) {
        setImportMap(new ArrayList<ImportMap>(Arrays.asList(importMap)));
        return self();
    }

    @Override
    public S removeImportMap(ImportMap importMap) {
        this.importMap.remove(importMap);
        return self();
    }

    @Override
    public S clearImportMap() {
        this.importMap.clear();
        return self();
    }

    @Override
    public List<String> getScript() {
        return script;
    }

    @Override
    public S setScript(List<String> script) {
        // Create copy of
        this.script = new ArrayList<String>(script);
        return self();
    }

    @Override
    public S addScript(String script) {
        if (this.script == null) {
            setScript(new ArrayList<String>());
        }
        this.script.add(script);
        return self();
    }

    @Override
    public S setScript(String script) {
        setScript(new ArrayList<String>(Arrays.asList(script)));
        return self();
    }

    @Override
    public S removeScript(String script) {
        this.script.remove(script);
        return self();
    }

    @Override
    public S clearScript() {
        this.script.clear();
        return self();
    }

    @Override
    public String getManifest() {
        return manifest;
    }

    @Override
    public S setManifest(String manifest) {
        this.manifest = manifest;
        return self();
    }

    @Override
    public List<DocumentIcon> getIcon() {
        return icon;
    }

    @Override
    public S setIcon(List<DocumentIcon> icon) {
        // Create copy of
        this.icon = new ArrayList<DocumentIcon>(icon);
        return self();
    }

    @Override
    public S addIcon(DocumentIcon icon) {
        if (this.icon == null) {
            setIcon(new ArrayList<DocumentIcon>());
        }
        this.icon.add(icon);
        return self();
    }

    @Override
    public S setIcon(DocumentIcon icon) {
        setIcon(new ArrayList<DocumentIcon>(Arrays.asList(icon)));
        return self();
    }

    @Override
    public S removeIcon(DocumentIcon icon) {
        this.icon.remove(icon);
        return self();
    }

    @Override
    public S clearIcon() {
        this.icon.clear();
        return self();
    }

    @Override
    public StructuredData getStructuredData() {
        return structuredData;
    }

    @Override
    public S setStructuredData(StructuredData structuredData) {
        this.structuredData = structuredData;
        return self();
    }

    @Override
    public String getTitle() {
        return title;
    }

    @Override
    public S setTitle(String title) {
        this.title = title;
        return self();
    }

    @Override
    public String getViewId() {
        return viewId;
    }

    // Implementation
    @Override
    public S setViewId(String viewId) {
        this.viewId = viewId;
        this.body.setData("viewid", viewId);
        this.body.addStyleClass(viewId);
        return self();
    }

    @Override
    public String getDescription() {
        return description;
    }

    @Override
    public S setDescription(String description) {
        this.description = description;
        return self();
    }

    @Override
    public List<String> getKeywords() {
        return keywords;
    }

    @Override
    public S setKeywords(List<String> keywords) {
        // Create copy of
        this.keywords = new ArrayList<String>(keywords);
        return self();
    }

    @Override
    public S addKeyword(String keyword) {
        if (this.keywords == null) {
            setKeywords(new ArrayList<String>());
        }
        this.keywords.add(keyword);
        return self();
    }

    @Override
    public S removeKeyword(String keyword) {
        this.keywords.remove(keyword);
        return self();
    }

    @Override
    public S clearKeywords() {
        this.keywords.clear();
        return self();
    }

    @Override
    public boolean hasKeyword(String keyword) {
        return this.keywords.contains(keyword);
    }

    @Override
    public String getThemeColor() {
        return themeColor;
    }

    @Override
    public S setThemeColor(String themeColor) {
        this.themeColor = themeColor;
        return self();
    }

    @Override
    public boolean isSmoothSectionScroll() {
        return Boolean.TRUE.equals(smoothSectionScroll);
    }

    // Implementation
    @Override
    public S setSmoothSectionScroll(Boolean smoothSectionScroll) {
        this.smoothSectionScroll = Boolean.TRUE.equals(smoothSectionScroll);
        if (this.smoothSectionScroll)
            setAttribute("data-smoothsectionscroll", "true");
        else
            removeAttribute("data-smoothsectionscroll");

        return self();
    }

    @Override
    public String getSectionScrollOffset() {
        return sectionScrollOffset;
    }

    // Implementation
    @Override
    public S setSectionScrollOffset(String sectionScrollOffset) {
        this.sectionScrollOffset = CssValues.requireSafe(sectionScrollOffset, "SectionScrollOffset");
        if (this.sectionScrollOffset == null)
            removeAttribute("data-sectionscrolloffset");
        else
            setAttribute("data-sectionscrolloffset", this.sectionScrollOffset);

        return self();
    }

    // Implementation
    @Override
    public String getLanguage() {
        String attributeValue = getAttribute("lang");
        return attributeValue == null ? language : attributeValue;
    }

    // Implementation
    @Override
    public S setLanguage(String language) {
        if (language == null)
            return self();

        setLocaleContext(getLocaleContext().withLanguageTag(language));
        this.language = getLocaleContext().getLanguageTag();
        return self();
    }

    // Implementation
    @Override
    public TextDirection getTextDirection() {
        String attributeValue = getAttribute("dir");
        if ("ltr".equals(attributeValue))
            return TextDirection.LTR;

        if ("rtl".equals(attributeValue))
            return TextDirection.RTL;

        if ("auto".equals(attributeValue))
            return TextDirection.AUTO;

        return null;
    }

    // Implementation
    @Override
    public S setTextDirection(TextDirection textDirection) {
        setLocaleContext(getLocaleContext().withTextDirection(textDirection));
        return self();
    }

    @Override
    public String getPath() {
        return path;
    }

    @Override
    public S setPath(String path) {
        this.path = path;
        return self();
    }

    @Override
    public String getUrl() {
        return url;
    }

    @Override
    public S setUrl(String url) {
        this.url = url;
        return self();
    }

    @Override
    public String getCharset() {
        return charset;
    }

    @Override
    public S setCharset(String charset) {
        this.charset = charset;
        return self();
    }

    @Override
    public List<StyleSheet> getStyleSheet() {
        return styleSheet;
    }

    @Override
    public S setStyleSheet(List<StyleSheet> styleSheet) {
        // Create copy of
        this.styleSheet = new ArrayList<StyleSheet>(styleSheet);
        return self();
    }

    @Override
    public S addStyleSheet(StyleSheet styleSheet) {
        if (this.styleSheet == null) {
            setStyleSheet(new ArrayList<StyleSheet>());
        }
        this.styleSheet.add(styleSheet);
        return self();
    }

    @Override
    public S setStyleSheet(StyleSheet styleSheet) {
        setStyleSheet(new ArrayList<StyleSheet>(Arrays.asList(styleSheet)));
        return self();
    }

    @Override
    public S removeStyleSheet(StyleSheet styleSheet) {
        this.styleSheet.remove(styleSheet);
        return self();
    }

    @Override
    public Map<String, Object> getModel() {
        return model;
    }

    @Override
    public S setModel(Map<String, Object> model) {
        this.model = model;
        return self();
    }

    // Implementation
    public String serializeModel(Map<String, Object> model) {
        DocumentModelSerializer documentModelSerializer = ReuiseWebBackendConfig.getInstance().getDocumentModelSerializer();
        if (documentModelSerializer != null)
            return documentModelSerializer.serialize(model);

        return null;
    }

    // Implementation
    public S addAlternateLanguageLink(String languageTag, String url) {
        if ((languageTag == null) || languageTag.isBlank())
            throw new IllegalArgumentException("Language tag must not be blank");

        if ((url == null) || url.isBlank())
            throw new IllegalArgumentException("Alternate-language URL must not be blank");

        alternateLanguageLinks.add(new AbstractMap.SimpleImmutableEntry<>(languageTag, url));
        return self();
    }

    // Implementation
    @Override
    public void writeTo(PrintWriter writer) {
        String managedStructuredData = ((structuredData != null) && structuredData.isManaged()) ? structuredData.toJson() : null;
        if (metadata != null) {
            Metadata.validateManaged(metadata);
            for (Metadata item : metadata) {
                if ((!item.isManaged()) || item.isProperty())
                    continue;

                String name = item.getName();
                if (((("description".equalsIgnoreCase(name) && (description != null)) || (("keywords".equalsIgnoreCase(name) && (keywords != null)) && (!keywords.isEmpty()))) || ("theme-color".equalsIgnoreCase(name) && (themeColor != null))) || ("viewport".equalsIgnoreCase(name) && (viewport != null)))
                    throw new IllegalArgumentException("Managed metadata conflicts with document option: " + name);

            }
        }
        // Scope component style deduplication to this single document render, so identical
        // components on this page can share one <style> element without leaking state across
        // unrelated requests.
        StyleDeduplicationRegistry.reset();
        writer.write(("<!DOCTYPE html><html lang=\"" + HtmlEscaper.attribute(getLanguage())) + "\"");
        String textDirection = getAttribute("dir");
        if (textDirection != null)
            writer.write((" dir=\"" + HtmlEscaper.attribute(textDirection)) + "\"");

        String localeSnapshot = getAttribute("data-reuise-locale");
        if (localeSnapshot != null)
            writer.write((" data-reuise-locale=\"" + HtmlEscaper.attribute(localeSnapshot)) + "\"");

        Map<String, String> attributes = getBaseComponentPart().getAttributes();
        if (attributes != null) {
            attributes.forEach((name, value) -> {
                HtmlEscaper.attributeName(name);
                if (("lang".equalsIgnoreCase(name) || "dir".equalsIgnoreCase(name)) || "data-reuise-locale".equalsIgnoreCase(name))
                    return;

                writer.write(" " + name);
                if (value != null)
                    writer.write(("=\"" + HtmlEscaper.attribute(value)) + "\"");

            });
        }
        writer.write(">");
        writer.write("<head>");
        if ((frontendScript != null) && (!frontendScript.isEmpty())) {
            writer.write(("<script type=\"text/javascript\" language=\"javascript\" src=\"" + HtmlEscaper.attribute(frontendScript)) + "\"></script>");
        }
        if ((preconnect != null) && (!preconnect.isEmpty())) {
            preconnect.stream().forEach(p -> {
                writer.write(("<link rel=\"preconnect\" href=\"" + HtmlEscaper.attribute(p.getUrl())) + "\"");
                if (p.isCrossOrigin())
                    writer.write(" crossorigin");

                writer.write(">");
            });
        }
        if ((dnsPrefetch != null) && (!dnsPrefetch.isEmpty())) {
            dnsPrefetch.stream().forEach(p -> {
                writer.write(("<link rel=\"dns-prefetch\" href=\"" + HtmlEscaper.attribute(p.getUrl())) + "\"");
                if (p.isCrossOrigin())
                    writer.write(" crossorigin");

                writer.write(">");
            });
        }
        if (charset != null)
            writer.write(("<meta charset=\"" + HtmlEscaper.attribute(charset)) + "\">");

        if (title != null)
            writer.write(("<title>" + HtmlEscaper.text(title)) + "</title>");

        if (description != null)
            writer.write(("<meta name=\"description\" content=\"" + HtmlEscaper.attribute(description)) + "\">");

        if ((keywords != null) && (!keywords.isEmpty()))
            writer.write(("<meta name=\"keywords\" content=\"" + HtmlEscaper.attribute(String.join(",", keywords))) + "\">");

        if (themeColor != null)
            writer.write(("<meta name=\"theme-color\" content=\"" + HtmlEscaper.attribute(themeColor)) + "\">");

        if (viewport != null)
            writer.write(("<meta name=\"viewport\" content=\"" + HtmlEscaper.attribute(viewport)) + "\">");

        if (metadata != null)
            metadata.forEach(m -> writer.write((((((((("<meta " + (m.isProperty() ? "property" : "name")) + "=\"") + HtmlEscaper.attribute(m.getName())) + "\" content=\"") + HtmlEscaper.attribute(m.getContent())) + "\"") + (m.isManaged() ? " data-reuise-metadata=\"owned\"" : "")) + (m.isManaged() && m.isRepeatable() ? " data-reuise-repeatable=\"true\"" : "")) + ">"));

        if (manifest != null)
            writer.write(("<link rel=\"manifest\" href=\"" + HtmlEscaper.attribute(manifest)) + "\">");

        if (canonicalUrl != null)
            writer.write(("<link rel=\"canonical\" href=\"" + HtmlEscaper.attribute(canonicalUrl)) + "\">");

        for (Map.Entry<String, String> link : alternateLanguageLinks)
            writer.write(((("<link rel=\"alternate\" hreflang=\"" + HtmlEscaper.attribute(link.getKey())) + "\" href=\"") + HtmlEscaper.attribute(link.getValue())) + "\">");

        if ((externalStyleSheet != null) && (!externalStyleSheet.isEmpty())) {
            externalStyleSheet.stream().forEach(s -> {
                writer.write(("<link href=\"" + HtmlEscaper.attribute(s.getUrl())) + "\"");
                if (s.isAsync())
                    writer.write(" rel=\"preload\" as=\"style\" onload=\"this.onload=null;this.rel='stylesheet'\"");
                else
                    writer.write(" rel=\"stylesheet\"");

                writer.write(">");
            });
        }
        initializeSectionScrollStyles();
        Collection<StyleSheet> commonStyleSheets = commonStyles.getStyleSheets();
        if (commonStyleSheets != null) {
            commonStyleSheets.stream().forEach(s -> {
                String stateKey = s.getStateKey();
                String stateQuery = s.getStateQuery();
                String cssText = s.getCssText();
                if ((cssText != null) && (!cssText.isEmpty())) {
                    writer.write("<style");
                    writer.write((" id=\"reuise-commonstyles" + ((stateKey != null) && (!stateKey.isEmpty()) ? "_" + HtmlEscaper.attribute(stateKey) : "")) + "\"");
                    if ((stateQuery != null) && (!stateQuery.isEmpty()))
                        writer.write((" media=\"" + HtmlEscaper.attribute(stateQuery)) + "\"");

                    writer.write(">");
                    writer.write(s.getCssText());
                    writer.write("</style>");
                }
            });
        }
        if ((externalScript != null) && (!externalScript.isEmpty())) {
            externalScript.stream().forEach(s -> {
                writer.write("<script");
                if (s.isDefer())
                    writer.write(" defer");

                if (s.isAsync())
                    writer.write(" async");

                String url = s.getUrl();
                if (url != null)
                    writer.write((" src=\"" + HtmlEscaper.attribute(url)) + "\"");

                String type = s.getType();
                if (type != null)
                    writer.write((" type=\"" + HtmlEscaper.attribute(type)) + "\"");

                String language = s.getLanguage();
                if (language != null)
                    writer.write((" language=\"" + HtmlEscaper.attribute(language)) + "\"");

                String crossOrigin = s.getCrossOrigin();
                if (crossOrigin != null)
                    writer.write((" crossorigin=\"" + HtmlEscaper.attribute(crossOrigin)) + "\"");

                writer.write("></script>");
            });
        }
        if ((importMap != null) && (!importMap.isEmpty())) {
            importMap.stream().forEach(m -> {
                writer.write("<script type=\"importmap\">");
                Map<String, String> imports = m.getImports();
                if ((imports != null) && (!imports.isEmpty())) {
                    writer.write("{\"imports\": {");
                    writer.write(imports.entrySet().stream().map(e -> (jsonString(e.getKey()) + ":") + jsonString(e.getValue())).collect(Collectors.joining(",")));
                    writer.write("}}");
                }
                writer.write("</script>");
            });
        }
        if ((script != null) && (!script.isEmpty())) {
            script.stream().forEach(s -> writer.write(("<script>" + s) + "</script>"));
        }
        if ((icon != null) && (!icon.isEmpty())) {
            icon.stream().forEach(i -> {
                String type = i.getType();
                String path = i.getPath();
                int w = i.getWidth();
                int h = i.getHeight();
                writer.write("<link rel=\"icon\"");
                if (type != null)
                    writer.write((" type=\"" + HtmlEscaper.attribute(type)) + "\"");

                if ((w != (-1)) && (h != (-1)))
                    writer.write((((" sizes=\"" + w) + "x") + h) + "\"");

                if (path != null)
                    writer.write((" href=\"" + HtmlEscaper.attribute(path)) + "\"");

                writer.write(">");
            });
        }
        writer.write("<script type=\"application/javascript\" language=\"javascript\">");
        if (viewId != null)
            writer.write(("var reuiseViewId=" + jsonString(viewId)) + ";");

        if ((model != null) && (!model.isEmpty())) {
            String serializedModel = serializeModel(model);
            if ((serializedModel != null) && (!serializedModel.isEmpty())) {
                writer.write("var reuiseDocModel=");
                writer.write(scriptData(serializedModel));
                writer.write(";");
            }
        }
        writer.write("</script>");
        if (structuredData != null) {
            writer.write(("<script type=\"application/ld+json\"" + (structuredData.isManaged() ? " data-reuise-structured-data=\"owned\"" : "")) + ">");
            writer.write(structuredData.isManaged() ? managedStructuredData : getStructuredDataTypes(structuredData.getTypes()));
            writer.write("</script>");
        }
        writer.write("</head>");
        this.parentComponentPart.writeTo(writer);
        writer.write("</html>");
    }

    public String getClientConfigurationType() {
        return "Document";
    }

    public boolean isClientHydrationRequired() {
        return true;
    }

    public void synchronizeClientAttributes() {
    }

    public Map<String, Object> getClientConfiguration() {
        dev.reuise.core.CoreComponentOptions defaults = clientConfigurationDefaults.computeIfAbsent(getComponentFactory().getClass(), ignored -> getComponentFactory().createDocumentOptions());
        java.util.Map<String, Object> values = new java.util.LinkedHashMap<>();
        dev.reuise.web.core.hydration.ClientConfiguration.putDifferent(values, "title", getTitle(), defaults.getOptionValue("title"));
        dev.reuise.web.core.hydration.ClientConfiguration.putDifferent(values, "viewId", getViewId(), defaults.getOptionValue("viewId"));
        dev.reuise.web.core.hydration.ClientConfiguration.putDifferent(values, "description", getDescription(), defaults.getOptionValue("description"));
        dev.reuise.web.core.hydration.ClientConfiguration.putDifferent(values, "themeColor", getThemeColor(), defaults.getOptionValue("themeColor"));
        dev.reuise.web.core.hydration.ClientConfiguration.putDifferent(values, "smoothSectionScroll", isSmoothSectionScroll(), Boolean.TRUE.equals(defaults.getOptionValue("smoothSectionScroll")));
        dev.reuise.web.core.hydration.ClientConfiguration.putDifferent(values, "sectionScrollOffset", getSectionScrollOffset(), defaults.getOptionValue("sectionScrollOffset"));
        dev.reuise.web.core.hydration.ClientConfiguration.putDifferent(values, "language", getLanguage(), defaults.getOptionValue("language"));
        dev.reuise.web.core.hydration.ClientConfiguration.putDifferent(values, "textDirection", getTextDirection(), defaults.getOptionValue("textDirection"));
        dev.reuise.web.core.hydration.ClientConfiguration.putDifferent(values, "path", getPath(), defaults.getOptionValue("path"));
        dev.reuise.web.core.hydration.ClientConfiguration.putDifferent(values, "url", getUrl(), defaults.getOptionValue("url"));
        dev.reuise.web.core.hydration.ClientConfiguration.putDifferent(values, "charset", getCharset(), defaults.getOptionValue("charset"));
        java.util.List<java.util.Map<String, Object>> states = new java.util.ArrayList<>(); java.util.Set<dev.reuise.core.State> hydrationStates = new java.util.LinkedHashSet<>(getStyleStates()); hydrationStates.addAll(((dev.reuise.core.option.OptionStateTracker) getBaseComponentPart()).getRecordedOptionStates()); for (dev.reuise.core.State state : hydrationStates) { if (state == null) continue; java.util.Map<String, Object> stateValues = new java.util.LinkedHashMap<>(); if (!stateValues.isEmpty()) states.add(dev.reuise.web.core.hydration.ClientConfiguration.state(state, stateValues)); };
        return dev.reuise.web.core.hydration.ClientConfiguration.compact(values, states);
    }
}
