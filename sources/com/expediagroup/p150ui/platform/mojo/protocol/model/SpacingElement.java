package com.expediagroup.p150ui.platform.mojo.protocol.model;

import aj3.InterfaceC1135e0;
import aj3.InterfaceC1156p;
import aj3.InterfaceC1160r;
import aj3.InterfaceC1166w;
import aj3.InterfaceC1168y;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

@InterfaceC1156p(allowSetters = true, value = {"name"})
@InterfaceC1135e0(include = InterfaceC1135e0.a.PROPERTY, property = "name", use = InterfaceC1135e0.b.NAME, visible = true)
@InterfaceC1168y({"border", SpacingElement.JSON_PROPERTY_PADDING, SpacingElement.JSON_PROPERTY_MARGIN})
/* loaded from: classes6.dex */
public class SpacingElement extends ParentElement {
    public static final String JSON_PROPERTY_BORDER = "border";
    public static final String JSON_PROPERTY_MARGIN = "margin";
    public static final String JSON_PROPERTY_PADDING = "padding";
    private List<String> border;
    private Map<String, String> padding = new HashMap();
    private Map<String, String> margin = new HashMap();

    private String toIndentedString(Object obj) {
        return obj == null ? "null" : obj.toString().replace("\n", "\n    ");
    }

    public SpacingElement addBorderItem(String str) {
        if (this.border == null) {
            this.border = new ArrayList();
        }
        this.border.add(str);
        return this;
    }

    public SpacingElement border(List<String> list) {
        this.border = list;
        return this;
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.ParentElement, com.expediagroup.p150ui.platform.mojo.protocol.model.Element
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            SpacingElement spacingElement = (SpacingElement) obj;
            if (Objects.equals(this.border, spacingElement.border) && Objects.equals(this.padding, spacingElement.padding) && Objects.equals(this.margin, spacingElement.margin) && super.equals(obj)) {
                return true;
            }
        }
        return false;
    }

    @InterfaceC1166w("border")
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public List<String> getBorder() {
        return this.border;
    }

    @InterfaceC1166w(JSON_PROPERTY_MARGIN)
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public Map<String, String> getMargin() {
        return this.margin;
    }

    @InterfaceC1166w(JSON_PROPERTY_PADDING)
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public Map<String, String> getPadding() {
        return this.padding;
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.ParentElement, com.expediagroup.p150ui.platform.mojo.protocol.model.Element
    public int hashCode() {
        return Objects.hash(this.border, this.padding, this.margin, Integer.valueOf(super.hashCode()));
    }

    public SpacingElement margin(Map<String, String> map) {
        this.margin = map;
        return this;
    }

    public SpacingElement padding(Map<String, String> map) {
        this.padding = map;
        return this;
    }

    public SpacingElement putMarginItem(String str, String str2) {
        if (this.margin == null) {
            this.margin = new HashMap();
        }
        this.margin.put(str, str2);
        return this;
    }

    public SpacingElement putPaddingItem(String str, String str2) {
        if (this.padding == null) {
            this.padding = new HashMap();
        }
        this.padding.put(str, str2);
        return this;
    }

    @InterfaceC1166w("border")
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public void setBorder(List<String> list) {
        this.border = list;
    }

    @InterfaceC1166w(JSON_PROPERTY_MARGIN)
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public void setMargin(Map<String, String> map) {
        this.margin = map;
    }

    @InterfaceC1166w(JSON_PROPERTY_PADDING)
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public void setPadding(Map<String, String> map) {
        this.padding = map;
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.ParentElement, com.expediagroup.p150ui.platform.mojo.protocol.model.Element
    public String toString() {
        return "class SpacingElement {\n    " + toIndentedString(super.toString()) + "\n    border: " + toIndentedString(this.border) + "\n    padding: " + toIndentedString(this.padding) + "\n    margin: " + toIndentedString(this.margin) + "\n}";
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.ParentElement, com.expediagroup.p150ui.platform.mojo.protocol.model.Element
    /* renamed from: id */
    public SpacingElement mo48618id(String str) {
        setId(str);
        return this;
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.ParentElement, com.expediagroup.p150ui.platform.mojo.protocol.model.Element
    public SpacingElement key(String str) {
        setKey(str);
        return this;
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.ParentElement, com.expediagroup.p150ui.platform.mojo.protocol.model.Element
    public SpacingElement name(String str) {
        setName(str);
        return this;
    }
}
