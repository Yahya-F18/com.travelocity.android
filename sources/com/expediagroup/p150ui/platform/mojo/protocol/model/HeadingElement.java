package com.expediagroup.p150ui.platform.mojo.protocol.model;

import aj3.InterfaceC1135e0;
import aj3.InterfaceC1156p;
import aj3.InterfaceC1160r;
import aj3.InterfaceC1166w;
import aj3.InterfaceC1168y;
import java.util.Objects;

@InterfaceC1156p(allowSetters = true, value = {"name"})
@InterfaceC1135e0(include = InterfaceC1135e0.a.PROPERTY, property = "name", use = InterfaceC1135e0.b.NAME, visible = true)
@InterfaceC1168y({"align", "size", "maxLines", HeadingElement.JSON_PROPERTY_OVERFLOW, HeadingElement.JSON_PROPERTY_HYPHENS, HeadingElement.JSON_PROPERTY_TEXT_STYLE})
/* loaded from: classes6.dex */
public class HeadingElement extends ParentElement {
    public static final String JSON_PROPERTY_ALIGN = "align";
    public static final String JSON_PROPERTY_HYPHENS = "hyphens";
    public static final String JSON_PROPERTY_MAX_LINES = "maxLines";
    public static final String JSON_PROPERTY_OVERFLOW = "overflow";
    public static final String JSON_PROPERTY_SIZE = "size";
    public static final String JSON_PROPERTY_TEXT_STYLE = "textStyle";
    private String align;
    private String hyphens;
    private Integer maxLines;
    private String overflow;
    private Integer size;
    private String textStyle;

    private String toIndentedString(Object obj) {
        return obj == null ? "null" : obj.toString().replace("\n", "\n    ");
    }

    public HeadingElement align(String str) {
        this.align = str;
        return this;
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.ParentElement, com.expediagroup.p150ui.platform.mojo.protocol.model.Element
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            HeadingElement headingElement = (HeadingElement) obj;
            if (Objects.equals(this.align, headingElement.align) && Objects.equals(this.size, headingElement.size) && Objects.equals(this.maxLines, headingElement.maxLines) && Objects.equals(this.overflow, headingElement.overflow) && Objects.equals(this.hyphens, headingElement.hyphens) && Objects.equals(this.textStyle, headingElement.textStyle) && super.equals(obj)) {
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

    @InterfaceC1166w(JSON_PROPERTY_HYPHENS)
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public String getHyphens() {
        return this.hyphens;
    }

    @InterfaceC1166w("maxLines")
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public Integer getMaxLines() {
        return this.maxLines;
    }

    @InterfaceC1166w(JSON_PROPERTY_OVERFLOW)
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public String getOverflow() {
        return this.overflow;
    }

    @InterfaceC1166w("size")
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public Integer getSize() {
        return this.size;
    }

    @InterfaceC1166w(JSON_PROPERTY_TEXT_STYLE)
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public String getTextStyle() {
        return this.textStyle;
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.ParentElement, com.expediagroup.p150ui.platform.mojo.protocol.model.Element
    public int hashCode() {
        return Objects.hash(this.align, this.size, this.maxLines, this.overflow, this.hyphens, this.textStyle, Integer.valueOf(super.hashCode()));
    }

    public HeadingElement hyphens(String str) {
        this.hyphens = str;
        return this;
    }

    public HeadingElement maxLines(Integer num) {
        this.maxLines = num;
        return this;
    }

    public HeadingElement overflow(String str) {
        this.overflow = str;
        return this;
    }

    @InterfaceC1166w("align")
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public void setAlign(String str) {
        this.align = str;
    }

    @InterfaceC1166w(JSON_PROPERTY_HYPHENS)
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public void setHyphens(String str) {
        this.hyphens = str;
    }

    @InterfaceC1166w("maxLines")
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public void setMaxLines(Integer num) {
        this.maxLines = num;
    }

    @InterfaceC1166w(JSON_PROPERTY_OVERFLOW)
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public void setOverflow(String str) {
        this.overflow = str;
    }

    @InterfaceC1166w("size")
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public void setSize(Integer num) {
        this.size = num;
    }

    @InterfaceC1166w(JSON_PROPERTY_TEXT_STYLE)
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public void setTextStyle(String str) {
        this.textStyle = str;
    }

    public HeadingElement size(Integer num) {
        this.size = num;
        return this;
    }

    public HeadingElement textStyle(String str) {
        this.textStyle = str;
        return this;
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.ParentElement, com.expediagroup.p150ui.platform.mojo.protocol.model.Element
    public String toString() {
        return "class HeadingElement {\n    " + toIndentedString(super.toString()) + "\n    align: " + toIndentedString(this.align) + "\n    size: " + toIndentedString(this.size) + "\n    maxLines: " + toIndentedString(this.maxLines) + "\n    overflow: " + toIndentedString(this.overflow) + "\n    hyphens: " + toIndentedString(this.hyphens) + "\n    textStyle: " + toIndentedString(this.textStyle) + "\n}";
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.ParentElement, com.expediagroup.p150ui.platform.mojo.protocol.model.Element
    /* renamed from: id */
    public HeadingElement mo48618id(String str) {
        setId(str);
        return this;
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.ParentElement, com.expediagroup.p150ui.platform.mojo.protocol.model.Element
    public HeadingElement key(String str) {
        setKey(str);
        return this;
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.ParentElement, com.expediagroup.p150ui.platform.mojo.protocol.model.Element
    public HeadingElement name(String str) {
        setName(str);
        return this;
    }
}
