package com.expediagroup.p150ui.platform.mojo.protocol.model;

import aj3.InterfaceC1135e0;
import aj3.InterfaceC1156p;
import aj3.InterfaceC1160r;
import aj3.InterfaceC1166w;
import aj3.InterfaceC1168y;
import java.util.Objects;

@InterfaceC1156p(allowSetters = true, value = {"name"})
@InterfaceC1135e0(include = InterfaceC1135e0.a.PROPERTY, property = "name", use = InterfaceC1135e0.b.NAME, visible = true)
@InterfaceC1168y({"type", "backgroundColor", "alignment", TabsElement.JSON_PROPERTY_DIVIDER, TabsElement.JSON_PROPERTY_INITIAL_TAB_ID})
/* loaded from: classes6.dex */
public class TabsElement extends ParentElement {
    public static final String JSON_PROPERTY_ALIGNMENT = "alignment";
    public static final String JSON_PROPERTY_BACKGROUND_COLOR = "backgroundColor";
    public static final String JSON_PROPERTY_DIVIDER = "divider";
    public static final String JSON_PROPERTY_INITIAL_TAB_ID = "initialTabId";
    public static final String JSON_PROPERTY_TYPE = "type";
    private String alignment;
    private String backgroundColor;
    private Boolean divider;
    private String initialTabId;
    private String type;

    private String toIndentedString(Object obj) {
        return obj == null ? "null" : obj.toString().replace("\n", "\n    ");
    }

    public TabsElement alignment(String str) {
        this.alignment = str;
        return this;
    }

    public TabsElement backgroundColor(String str) {
        this.backgroundColor = str;
        return this;
    }

    public TabsElement divider(Boolean bool) {
        this.divider = bool;
        return this;
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.ParentElement, com.expediagroup.p150ui.platform.mojo.protocol.model.Element
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            TabsElement tabsElement = (TabsElement) obj;
            if (Objects.equals(this.type, tabsElement.type) && Objects.equals(this.backgroundColor, tabsElement.backgroundColor) && Objects.equals(this.alignment, tabsElement.alignment) && Objects.equals(this.divider, tabsElement.divider) && Objects.equals(this.initialTabId, tabsElement.initialTabId) && super.equals(obj)) {
                return true;
            }
        }
        return false;
    }

    @InterfaceC1166w("alignment")
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public String getAlignment() {
        return this.alignment;
    }

    @InterfaceC1166w("backgroundColor")
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public String getBackgroundColor() {
        return this.backgroundColor;
    }

    @InterfaceC1166w(JSON_PROPERTY_DIVIDER)
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public Boolean getDivider() {
        return this.divider;
    }

    @InterfaceC1166w(JSON_PROPERTY_INITIAL_TAB_ID)
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public String getInitialTabId() {
        return this.initialTabId;
    }

    @InterfaceC1166w("type")
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public String getType() {
        return this.type;
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.ParentElement, com.expediagroup.p150ui.platform.mojo.protocol.model.Element
    public int hashCode() {
        return Objects.hash(this.type, this.backgroundColor, this.alignment, this.divider, this.initialTabId, Integer.valueOf(super.hashCode()));
    }

    public TabsElement initialTabId(String str) {
        this.initialTabId = str;
        return this;
    }

    @InterfaceC1166w("alignment")
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public void setAlignment(String str) {
        this.alignment = str;
    }

    @InterfaceC1166w("backgroundColor")
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public void setBackgroundColor(String str) {
        this.backgroundColor = str;
    }

    @InterfaceC1166w(JSON_PROPERTY_DIVIDER)
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public void setDivider(Boolean bool) {
        this.divider = bool;
    }

    @InterfaceC1166w(JSON_PROPERTY_INITIAL_TAB_ID)
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public void setInitialTabId(String str) {
        this.initialTabId = str;
    }

    @InterfaceC1166w("type")
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public void setType(String str) {
        this.type = str;
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.ParentElement, com.expediagroup.p150ui.platform.mojo.protocol.model.Element
    public String toString() {
        return "class TabsElement {\n    " + toIndentedString(super.toString()) + "\n    type: " + toIndentedString(this.type) + "\n    backgroundColor: " + toIndentedString(this.backgroundColor) + "\n    alignment: " + toIndentedString(this.alignment) + "\n    divider: " + toIndentedString(this.divider) + "\n    initialTabId: " + toIndentedString(this.initialTabId) + "\n}";
    }

    public TabsElement type(String str) {
        this.type = str;
        return this;
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.ParentElement, com.expediagroup.p150ui.platform.mojo.protocol.model.Element
    /* renamed from: id */
    public TabsElement mo48618id(String str) {
        setId(str);
        return this;
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.ParentElement, com.expediagroup.p150ui.platform.mojo.protocol.model.Element
    public TabsElement key(String str) {
        setKey(str);
        return this;
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.ParentElement, com.expediagroup.p150ui.platform.mojo.protocol.model.Element
    public TabsElement name(String str) {
        setName(str);
        return this;
    }
}
