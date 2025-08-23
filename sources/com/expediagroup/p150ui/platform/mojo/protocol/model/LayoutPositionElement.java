package com.expediagroup.p150ui.platform.mojo.protocol.model;

import aj3.InterfaceC1135e0;
import aj3.InterfaceC1156p;
import aj3.InterfaceC1160r;
import aj3.InterfaceC1166w;
import aj3.InterfaceC1168y;
import java.util.Objects;

@InterfaceC1156p(allowSetters = true, value = {"name"})
@InterfaceC1135e0(include = InterfaceC1135e0.a.PROPERTY, property = "name", use = InterfaceC1135e0.b.NAME, visible = true)
@InterfaceC1168y({LayoutPositionElement.JSON_PROPERTY_BLOCK_AXIS_ALIGNMENT, LayoutPositionElement.JSON_PROPERTY_INLINE_AXIS_ALIGNMENT, LayoutPositionElement.JSON_PROPERTY_BLOCK_AXIS_OFFSET, LayoutPositionElement.JSON_PROPERTY_INLINE_AXIS_OFFSET})
/* loaded from: classes6.dex */
public class LayoutPositionElement extends ParentElement {
    public static final String JSON_PROPERTY_BLOCK_AXIS_ALIGNMENT = "blockAxisAlignment";
    public static final String JSON_PROPERTY_BLOCK_AXIS_OFFSET = "blockAxisOffset";
    public static final String JSON_PROPERTY_INLINE_AXIS_ALIGNMENT = "inlineAxisAlignment";
    public static final String JSON_PROPERTY_INLINE_AXIS_OFFSET = "inlineAxisOffset";
    private String blockAxisAlignment;
    private Integer blockAxisOffset;
    private String inlineAxisAlignment;
    private Integer inlineAxisOffset;

    private String toIndentedString(Object obj) {
        return obj == null ? "null" : obj.toString().replace("\n", "\n    ");
    }

    public LayoutPositionElement blockAxisAlignment(String str) {
        this.blockAxisAlignment = str;
        return this;
    }

    public LayoutPositionElement blockAxisOffset(Integer num) {
        this.blockAxisOffset = num;
        return this;
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.ParentElement, com.expediagroup.p150ui.platform.mojo.protocol.model.Element
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            LayoutPositionElement layoutPositionElement = (LayoutPositionElement) obj;
            if (Objects.equals(this.blockAxisAlignment, layoutPositionElement.blockAxisAlignment) && Objects.equals(this.inlineAxisAlignment, layoutPositionElement.inlineAxisAlignment) && Objects.equals(this.blockAxisOffset, layoutPositionElement.blockAxisOffset) && Objects.equals(this.inlineAxisOffset, layoutPositionElement.inlineAxisOffset) && super.equals(obj)) {
                return true;
            }
        }
        return false;
    }

    @InterfaceC1166w(JSON_PROPERTY_BLOCK_AXIS_ALIGNMENT)
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public String getBlockAxisAlignment() {
        return this.blockAxisAlignment;
    }

    @InterfaceC1166w(JSON_PROPERTY_BLOCK_AXIS_OFFSET)
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public Integer getBlockAxisOffset() {
        return this.blockAxisOffset;
    }

    @InterfaceC1166w(JSON_PROPERTY_INLINE_AXIS_ALIGNMENT)
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public String getInlineAxisAlignment() {
        return this.inlineAxisAlignment;
    }

    @InterfaceC1166w(JSON_PROPERTY_INLINE_AXIS_OFFSET)
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public Integer getInlineAxisOffset() {
        return this.inlineAxisOffset;
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.ParentElement, com.expediagroup.p150ui.platform.mojo.protocol.model.Element
    public int hashCode() {
        return Objects.hash(this.blockAxisAlignment, this.inlineAxisAlignment, this.blockAxisOffset, this.inlineAxisOffset, Integer.valueOf(super.hashCode()));
    }

    public LayoutPositionElement inlineAxisAlignment(String str) {
        this.inlineAxisAlignment = str;
        return this;
    }

    public LayoutPositionElement inlineAxisOffset(Integer num) {
        this.inlineAxisOffset = num;
        return this;
    }

    @InterfaceC1166w(JSON_PROPERTY_BLOCK_AXIS_ALIGNMENT)
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public void setBlockAxisAlignment(String str) {
        this.blockAxisAlignment = str;
    }

    @InterfaceC1166w(JSON_PROPERTY_BLOCK_AXIS_OFFSET)
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public void setBlockAxisOffset(Integer num) {
        this.blockAxisOffset = num;
    }

    @InterfaceC1166w(JSON_PROPERTY_INLINE_AXIS_ALIGNMENT)
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public void setInlineAxisAlignment(String str) {
        this.inlineAxisAlignment = str;
    }

    @InterfaceC1166w(JSON_PROPERTY_INLINE_AXIS_OFFSET)
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public void setInlineAxisOffset(Integer num) {
        this.inlineAxisOffset = num;
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.ParentElement, com.expediagroup.p150ui.platform.mojo.protocol.model.Element
    public String toString() {
        return "class LayoutPositionElement {\n    " + toIndentedString(super.toString()) + "\n    blockAxisAlignment: " + toIndentedString(this.blockAxisAlignment) + "\n    inlineAxisAlignment: " + toIndentedString(this.inlineAxisAlignment) + "\n    blockAxisOffset: " + toIndentedString(this.blockAxisOffset) + "\n    inlineAxisOffset: " + toIndentedString(this.inlineAxisOffset) + "\n}";
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.ParentElement, com.expediagroup.p150ui.platform.mojo.protocol.model.Element
    /* renamed from: id */
    public LayoutPositionElement mo48618id(String str) {
        setId(str);
        return this;
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.ParentElement, com.expediagroup.p150ui.platform.mojo.protocol.model.Element
    public LayoutPositionElement key(String str) {
        setKey(str);
        return this;
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.ParentElement, com.expediagroup.p150ui.platform.mojo.protocol.model.Element
    public LayoutPositionElement name(String str) {
        setName(str);
        return this;
    }
}
