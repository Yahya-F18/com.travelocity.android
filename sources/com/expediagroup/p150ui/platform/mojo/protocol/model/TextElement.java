package com.expediagroup.p150ui.platform.mojo.protocol.model;

import aj3.InterfaceC1135e0;
import aj3.InterfaceC1156p;
import aj3.InterfaceC1160r;
import aj3.InterfaceC1166w;
import aj3.InterfaceC1168y;
import java.util.Objects;

@InterfaceC1156p(allowSetters = true, value = {"name"})
@InterfaceC1135e0(include = InterfaceC1135e0.a.PROPERTY, property = "name", use = InterfaceC1135e0.b.NAME, visible = true)
@InterfaceC1168y({"align", "inline", "size", "theme", TextElement.JSON_PROPERTY_WEIGHT, TextElement.JSON_PROPERTY_TEXT_SIZE, TextElement.JSON_PROPERTY_DECORATION, "maxLines", "color"})
/* loaded from: classes6.dex */
public class TextElement extends ParentElement {
    public static final String JSON_PROPERTY_ALIGN = "align";
    public static final String JSON_PROPERTY_COLOR = "color";
    public static final String JSON_PROPERTY_DECORATION = "decoration";
    public static final String JSON_PROPERTY_INLINE = "inline";
    public static final String JSON_PROPERTY_MAX_LINES = "maxLines";
    public static final String JSON_PROPERTY_SIZE = "size";
    public static final String JSON_PROPERTY_TEXT_SIZE = "textSize";
    public static final String JSON_PROPERTY_THEME = "theme";
    public static final String JSON_PROPERTY_WEIGHT = "weight";
    private String align;
    private String color;
    private String decoration;
    private Boolean inline;
    private Integer maxLines;
    private String size;
    private String textSize;
    private String theme;
    private String weight;

    private String toIndentedString(Object obj) {
        return obj == null ? "null" : obj.toString().replace("\n", "\n    ");
    }

    public TextElement align(String str) {
        this.align = str;
        return this;
    }

    public TextElement color(String str) {
        this.color = str;
        return this;
    }

    public TextElement decoration(String str) {
        this.decoration = str;
        return this;
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.ParentElement, com.expediagroup.p150ui.platform.mojo.protocol.model.Element
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            TextElement textElement = (TextElement) obj;
            if (Objects.equals(this.align, textElement.align) && Objects.equals(this.inline, textElement.inline) && Objects.equals(this.size, textElement.size) && Objects.equals(this.theme, textElement.theme) && Objects.equals(this.weight, textElement.weight) && Objects.equals(this.textSize, textElement.textSize) && Objects.equals(this.decoration, textElement.decoration) && Objects.equals(this.maxLines, textElement.maxLines) && Objects.equals(this.color, textElement.color) && super.equals(obj)) {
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

    @InterfaceC1166w("color")
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public String getColor() {
        return this.color;
    }

    @InterfaceC1166w(JSON_PROPERTY_DECORATION)
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public String getDecoration() {
        return this.decoration;
    }

    @InterfaceC1166w("inline")
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public Boolean getInline() {
        return this.inline;
    }

    @InterfaceC1166w("maxLines")
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public Integer getMaxLines() {
        return this.maxLines;
    }

    @InterfaceC1166w("size")
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public String getSize() {
        return this.size;
    }

    @InterfaceC1166w(JSON_PROPERTY_TEXT_SIZE)
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public String getTextSize() {
        return this.textSize;
    }

    @InterfaceC1166w("theme")
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public String getTheme() {
        return this.theme;
    }

    @InterfaceC1166w(JSON_PROPERTY_WEIGHT)
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public String getWeight() {
        return this.weight;
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.ParentElement, com.expediagroup.p150ui.platform.mojo.protocol.model.Element
    public int hashCode() {
        return Objects.hash(this.align, this.inline, this.size, this.theme, this.weight, this.textSize, this.decoration, this.maxLines, this.color, Integer.valueOf(super.hashCode()));
    }

    public TextElement inline(Boolean bool) {
        this.inline = bool;
        return this;
    }

    public TextElement maxLines(Integer num) {
        this.maxLines = num;
        return this;
    }

    @InterfaceC1166w("align")
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public void setAlign(String str) {
        this.align = str;
    }

    @InterfaceC1166w("color")
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public void setColor(String str) {
        this.color = str;
    }

    @InterfaceC1166w(JSON_PROPERTY_DECORATION)
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public void setDecoration(String str) {
        this.decoration = str;
    }

    @InterfaceC1166w("inline")
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public void setInline(Boolean bool) {
        this.inline = bool;
    }

    @InterfaceC1166w("maxLines")
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public void setMaxLines(Integer num) {
        this.maxLines = num;
    }

    @InterfaceC1166w("size")
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public void setSize(String str) {
        this.size = str;
    }

    @InterfaceC1166w(JSON_PROPERTY_TEXT_SIZE)
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public void setTextSize(String str) {
        this.textSize = str;
    }

    @InterfaceC1166w("theme")
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public void setTheme(String str) {
        this.theme = str;
    }

    @InterfaceC1166w(JSON_PROPERTY_WEIGHT)
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public void setWeight(String str) {
        this.weight = str;
    }

    public TextElement size(String str) {
        this.size = str;
        return this;
    }

    public TextElement textSize(String str) {
        this.textSize = str;
        return this;
    }

    public TextElement theme(String str) {
        this.theme = str;
        return this;
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.ParentElement, com.expediagroup.p150ui.platform.mojo.protocol.model.Element
    public String toString() {
        return "class TextElement {\n    " + toIndentedString(super.toString()) + "\n    align: " + toIndentedString(this.align) + "\n    inline: " + toIndentedString(this.inline) + "\n    size: " + toIndentedString(this.size) + "\n    theme: " + toIndentedString(this.theme) + "\n    weight: " + toIndentedString(this.weight) + "\n    textSize: " + toIndentedString(this.textSize) + "\n    decoration: " + toIndentedString(this.decoration) + "\n    maxLines: " + toIndentedString(this.maxLines) + "\n    color: " + toIndentedString(this.color) + "\n}";
    }

    public TextElement weight(String str) {
        this.weight = str;
        return this;
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.ParentElement, com.expediagroup.p150ui.platform.mojo.protocol.model.Element
    /* renamed from: id */
    public TextElement mo48618id(String str) {
        setId(str);
        return this;
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.ParentElement, com.expediagroup.p150ui.platform.mojo.protocol.model.Element
    public TextElement key(String str) {
        setKey(str);
        return this;
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.ParentElement, com.expediagroup.p150ui.platform.mojo.protocol.model.Element
    public TextElement name(String str) {
        setName(str);
        return this;
    }
}
