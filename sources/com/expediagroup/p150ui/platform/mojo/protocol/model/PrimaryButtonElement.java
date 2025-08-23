package com.expediagroup.p150ui.platform.mojo.protocol.model;

import aj3.InterfaceC1135e0;
import aj3.InterfaceC1156p;
import aj3.InterfaceC1160r;
import aj3.InterfaceC1166w;
import aj3.InterfaceC1168y;
import java.util.Objects;

@InterfaceC1156p(allowSetters = true, value = {"name"})
@InterfaceC1135e0(include = InterfaceC1135e0.a.PROPERTY, property = "name", use = InterfaceC1135e0.b.NAME, visible = true)
@InterfaceC1168y({"disabled", "isFullWidth", "size", "tag", "inverse", "action"})
/* loaded from: classes6.dex */
public class PrimaryButtonElement extends ParentElement {
    public static final String JSON_PROPERTY_ACTION = "action";
    public static final String JSON_PROPERTY_DISABLED = "disabled";
    public static final String JSON_PROPERTY_INVERSE = "inverse";
    public static final String JSON_PROPERTY_IS_FULL_WIDTH = "isFullWidth";
    public static final String JSON_PROPERTY_SIZE = "size";
    public static final String JSON_PROPERTY_TAG = "tag";
    private Action action;
    private Boolean disabled;
    private Boolean inverse;
    private Boolean isFullWidth;
    private String size;
    private String tag;

    private String toIndentedString(Object obj) {
        return obj == null ? "null" : obj.toString().replace("\n", "\n    ");
    }

    public PrimaryButtonElement action(Action action) {
        this.action = action;
        return this;
    }

    public PrimaryButtonElement disabled(Boolean bool) {
        this.disabled = bool;
        return this;
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.ParentElement, com.expediagroup.p150ui.platform.mojo.protocol.model.Element
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            PrimaryButtonElement primaryButtonElement = (PrimaryButtonElement) obj;
            if (Objects.equals(this.disabled, primaryButtonElement.disabled) && Objects.equals(this.isFullWidth, primaryButtonElement.isFullWidth) && Objects.equals(this.size, primaryButtonElement.size) && Objects.equals(this.tag, primaryButtonElement.tag) && Objects.equals(this.inverse, primaryButtonElement.inverse) && Objects.equals(this.action, primaryButtonElement.action) && super.equals(obj)) {
                return true;
            }
        }
        return false;
    }

    @InterfaceC1166w("action")
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public Action getAction() {
        return this.action;
    }

    @InterfaceC1166w("disabled")
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public Boolean getDisabled() {
        return this.disabled;
    }

    @InterfaceC1166w("inverse")
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public Boolean getInverse() {
        return this.inverse;
    }

    @InterfaceC1166w("isFullWidth")
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public Boolean getIsFullWidth() {
        return this.isFullWidth;
    }

    @InterfaceC1166w("size")
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public String getSize() {
        return this.size;
    }

    @InterfaceC1166w("tag")
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public String getTag() {
        return this.tag;
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.ParentElement, com.expediagroup.p150ui.platform.mojo.protocol.model.Element
    public int hashCode() {
        return Objects.hash(this.disabled, this.isFullWidth, this.size, this.tag, this.inverse, this.action, Integer.valueOf(super.hashCode()));
    }

    public PrimaryButtonElement inverse(Boolean bool) {
        this.inverse = bool;
        return this;
    }

    public PrimaryButtonElement isFullWidth(Boolean bool) {
        this.isFullWidth = bool;
        return this;
    }

    @InterfaceC1166w("action")
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public void setAction(Action action) {
        this.action = action;
    }

    @InterfaceC1166w("disabled")
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public void setDisabled(Boolean bool) {
        this.disabled = bool;
    }

    @InterfaceC1166w("inverse")
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public void setInverse(Boolean bool) {
        this.inverse = bool;
    }

    @InterfaceC1166w("isFullWidth")
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public void setIsFullWidth(Boolean bool) {
        this.isFullWidth = bool;
    }

    @InterfaceC1166w("size")
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public void setSize(String str) {
        this.size = str;
    }

    @InterfaceC1166w("tag")
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public void setTag(String str) {
        this.tag = str;
    }

    public PrimaryButtonElement size(String str) {
        this.size = str;
        return this;
    }

    public PrimaryButtonElement tag(String str) {
        this.tag = str;
        return this;
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.ParentElement, com.expediagroup.p150ui.platform.mojo.protocol.model.Element
    public String toString() {
        return "class PrimaryButtonElement {\n    " + toIndentedString(super.toString()) + "\n    disabled: " + toIndentedString(this.disabled) + "\n    isFullWidth: " + toIndentedString(this.isFullWidth) + "\n    size: " + toIndentedString(this.size) + "\n    tag: " + toIndentedString(this.tag) + "\n    inverse: " + toIndentedString(this.inverse) + "\n    action: " + toIndentedString(this.action) + "\n}";
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.ParentElement, com.expediagroup.p150ui.platform.mojo.protocol.model.Element
    /* renamed from: id */
    public PrimaryButtonElement mo48618id(String str) {
        setId(str);
        return this;
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.ParentElement, com.expediagroup.p150ui.platform.mojo.protocol.model.Element
    public PrimaryButtonElement key(String str) {
        setKey(str);
        return this;
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.ParentElement, com.expediagroup.p150ui.platform.mojo.protocol.model.Element
    public PrimaryButtonElement name(String str) {
        setName(str);
        return this;
    }
}
