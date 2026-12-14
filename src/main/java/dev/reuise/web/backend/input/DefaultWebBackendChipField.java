package dev.reuise.web.backend.input;
import dev.reuise.core.ComponentPart;
import dev.reuise.core.ComponentType;
import dev.reuise.core.CoreComponent;
import dev.reuise.core.CoreComponentOptions;
import dev.reuise.core.Interaction;
import dev.reuise.core.RootComponent;
import dev.reuise.core.State;
import dev.reuise.core.input.CoreTextFieldOptions;
import dev.reuise.core.option.OptionApplicator;
import dev.reuise.core.theme.Theme;
import dev.reuise.web.backend.WebBackendComponentFactory;
import dev.reuise.web.backend.WebBackendComponentType;
import dev.reuise.web.backend.basecomponent.WebBackendBaseComponentPart;
import dev.reuise.web.backend.chip.WebBackendChipGroup;
import dev.reuise.web.backend.icon.WebBackendIcon;
import dev.reuise.web.backend.layout.WebBackendContainer;
import dev.reuise.web.backend.parentcomponent.WebBackendParentComponentPart;
import dev.reuise.web.backend.text.WebBackendInlineText;
import dev.reuise.web.backend.text.WebBackendLabel;
import dev.reuise.web.core.WebRootComponent;
import dev.reuise.web.core.hydration.ClientConfigurationSource;
import dev.reuise.web.core.input.DefaultWebChipFieldPart;
import dev.reuise.webstyles.Style;
import dev.reuise.webstyles.StyleBuilder;
import dev.reuise.webstyles.StyleSheetFactory;
import java.io.PrintWriter;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
// Option: Loading - CORE
// Option: SkeletonOptions - CORE
// Option: Size - CORE
// Option: SupportingText - CORE
// Option: Label - CORE
// Option: LabelPlacement - CORE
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
// base comp: textField
// add composition for textField: validate
// add composition for textField: clear
// add composition for textField: hasValue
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
public abstract class DefaultWebBackendChipField<S extends DefaultWebBackendChipField<S, O>, O extends WebBackendChipFieldOptions> extends DefaultWebChipFieldPart<S, O> implements ClientConfigurationSource , WebBackendComponentType<S, O> , WebBackendChipField {
    protected final WebBackendTextFieldPart textFieldPart;

    protected final WebBackendParentComponentPart parentComponentPart;

    protected final WebBackendBaseComponentPart baseComponentPart;

    private static final Map<Class<?>, CoreComponentOptions> clientConfigurationDefaults = new java.util.concurrent.ConcurrentHashMap<>();

    protected DefaultWebBackendChipField(O options) {
        super(options);
        if (options.getComponent() == null)
            options.setComponent(self());

        textFieldPart = options.getComponentFactory().createTextField(((CoreTextFieldOptions) (options.getTextFieldPart())));
        parentComponentPart = textFieldPart.getParentComponentPart();
        baseComponentPart = parentComponentPart.getBaseComponentPart();
        addPart(ComponentPart.Type.BASE, textFieldPart);
    }

    @Override
    public S setError(String message) {
        this.textFieldPart.setError(message);
        return self();
    }

    public boolean validate() {
        return textFieldPart.validate();
    }

    public void clear() {
        textFieldPart.clear();
    }

    public boolean hasValue() {
        return textFieldPart.hasValue();
    }

    public WebBackendTextFieldPart getTextFieldPart() {
        return textFieldPart;
    }

    @Override
    public RootComponent getRootComponent() {
        return textFieldPart.getRootComponent();
    }

    @Override
    public void setRootComponent(RootComponent rootComponent) {
        super.setRootComponent(rootComponent);
        this.textFieldPart.setRootComponent(rootComponent);
        if (chipGroup != null)
            chipGroup.setRootComponent(rootComponent);

    }

    @Override
    public Theme getTheme() {
        return textFieldPart.getTheme();
    }

    @Override
    public S setTheme(Theme theme) {
        super.setTheme(theme);
        if (chipGroup != null)
            chipGroup.setTheme(theme);

        this.textFieldPart.setTheme(theme);
        return self();
    }

    @Override
    public WebBackendLabel getLabelContainer() {
        return textFieldPart.getLabelContainer();
    }

    @Override
    public WebBackendContainer getInputContainer() {
        return textFieldPart.getInputContainer();
    }

    @Override
    public WebBackendIcon getStartIcon() {
        return textFieldPart.getStartIcon();
    }

    @Override
    public WebBackendBasicInputField getInput() {
        return textFieldPart.getInput();
    }

    @Override
    public WebBackendIcon getEndIcon() {
        return textFieldPart.getEndIcon();
    }

    @Override
    public WebBackendInlineText getSupportingTextContainer() {
        return textFieldPart.getSupportingTextContainer();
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
        textFieldPart.writeStartTag(writer);
    }

    public void writeStartTag(PrintWriter writer, String tagName, boolean close) {
        textFieldPart.writeStartTag(writer, tagName, close);
    }

    public void writeStartTag(PrintWriter writer, boolean close) {
        textFieldPart.writeStartTag(writer, close);
    }

    public void writeEndTag(PrintWriter writer) {
        textFieldPart.writeEndTag(writer);
    }

    public void writeEndTag(PrintWriter writer, String tagName) {
        textFieldPart.writeEndTag(writer, tagName);
    }

    public boolean isRehydrated() {
        if (textFieldPart == null)
            return false;

        return textFieldPart.isRehydrated();
    }

    public Style getComputedStyle() {
        return textFieldPart.getComputedStyle();
    }

    public S addOrRemoveStyleClass(String styleClass, boolean add) {
        textFieldPart.addOrRemoveStyleClass(styleClass, add);
        return self();
    }

    public boolean hasStyleClass(String styleClass) {
        return textFieldPart.hasStyleClass(styleClass);
    }

    public S removeStyleClass(String styleClass) {
        textFieldPart.removeStyleClass(styleClass);
        return self();
    }

    public S setAttribute(String attribute, String value) {
        textFieldPart.setAttribute(attribute, value);
        return self();
    }

    public S setAttribute(String attribute) {
        textFieldPart.setAttribute(attribute);
        return self();
    }

    public S removeAttribute(String attribute) {
        textFieldPart.removeAttribute(attribute);
        return self();
    }

    public String getAttribute(String attribute) {
        return textFieldPart.getAttribute(attribute);
    }

    public boolean hasAttribute(String attribute) {
        return textFieldPart.hasAttribute(attribute);
    }

    public S setData(String data, String value) {
        textFieldPart.setData(data, value);
        return self();
    }

    public String getData(String data) {
        return textFieldPart.getData(data);
    }

    public boolean hasData(String data) {
        return textFieldPart.hasData(data);
    }

    public S setAria(String attribute, String value) {
        textFieldPart.setAria(attribute, value);
        return self();
    }

    public String getAria(String attribute) {
        return textFieldPart.getAria(attribute);
    }

    public boolean hasAria(String attribute) {
        return textFieldPart.hasAria(attribute);
    }

    public String getUniqueId() {
        return textFieldPart.getUniqueId();
    }

    public String getUniqueStyleClass() {
        return textFieldPart.getUniqueStyleClass();
    }

    public String getStyleSheetId() {
        return textFieldPart.getStyleSheetId();
    }

    public String getStyleSheetId(State state) {
        return textFieldPart.getStyleSheetId(state);
    }

    public Set<State> getStyleStates() {
        return textFieldPart.getStyleStates();
    }

    public void setStyleSheetFactory(StyleSheetFactory styleSheetFactory) {
        textFieldPart.setStyleSheetFactory(styleSheetFactory);
    }

    public Style getStyle(State state, Interaction interaction) {
        return textFieldPart.getStyle(state, interaction);
    }

    public Style getStyle(Interaction interaction) {
        return textFieldPart.getStyle(interaction);
    }

    public boolean hasWrapper() {
        return textFieldPart.hasWrapper();
    }

    public boolean isInitialized() {
        return textFieldPart.isInitialized();
    }

    public void log(Object obj) {
        textFieldPart.log(obj);
    }

    public void removeFromParent() {
        textFieldPart.removeFromParent();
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
    public WebBackendChipField getComponent() {
        return ((WebBackendChipField) (baseComponentPart.getComponent()));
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
        textFieldPart.onInitializeComponentType(rootComponent);
        onInitializeCommonStyle(((WebRootComponent) (rootComponent)).getCommonStyles());
    }

    @Override
    public WebBackendChipGroup getChipGroup() {
        return ((WebBackendChipGroup) (super.getChipGroup()));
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
        return "ChipField";
    }

    public boolean isClientHydrationRequired() {
        return true;
    }

    public void synchronizeClientAttributes() {
        dev.reuise.core.CoreComponentOptions defaults = clientConfigurationDefaults.computeIfAbsent(getComponentFactory().getClass(), ignored -> getComponentFactory().createChipFieldOptions());
        Object value0 = isMultiple(); if (value0 == null) removeAttribute("data-multiple"); else if (!java.util.Objects.equals(value0, Boolean.TRUE.equals(defaults.getOptionValue("multiple"))) || getAttribute("data-multiple") != null) setData("multiple", value0.toString());;
    }

    public Map<String, Object> getClientConfiguration() {
        dev.reuise.core.CoreComponentOptions defaults = clientConfigurationDefaults.computeIfAbsent(getComponentFactory().getClass(), ignored -> getComponentFactory().createChipFieldOptions());
        java.util.Map<String, Object> values = new java.util.LinkedHashMap<>();
        dev.reuise.web.core.hydration.ClientConfiguration.putDifferent(values, "loading", isLoading(), Boolean.TRUE.equals(defaults.getOptionValue("loading")));
        dev.reuise.web.core.hydration.ClientConfiguration.putDifferent(values, "size", getSize(), defaults.getOptionValue("size"));
        dev.reuise.web.core.hydration.ClientConfiguration.putDifferent(values, "error", isError(), Boolean.TRUE.equals(defaults.getOptionValue("error")));
        dev.reuise.web.core.hydration.ClientConfiguration.putDifferent(values, "supportingText", getSupportingText(), defaults.getOptionValue("supportingText"));
        dev.reuise.web.core.hydration.ClientConfiguration.putDifferent(values, "label", getLabel(), defaults.getOptionValue("label"));
        dev.reuise.web.core.hydration.ClientConfiguration.putDifferent(values, "labelPlacement", getLabelPlacement(), defaults.getOptionValue("labelPlacement"));
        dev.reuise.web.core.hydration.ClientConfiguration.putDifferent(values, "allowDuplicates", isAllowDuplicates(), Boolean.TRUE.equals(defaults.getOptionValue("allowDuplicates")));
        java.util.List<java.util.Map<String, Object>> states = new java.util.ArrayList<>(); java.util.Set<dev.reuise.core.State> hydrationStates = new java.util.LinkedHashSet<>(getStyleStates()); hydrationStates.addAll(((dev.reuise.core.option.OptionStateTracker) getBaseComponentPart()).getRecordedOptionStates()); for (dev.reuise.core.State state : hydrationStates) { if (state == null) continue; java.util.Map<String, Object> stateValues = new java.util.LinkedHashMap<>(); if (!stateValues.isEmpty()) states.add(dev.reuise.web.core.hydration.ClientConfiguration.state(state, stateValues)); };
        return dev.reuise.web.core.hydration.ClientConfiguration.compact(values, states);
    }
}
