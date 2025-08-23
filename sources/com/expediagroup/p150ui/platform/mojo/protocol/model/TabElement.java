package com.expediagroup.p150ui.platform.mojo.protocol.model;

import aj3.InterfaceC1135e0;
import aj3.InterfaceC1156p;
import aj3.InterfaceC1160r;
import aj3.InterfaceC1166w;
import aj3.InterfaceC1168y;
import java.util.Objects;

@InterfaceC1156p(allowSetters = true, value = {"name"})
@InterfaceC1135e0(include = InterfaceC1135e0.a.PROPERTY, property = "name", use = InterfaceC1135e0.b.NAME, visible = true)
@InterfaceC1168y({"enabled", "id", TabElement.JSON_PROPERTY_DISPLAY_NAME, TabElement.JSON_PROPERTY_ON_SELECTED})
/* loaded from: classes6.dex */
public class TabElement extends ParentElement {
    public static final String JSON_PROPERTY_DISPLAY_NAME = "displayName";
    public static final String JSON_PROPERTY_ENABLED = "enabled";
    public static final String JSON_PROPERTY_ID = "id";
    public static final String JSON_PROPERTY_ON_SELECTED = "onSelected";
    private String displayName;
    private Boolean enabled;

    /* renamed from: id */
    private String f60343id;
    private Action onSelected;

    private String toIndentedString(Object obj) {
        return obj == null ? "null" : obj.toString().replace("\n", "\n    ");
    }

    public TabElement displayName(String str) {
        this.displayName = str;
        return this;
    }

    public TabElement enabled(Boolean bool) {
        this.enabled = bool;
        return this;
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.ParentElement, com.expediagroup.p150ui.platform.mojo.protocol.model.Element
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            TabElement tabElement = (TabElement) obj;
            if (Objects.equals(this.enabled, tabElement.enabled) && Objects.equals(this.f60343id, tabElement.f60343id) && Objects.equals(this.displayName, tabElement.displayName) && Objects.equals(this.onSelected, tabElement.onSelected) && super.equals(obj)) {
                return true;
            }
        }
        return false;
    }

    @InterfaceC1166w(JSON_PROPERTY_DISPLAY_NAME)
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public String getDisplayName() {
        return this.displayName;
    }

    @InterfaceC1166w("enabled")
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public Boolean getEnabled() {
        return this.enabled;
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.Element
    @InterfaceC1166w("id")
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public String getId() {
        return this.f60343id;
    }

    @InterfaceC1166w(JSON_PROPERTY_ON_SELECTED)
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public Action getOnSelected() {
        return this.onSelected;
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.ParentElement, com.expediagroup.p150ui.platform.mojo.protocol.model.Element
    public int hashCode() {
        return Objects.hash(this.enabled, this.f60343id, this.displayName, this.onSelected, Integer.valueOf(super.hashCode()));
    }

    public TabElement onSelected(Action action) {
        this.onSelected = action;
        return this;
    }

    @InterfaceC1166w(JSON_PROPERTY_DISPLAY_NAME)
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public void setDisplayName(String str) {
        this.displayName = str;
    }

    @InterfaceC1166w("enabled")
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public void setEnabled(Boolean bool) {
        this.enabled = bool;
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.Element
    @InterfaceC1166w("id")
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public void setId(String str) {
        this.f60343id = str;
    }

    @InterfaceC1166w(JSON_PROPERTY_ON_SELECTED)
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public void setOnSelected(Action action) {
        this.onSelected = action;
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.ParentElement, com.expediagroup.p150ui.platform.mojo.protocol.model.Element
    public String toString() {
        return "class TabElement {\n    " + toIndentedString(super.toString()) + "\n    enabled: " + toIndentedString(this.enabled) + "\n    id: " + toIndentedString(this.f60343id) + "\n    displayName: " + toIndentedString(this.displayName) + "\n    onSelected: " + toIndentedString(this.onSelected) + "\n}";
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.ParentElement, com.expediagroup.p150ui.platform.mojo.protocol.model.Element
    /* renamed from: id */
    public TabElement mo48618id(String str) {
        this.f60343id = str;
        return this;
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.ParentElement, com.expediagroup.p150ui.platform.mojo.protocol.model.Element
    public TabElement key(String str) {
        setKey(str);
        return this;
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.ParentElement, com.expediagroup.p150ui.platform.mojo.protocol.model.Element
    public TabElement name(String str) {
        setName(str);
        return this;
    }
}
