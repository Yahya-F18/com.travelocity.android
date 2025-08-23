package com.expediagroup.p150ui.platform.mojo.protocol.model;

import aj3.InterfaceC1135e0;
import aj3.InterfaceC1156p;
import aj3.InterfaceC1160r;
import aj3.InterfaceC1166w;
import aj3.InterfaceC1168y;
import java.util.Objects;

@InterfaceC1156p(allowSetters = true, value = {"name"})
@InterfaceC1135e0(include = InterfaceC1135e0.a.PROPERTY, property = "name", use = InterfaceC1135e0.b.NAME, visible = true)
@InterfaceC1168y({"webTarget", "accessibilityText", NavigateAction.JSON_PROPERTY_VIEWPORT_TARGET})
/* loaded from: classes6.dex */
public class NavigateAction extends Action {
    public static final String JSON_PROPERTY_ACCESSIBILITY_TEXT = "accessibilityText";
    public static final String JSON_PROPERTY_VIEWPORT_TARGET = "viewportTarget";
    public static final String JSON_PROPERTY_WEB_TARGET = "webTarget";
    private String accessibilityText;
    private String viewportTarget;
    private WebAddress webTarget;

    private String toIndentedString(Object obj) {
        return obj == null ? "null" : obj.toString().replace("\n", "\n    ");
    }

    public NavigateAction accessibilityText(String str) {
        this.accessibilityText = str;
        return this;
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.Action
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            NavigateAction navigateAction = (NavigateAction) obj;
            if (Objects.equals(this.webTarget, navigateAction.webTarget) && Objects.equals(this.accessibilityText, navigateAction.accessibilityText) && Objects.equals(this.viewportTarget, navigateAction.viewportTarget) && super.equals(obj)) {
                return true;
            }
        }
        return false;
    }

    @InterfaceC1166w("accessibilityText")
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public String getAccessibilityText() {
        return this.accessibilityText;
    }

    @InterfaceC1166w(JSON_PROPERTY_VIEWPORT_TARGET)
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public String getViewportTarget() {
        return this.viewportTarget;
    }

    @InterfaceC1166w("webTarget")
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public WebAddress getWebTarget() {
        return this.webTarget;
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.Action
    public int hashCode() {
        return Objects.hash(this.webTarget, this.accessibilityText, this.viewportTarget, Integer.valueOf(super.hashCode()));
    }

    @InterfaceC1166w("accessibilityText")
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public void setAccessibilityText(String str) {
        this.accessibilityText = str;
    }

    @InterfaceC1166w(JSON_PROPERTY_VIEWPORT_TARGET)
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public void setViewportTarget(String str) {
        this.viewportTarget = str;
    }

    @InterfaceC1166w("webTarget")
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public void setWebTarget(WebAddress webAddress) {
        this.webTarget = webAddress;
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.Action
    public String toString() {
        return "class NavigateAction {\n    " + toIndentedString(super.toString()) + "\n    webTarget: " + toIndentedString(this.webTarget) + "\n    accessibilityText: " + toIndentedString(this.accessibilityText) + "\n    viewportTarget: " + toIndentedString(this.viewportTarget) + "\n}";
    }

    public NavigateAction viewportTarget(String str) {
        this.viewportTarget = str;
        return this;
    }

    public NavigateAction webTarget(WebAddress webAddress) {
        this.webTarget = webAddress;
        return this;
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.Action
    public NavigateAction name(String str) {
        setName(str);
        return this;
    }
}
