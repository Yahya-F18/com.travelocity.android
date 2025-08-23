package com.expediagroup.p150ui.platform.mojo.protocol.model;

import aj3.InterfaceC1135e0;
import aj3.InterfaceC1156p;
import aj3.InterfaceC1160r;
import aj3.InterfaceC1166w;
import aj3.InterfaceC1168y;
import java.util.Objects;

@InterfaceC1156p(allowSetters = true, value = {"name"})
@InterfaceC1135e0(include = InterfaceC1135e0.a.PROPERTY, property = "name", use = InterfaceC1135e0.b.NAME, visible = true)
@InterfaceC1168y({LayoutFlexItemElement.JSON_PROPERTY_ALIGN_SELF, LayoutFlexItemElement.JSON_PROPERTY_GROW, LayoutFlexItemElement.JSON_PROPERTY_MAX_WIDTH, LayoutFlexItemElement.JSON_PROPERTY_MIN_WIDTH, LayoutFlexItemElement.JSON_PROPERTY_SHRINK})
/* loaded from: classes6.dex */
public class LayoutFlexItemElement extends ParentElement {
    public static final String JSON_PROPERTY_ALIGN_SELF = "alignSelf";
    public static final String JSON_PROPERTY_GROW = "grow";
    public static final String JSON_PROPERTY_MAX_WIDTH = "maxWidth";
    public static final String JSON_PROPERTY_MIN_WIDTH = "minWidth";
    public static final String JSON_PROPERTY_SHRINK = "shrink";
    private String alignSelf;
    private Integer grow;
    private String maxWidth;
    private String minWidth;
    private Integer shrink;

    private String toIndentedString(Object obj) {
        return obj == null ? "null" : obj.toString().replace("\n", "\n    ");
    }

    public LayoutFlexItemElement alignSelf(String str) {
        this.alignSelf = str;
        return this;
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.ParentElement, com.expediagroup.p150ui.platform.mojo.protocol.model.Element
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            LayoutFlexItemElement layoutFlexItemElement = (LayoutFlexItemElement) obj;
            if (Objects.equals(this.alignSelf, layoutFlexItemElement.alignSelf) && Objects.equals(this.grow, layoutFlexItemElement.grow) && Objects.equals(this.maxWidth, layoutFlexItemElement.maxWidth) && Objects.equals(this.minWidth, layoutFlexItemElement.minWidth) && Objects.equals(this.shrink, layoutFlexItemElement.shrink) && super.equals(obj)) {
                return true;
            }
        }
        return false;
    }

    @InterfaceC1166w(JSON_PROPERTY_ALIGN_SELF)
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public String getAlignSelf() {
        return this.alignSelf;
    }

    @InterfaceC1166w(JSON_PROPERTY_GROW)
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public Integer getGrow() {
        return this.grow;
    }

    @InterfaceC1166w(JSON_PROPERTY_MAX_WIDTH)
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public String getMaxWidth() {
        return this.maxWidth;
    }

    @InterfaceC1166w(JSON_PROPERTY_MIN_WIDTH)
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public String getMinWidth() {
        return this.minWidth;
    }

    @InterfaceC1166w(JSON_PROPERTY_SHRINK)
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public Integer getShrink() {
        return this.shrink;
    }

    public LayoutFlexItemElement grow(Integer num) {
        this.grow = num;
        return this;
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.ParentElement, com.expediagroup.p150ui.platform.mojo.protocol.model.Element
    public int hashCode() {
        return Objects.hash(this.alignSelf, this.grow, this.maxWidth, this.minWidth, this.shrink, Integer.valueOf(super.hashCode()));
    }

    public LayoutFlexItemElement maxWidth(String str) {
        this.maxWidth = str;
        return this;
    }

    public LayoutFlexItemElement minWidth(String str) {
        this.minWidth = str;
        return this;
    }

    @InterfaceC1166w(JSON_PROPERTY_ALIGN_SELF)
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public void setAlignSelf(String str) {
        this.alignSelf = str;
    }

    @InterfaceC1166w(JSON_PROPERTY_GROW)
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public void setGrow(Integer num) {
        this.grow = num;
    }

    @InterfaceC1166w(JSON_PROPERTY_MAX_WIDTH)
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public void setMaxWidth(String str) {
        this.maxWidth = str;
    }

    @InterfaceC1166w(JSON_PROPERTY_MIN_WIDTH)
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public void setMinWidth(String str) {
        this.minWidth = str;
    }

    @InterfaceC1166w(JSON_PROPERTY_SHRINK)
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public void setShrink(Integer num) {
        this.shrink = num;
    }

    public LayoutFlexItemElement shrink(Integer num) {
        this.shrink = num;
        return this;
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.ParentElement, com.expediagroup.p150ui.platform.mojo.protocol.model.Element
    public String toString() {
        return "class LayoutFlexItemElement {\n    " + toIndentedString(super.toString()) + "\n    alignSelf: " + toIndentedString(this.alignSelf) + "\n    grow: " + toIndentedString(this.grow) + "\n    maxWidth: " + toIndentedString(this.maxWidth) + "\n    minWidth: " + toIndentedString(this.minWidth) + "\n    shrink: " + toIndentedString(this.shrink) + "\n}";
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.ParentElement, com.expediagroup.p150ui.platform.mojo.protocol.model.Element
    /* renamed from: id */
    public LayoutFlexItemElement mo48618id(String str) {
        setId(str);
        return this;
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.ParentElement, com.expediagroup.p150ui.platform.mojo.protocol.model.Element
    public LayoutFlexItemElement key(String str) {
        setKey(str);
        return this;
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.ParentElement, com.expediagroup.p150ui.platform.mojo.protocol.model.Element
    public LayoutFlexItemElement name(String str) {
        setName(str);
        return this;
    }
}
