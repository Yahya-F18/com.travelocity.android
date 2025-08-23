package com.expediagroup.p150ui.platform.mojo.protocol.model;

import aj3.InterfaceC1135e0;
import aj3.InterfaceC1156p;
import aj3.InterfaceC1160r;
import aj3.InterfaceC1166w;
import aj3.InterfaceC1168y;
import java.util.Objects;

@InterfaceC1156p(allowSetters = true, value = {"name"})
@InterfaceC1135e0(include = InterfaceC1135e0.a.PROPERTY, property = "name", use = InterfaceC1135e0.b.NAME, visible = true)
@InterfaceC1168y({PillElement.JSON_PROPERTY_LABEL, PillElement.JSON_PROPERTY_PILL_TYPE, "selected", "enabled", "accessibilityText", PillElement.JSON_PROPERTY_ON_SELECTED_ACTION, PillElement.JSON_PROPERTY_ON_DESELECTED_ACTION})
/* loaded from: classes6.dex */
public class PillElement extends Element {
    public static final String JSON_PROPERTY_ACCESSIBILITY_TEXT = "accessibilityText";
    public static final String JSON_PROPERTY_ENABLED = "enabled";
    public static final String JSON_PROPERTY_LABEL = "label";
    public static final String JSON_PROPERTY_ON_DESELECTED_ACTION = "onDeselectedAction";
    public static final String JSON_PROPERTY_ON_SELECTED_ACTION = "onSelectedAction";
    public static final String JSON_PROPERTY_PILL_TYPE = "pillType";
    public static final String JSON_PROPERTY_SELECTED = "selected";
    private String accessibilityText;
    private Condition enabled;
    private String label;
    private Action onDeselectedAction;
    private Action onSelectedAction;
    private String pillType;
    private Condition selected;

    private String toIndentedString(Object obj) {
        return obj == null ? "null" : obj.toString().replace("\n", "\n    ");
    }

    public PillElement accessibilityText(String str) {
        this.accessibilityText = str;
        return this;
    }

    public PillElement enabled(Condition condition) {
        this.enabled = condition;
        return this;
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.Element
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            PillElement pillElement = (PillElement) obj;
            if (Objects.equals(this.label, pillElement.label) && Objects.equals(this.pillType, pillElement.pillType) && Objects.equals(this.selected, pillElement.selected) && Objects.equals(this.enabled, pillElement.enabled) && Objects.equals(this.accessibilityText, pillElement.accessibilityText) && Objects.equals(this.onSelectedAction, pillElement.onSelectedAction) && Objects.equals(this.onDeselectedAction, pillElement.onDeselectedAction) && super.equals(obj)) {
                return true;
            }
        }
        return false;
    }

    @InterfaceC1166w("accessibilityText")
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public String getAccessibilityText() {
        return this.accessibilityText;
    }

    @InterfaceC1166w("enabled")
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public Condition getEnabled() {
        return this.enabled;
    }

    @InterfaceC1166w(JSON_PROPERTY_LABEL)
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public String getLabel() {
        return this.label;
    }

    @InterfaceC1166w(JSON_PROPERTY_ON_DESELECTED_ACTION)
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public Action getOnDeselectedAction() {
        return this.onDeselectedAction;
    }

    @InterfaceC1166w(JSON_PROPERTY_ON_SELECTED_ACTION)
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public Action getOnSelectedAction() {
        return this.onSelectedAction;
    }

    @InterfaceC1166w(JSON_PROPERTY_PILL_TYPE)
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public String getPillType() {
        return this.pillType;
    }

    @InterfaceC1166w("selected")
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public Condition getSelected() {
        return this.selected;
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.Element
    public int hashCode() {
        return Objects.hash(this.label, this.pillType, this.selected, this.enabled, this.accessibilityText, this.onSelectedAction, this.onDeselectedAction, Integer.valueOf(super.hashCode()));
    }

    public PillElement label(String str) {
        this.label = str;
        return this;
    }

    public PillElement onDeselectedAction(Action action) {
        this.onDeselectedAction = action;
        return this;
    }

    public PillElement onSelectedAction(Action action) {
        this.onSelectedAction = action;
        return this;
    }

    public PillElement pillType(String str) {
        this.pillType = str;
        return this;
    }

    public PillElement selected(Condition condition) {
        this.selected = condition;
        return this;
    }

    @InterfaceC1166w("accessibilityText")
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public void setAccessibilityText(String str) {
        this.accessibilityText = str;
    }

    @InterfaceC1166w("enabled")
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public void setEnabled(Condition condition) {
        this.enabled = condition;
    }

    @InterfaceC1166w(JSON_PROPERTY_LABEL)
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public void setLabel(String str) {
        this.label = str;
    }

    @InterfaceC1166w(JSON_PROPERTY_ON_DESELECTED_ACTION)
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public void setOnDeselectedAction(Action action) {
        this.onDeselectedAction = action;
    }

    @InterfaceC1166w(JSON_PROPERTY_ON_SELECTED_ACTION)
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public void setOnSelectedAction(Action action) {
        this.onSelectedAction = action;
    }

    @InterfaceC1166w(JSON_PROPERTY_PILL_TYPE)
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public void setPillType(String str) {
        this.pillType = str;
    }

    @InterfaceC1166w("selected")
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public void setSelected(Condition condition) {
        this.selected = condition;
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.Element
    public String toString() {
        return "class PillElement {\n    " + toIndentedString(super.toString()) + "\n    label: " + toIndentedString(this.label) + "\n    pillType: " + toIndentedString(this.pillType) + "\n    selected: " + toIndentedString(this.selected) + "\n    enabled: " + toIndentedString(this.enabled) + "\n    accessibilityText: " + toIndentedString(this.accessibilityText) + "\n    onSelectedAction: " + toIndentedString(this.onSelectedAction) + "\n    onDeselectedAction: " + toIndentedString(this.onDeselectedAction) + "\n}";
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.Element
    /* renamed from: id */
    public PillElement mo48618id(String str) {
        setId(str);
        return this;
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.Element
    public PillElement key(String str) {
        setKey(str);
        return this;
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.Element
    public PillElement name(String str) {
        setName(str);
        return this;
    }
}
