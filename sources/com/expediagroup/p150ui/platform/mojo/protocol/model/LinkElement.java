package com.expediagroup.p150ui.platform.mojo.protocol.model;

import aj3.InterfaceC1135e0;
import aj3.InterfaceC1156p;
import aj3.InterfaceC1160r;
import aj3.InterfaceC1166w;
import aj3.InterfaceC1168y;
import java.util.Objects;

@InterfaceC1156p(allowSetters = true, value = {"name"})
@InterfaceC1135e0(include = InterfaceC1135e0.a.PROPERTY, property = "name", use = InterfaceC1135e0.b.NAME, visible = true)
@InterfaceC1168y({"action", "align", "theme", "size", "inline", LinkElement.JSON_PROPERTY_NO_WRAP, "disabled", "webTarget"})
/* loaded from: classes6.dex */
public class LinkElement extends ParentElement {
    public static final String JSON_PROPERTY_ACTION = "action";
    public static final String JSON_PROPERTY_ALIGN = "align";
    public static final String JSON_PROPERTY_DISABLED = "disabled";
    public static final String JSON_PROPERTY_INLINE = "inline";
    public static final String JSON_PROPERTY_NO_WRAP = "noWrap";
    public static final String JSON_PROPERTY_SIZE = "size";
    public static final String JSON_PROPERTY_THEME = "theme";
    public static final String JSON_PROPERTY_WEB_TARGET = "webTarget";
    private Action action;
    private String align;
    private Boolean disabled;
    private Boolean inline;
    private Boolean noWrap;
    private String size;
    private String theme;
    private WebAddress webTarget;

    private String toIndentedString(Object obj) {
        return obj == null ? "null" : obj.toString().replace("\n", "\n    ");
    }

    public LinkElement action(Action action) {
        this.action = action;
        return this;
    }

    public LinkElement align(String str) {
        this.align = str;
        return this;
    }

    public LinkElement disabled(Boolean bool) {
        this.disabled = bool;
        return this;
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.ParentElement, com.expediagroup.p150ui.platform.mojo.protocol.model.Element
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            LinkElement linkElement = (LinkElement) obj;
            if (Objects.equals(this.action, linkElement.action) && Objects.equals(this.align, linkElement.align) && Objects.equals(this.theme, linkElement.theme) && Objects.equals(this.size, linkElement.size) && Objects.equals(this.inline, linkElement.inline) && Objects.equals(this.noWrap, linkElement.noWrap) && Objects.equals(this.disabled, linkElement.disabled) && Objects.equals(this.webTarget, linkElement.webTarget) && super.equals(obj)) {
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

    @InterfaceC1166w("align")
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public String getAlign() {
        return this.align;
    }

    @InterfaceC1166w("disabled")
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public Boolean getDisabled() {
        return this.disabled;
    }

    @InterfaceC1166w("inline")
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public Boolean getInline() {
        return this.inline;
    }

    @InterfaceC1166w(JSON_PROPERTY_NO_WRAP)
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public Boolean getNoWrap() {
        return this.noWrap;
    }

    @InterfaceC1166w("size")
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public String getSize() {
        return this.size;
    }

    @InterfaceC1166w("theme")
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public String getTheme() {
        return this.theme;
    }

    @InterfaceC1166w("webTarget")
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public WebAddress getWebTarget() {
        return this.webTarget;
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.ParentElement, com.expediagroup.p150ui.platform.mojo.protocol.model.Element
    public int hashCode() {
        return Objects.hash(this.action, this.align, this.theme, this.size, this.inline, this.noWrap, this.disabled, this.webTarget, Integer.valueOf(super.hashCode()));
    }

    public LinkElement inline(Boolean bool) {
        this.inline = bool;
        return this;
    }

    public LinkElement noWrap(Boolean bool) {
        this.noWrap = bool;
        return this;
    }

    @InterfaceC1166w("action")
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public void setAction(Action action) {
        this.action = action;
    }

    @InterfaceC1166w("align")
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public void setAlign(String str) {
        this.align = str;
    }

    @InterfaceC1166w("disabled")
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public void setDisabled(Boolean bool) {
        this.disabled = bool;
    }

    @InterfaceC1166w("inline")
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public void setInline(Boolean bool) {
        this.inline = bool;
    }

    @InterfaceC1166w(JSON_PROPERTY_NO_WRAP)
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public void setNoWrap(Boolean bool) {
        this.noWrap = bool;
    }

    @InterfaceC1166w("size")
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public void setSize(String str) {
        this.size = str;
    }

    @InterfaceC1166w("theme")
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public void setTheme(String str) {
        this.theme = str;
    }

    @InterfaceC1166w("webTarget")
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public void setWebTarget(WebAddress webAddress) {
        this.webTarget = webAddress;
    }

    public LinkElement size(String str) {
        this.size = str;
        return this;
    }

    public LinkElement theme(String str) {
        this.theme = str;
        return this;
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.ParentElement, com.expediagroup.p150ui.platform.mojo.protocol.model.Element
    public String toString() {
        return "class LinkElement {\n    " + toIndentedString(super.toString()) + "\n    action: " + toIndentedString(this.action) + "\n    align: " + toIndentedString(this.align) + "\n    theme: " + toIndentedString(this.theme) + "\n    size: " + toIndentedString(this.size) + "\n    inline: " + toIndentedString(this.inline) + "\n    noWrap: " + toIndentedString(this.noWrap) + "\n    disabled: " + toIndentedString(this.disabled) + "\n    webTarget: " + toIndentedString(this.webTarget) + "\n}";
    }

    public LinkElement webTarget(WebAddress webAddress) {
        this.webTarget = webAddress;
        return this;
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.ParentElement, com.expediagroup.p150ui.platform.mojo.protocol.model.Element
    /* renamed from: id */
    public LinkElement mo48618id(String str) {
        setId(str);
        return this;
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.ParentElement, com.expediagroup.p150ui.platform.mojo.protocol.model.Element
    public LinkElement key(String str) {
        setKey(str);
        return this;
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.ParentElement, com.expediagroup.p150ui.platform.mojo.protocol.model.Element
    public LinkElement name(String str) {
        setName(str);
        return this;
    }
}
