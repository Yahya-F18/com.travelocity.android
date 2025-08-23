package com.expediagroup.p150ui.platform.mojo.protocol.model;

import aj3.InterfaceC1135e0;
import aj3.InterfaceC1156p;
import aj3.InterfaceC1160r;
import aj3.InterfaceC1166w;
import aj3.InterfaceC1168y;
import java.util.Objects;

@InterfaceC1156p(allowSetters = true, value = {"name"})
@InterfaceC1135e0(include = InterfaceC1135e0.a.PROPERTY, property = "name", use = InterfaceC1135e0.b.NAME, visible = true)
@InterfaceC1168y({LayoutFlexElement.JSON_PROPERTY_DIRECTION, LayoutFlexElement.JSON_PROPERTY_WRAP, LayoutFlexElement.JSON_PROPERTY_ALIGN_CONTENT, LayoutFlexElement.JSON_PROPERTY_ALIGN_ITEMS, "blockSize", LayoutFlexElement.JSON_PROPERTY_JUSTIFY_CONTENT, LayoutFlexElement.JSON_PROPERTY_SPACE, "tag"})
/* loaded from: classes6.dex */
public class LayoutFlexElement extends ParentElement {
    public static final String JSON_PROPERTY_ALIGN_CONTENT = "alignContent";
    public static final String JSON_PROPERTY_ALIGN_ITEMS = "alignItems";
    public static final String JSON_PROPERTY_BLOCK_SIZE = "blockSize";
    public static final String JSON_PROPERTY_DIRECTION = "direction";
    public static final String JSON_PROPERTY_JUSTIFY_CONTENT = "justifyContent";
    public static final String JSON_PROPERTY_SPACE = "space";
    public static final String JSON_PROPERTY_TAG = "tag";
    public static final String JSON_PROPERTY_WRAP = "wrap";
    private String alignContent;
    private String alignItems;
    private String blockSize;
    private String direction;
    private String justifyContent;
    private String space;
    private String tag;
    private String wrap;

    private String toIndentedString(Object obj) {
        return obj == null ? "null" : obj.toString().replace("\n", "\n    ");
    }

    public LayoutFlexElement alignContent(String str) {
        this.alignContent = str;
        return this;
    }

    public LayoutFlexElement alignItems(String str) {
        this.alignItems = str;
        return this;
    }

    public LayoutFlexElement blockSize(String str) {
        this.blockSize = str;
        return this;
    }

    public LayoutFlexElement direction(String str) {
        this.direction = str;
        return this;
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.ParentElement, com.expediagroup.p150ui.platform.mojo.protocol.model.Element
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            LayoutFlexElement layoutFlexElement = (LayoutFlexElement) obj;
            if (Objects.equals(this.direction, layoutFlexElement.direction) && Objects.equals(this.wrap, layoutFlexElement.wrap) && Objects.equals(this.alignContent, layoutFlexElement.alignContent) && Objects.equals(this.alignItems, layoutFlexElement.alignItems) && Objects.equals(this.blockSize, layoutFlexElement.blockSize) && Objects.equals(this.justifyContent, layoutFlexElement.justifyContent) && Objects.equals(this.space, layoutFlexElement.space) && Objects.equals(this.tag, layoutFlexElement.tag) && super.equals(obj)) {
                return true;
            }
        }
        return false;
    }

    @InterfaceC1166w(JSON_PROPERTY_ALIGN_CONTENT)
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public String getAlignContent() {
        return this.alignContent;
    }

    @InterfaceC1166w(JSON_PROPERTY_ALIGN_ITEMS)
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public String getAlignItems() {
        return this.alignItems;
    }

    @InterfaceC1166w("blockSize")
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public String getBlockSize() {
        return this.blockSize;
    }

    @InterfaceC1166w(JSON_PROPERTY_DIRECTION)
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public String getDirection() {
        return this.direction;
    }

    @InterfaceC1166w(JSON_PROPERTY_JUSTIFY_CONTENT)
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public String getJustifyContent() {
        return this.justifyContent;
    }

    @InterfaceC1166w(JSON_PROPERTY_SPACE)
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public String getSpace() {
        return this.space;
    }

    @InterfaceC1166w("tag")
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public String getTag() {
        return this.tag;
    }

    @InterfaceC1166w(JSON_PROPERTY_WRAP)
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public String getWrap() {
        return this.wrap;
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.ParentElement, com.expediagroup.p150ui.platform.mojo.protocol.model.Element
    public int hashCode() {
        return Objects.hash(this.direction, this.wrap, this.alignContent, this.alignItems, this.blockSize, this.justifyContent, this.space, this.tag, Integer.valueOf(super.hashCode()));
    }

    public LayoutFlexElement justifyContent(String str) {
        this.justifyContent = str;
        return this;
    }

    @InterfaceC1166w(JSON_PROPERTY_ALIGN_CONTENT)
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public void setAlignContent(String str) {
        this.alignContent = str;
    }

    @InterfaceC1166w(JSON_PROPERTY_ALIGN_ITEMS)
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public void setAlignItems(String str) {
        this.alignItems = str;
    }

    @InterfaceC1166w("blockSize")
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public void setBlockSize(String str) {
        this.blockSize = str;
    }

    @InterfaceC1166w(JSON_PROPERTY_DIRECTION)
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public void setDirection(String str) {
        this.direction = str;
    }

    @InterfaceC1166w(JSON_PROPERTY_JUSTIFY_CONTENT)
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public void setJustifyContent(String str) {
        this.justifyContent = str;
    }

    @InterfaceC1166w(JSON_PROPERTY_SPACE)
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public void setSpace(String str) {
        this.space = str;
    }

    @InterfaceC1166w("tag")
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public void setTag(String str) {
        this.tag = str;
    }

    @InterfaceC1166w(JSON_PROPERTY_WRAP)
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public void setWrap(String str) {
        this.wrap = str;
    }

    public LayoutFlexElement space(String str) {
        this.space = str;
        return this;
    }

    public LayoutFlexElement tag(String str) {
        this.tag = str;
        return this;
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.ParentElement, com.expediagroup.p150ui.platform.mojo.protocol.model.Element
    public String toString() {
        return "class LayoutFlexElement {\n    " + toIndentedString(super.toString()) + "\n    direction: " + toIndentedString(this.direction) + "\n    wrap: " + toIndentedString(this.wrap) + "\n    alignContent: " + toIndentedString(this.alignContent) + "\n    alignItems: " + toIndentedString(this.alignItems) + "\n    blockSize: " + toIndentedString(this.blockSize) + "\n    justifyContent: " + toIndentedString(this.justifyContent) + "\n    space: " + toIndentedString(this.space) + "\n    tag: " + toIndentedString(this.tag) + "\n}";
    }

    public LayoutFlexElement wrap(String str) {
        this.wrap = str;
        return this;
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.ParentElement, com.expediagroup.p150ui.platform.mojo.protocol.model.Element
    /* renamed from: id */
    public LayoutFlexElement mo48618id(String str) {
        setId(str);
        return this;
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.ParentElement, com.expediagroup.p150ui.platform.mojo.protocol.model.Element
    public LayoutFlexElement key(String str) {
        setKey(str);
        return this;
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.ParentElement, com.expediagroup.p150ui.platform.mojo.protocol.model.Element
    public LayoutFlexElement name(String str) {
        setName(str);
        return this;
    }
}
