package com.expediagroup.p150ui.platform.mojo.protocol.model;

import aj3.InterfaceC1135e0;
import aj3.InterfaceC1156p;
import aj3.InterfaceC1160r;
import aj3.InterfaceC1166w;
import aj3.InterfaceC1168y;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

@InterfaceC1156p(allowSetters = true, value = {"name"})
@InterfaceC1135e0(include = InterfaceC1135e0.a.PROPERTY, property = "name", use = InterfaceC1135e0.b.NAME, visible = true)
@InterfaceC1168y({LayoutGridItemElement.JSON_PROPERTY_COL_SPAN, LayoutGridItemElement.JSON_PROPERTY_ROW_SPAN, "align", LayoutGridItemElement.JSON_PROPERTY_JUSTIFY})
/* loaded from: classes6.dex */
public class LayoutGridItemElement extends ParentElement {
    public static final String JSON_PROPERTY_ALIGN = "align";
    public static final String JSON_PROPERTY_COL_SPAN = "colSpan";
    public static final String JSON_PROPERTY_JUSTIFY = "justify";
    public static final String JSON_PROPERTY_ROW_SPAN = "rowSpan";
    private String align;
    private String justify;
    private Map<String, LayoutGridSpan> colSpan = new HashMap();
    private Map<String, LayoutGridSpan> rowSpan = new HashMap();

    private String toIndentedString(Object obj) {
        return obj == null ? "null" : obj.toString().replace("\n", "\n    ");
    }

    public LayoutGridItemElement align(String str) {
        this.align = str;
        return this;
    }

    public LayoutGridItemElement colSpan(Map<String, LayoutGridSpan> map) {
        this.colSpan = map;
        return this;
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.ParentElement, com.expediagroup.p150ui.platform.mojo.protocol.model.Element
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            LayoutGridItemElement layoutGridItemElement = (LayoutGridItemElement) obj;
            if (Objects.equals(this.colSpan, layoutGridItemElement.colSpan) && Objects.equals(this.rowSpan, layoutGridItemElement.rowSpan) && Objects.equals(this.align, layoutGridItemElement.align) && Objects.equals(this.justify, layoutGridItemElement.justify) && super.equals(obj)) {
                return true;
            }
        }
        return false;
    }

    @InterfaceC1166w("align")
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public String getAlign() {
        return this.align;
    }

    @InterfaceC1166w(JSON_PROPERTY_COL_SPAN)
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public Map<String, LayoutGridSpan> getColSpan() {
        return this.colSpan;
    }

    @InterfaceC1166w(JSON_PROPERTY_JUSTIFY)
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public String getJustify() {
        return this.justify;
    }

    @InterfaceC1166w(JSON_PROPERTY_ROW_SPAN)
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public Map<String, LayoutGridSpan> getRowSpan() {
        return this.rowSpan;
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.ParentElement, com.expediagroup.p150ui.platform.mojo.protocol.model.Element
    public int hashCode() {
        return Objects.hash(this.colSpan, this.rowSpan, this.align, this.justify, Integer.valueOf(super.hashCode()));
    }

    public LayoutGridItemElement justify(String str) {
        this.justify = str;
        return this;
    }

    public LayoutGridItemElement putColSpanItem(String str, LayoutGridSpan layoutGridSpan) {
        if (this.colSpan == null) {
            this.colSpan = new HashMap();
        }
        this.colSpan.put(str, layoutGridSpan);
        return this;
    }

    public LayoutGridItemElement putRowSpanItem(String str, LayoutGridSpan layoutGridSpan) {
        if (this.rowSpan == null) {
            this.rowSpan = new HashMap();
        }
        this.rowSpan.put(str, layoutGridSpan);
        return this;
    }

    public LayoutGridItemElement rowSpan(Map<String, LayoutGridSpan> map) {
        this.rowSpan = map;
        return this;
    }

    @InterfaceC1166w("align")
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public void setAlign(String str) {
        this.align = str;
    }

    @InterfaceC1166w(JSON_PROPERTY_COL_SPAN)
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public void setColSpan(Map<String, LayoutGridSpan> map) {
        this.colSpan = map;
    }

    @InterfaceC1166w(JSON_PROPERTY_JUSTIFY)
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public void setJustify(String str) {
        this.justify = str;
    }

    @InterfaceC1166w(JSON_PROPERTY_ROW_SPAN)
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public void setRowSpan(Map<String, LayoutGridSpan> map) {
        this.rowSpan = map;
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.ParentElement, com.expediagroup.p150ui.platform.mojo.protocol.model.Element
    public String toString() {
        return "class LayoutGridItemElement {\n    " + toIndentedString(super.toString()) + "\n    colSpan: " + toIndentedString(this.colSpan) + "\n    rowSpan: " + toIndentedString(this.rowSpan) + "\n    align: " + toIndentedString(this.align) + "\n    justify: " + toIndentedString(this.justify) + "\n}";
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.ParentElement, com.expediagroup.p150ui.platform.mojo.protocol.model.Element
    /* renamed from: id */
    public LayoutGridItemElement mo48618id(String str) {
        setId(str);
        return this;
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.ParentElement, com.expediagroup.p150ui.platform.mojo.protocol.model.Element
    public LayoutGridItemElement key(String str) {
        setKey(str);
        return this;
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.ParentElement, com.expediagroup.p150ui.platform.mojo.protocol.model.Element
    public LayoutGridItemElement name(String str) {
        setName(str);
        return this;
    }
}
