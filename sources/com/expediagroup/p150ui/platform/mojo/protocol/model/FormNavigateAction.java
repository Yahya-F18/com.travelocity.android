package com.expediagroup.p150ui.platform.mojo.protocol.model;

import aj3.InterfaceC1135e0;
import aj3.InterfaceC1156p;
import aj3.InterfaceC1160r;
import aj3.InterfaceC1166w;
import aj3.InterfaceC1168y;
import java.util.Objects;

@InterfaceC1156p(allowSetters = true, value = {"name"})
@InterfaceC1135e0(include = InterfaceC1135e0.a.PROPERTY, property = "name", use = InterfaceC1135e0.b.NAME, visible = true)
@InterfaceC1168y({"webTarget", FormNavigateAction.JSON_PROPERTY_TEMPLATE_TARGET})
/* loaded from: classes6.dex */
public class FormNavigateAction extends Action {
    public static final String JSON_PROPERTY_TEMPLATE_TARGET = "templateTarget";
    public static final String JSON_PROPERTY_WEB_TARGET = "webTarget";
    private String templateTarget;
    private WebAddress webTarget;

    private String toIndentedString(Object obj) {
        return obj == null ? "null" : obj.toString().replace("\n", "\n    ");
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.Action
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            FormNavigateAction formNavigateAction = (FormNavigateAction) obj;
            if (Objects.equals(this.webTarget, formNavigateAction.webTarget) && Objects.equals(this.templateTarget, formNavigateAction.templateTarget) && super.equals(obj)) {
                return true;
            }
        }
        return false;
    }

    @InterfaceC1166w(JSON_PROPERTY_TEMPLATE_TARGET)
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public String getTemplateTarget() {
        return this.templateTarget;
    }

    @InterfaceC1166w("webTarget")
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public WebAddress getWebTarget() {
        return this.webTarget;
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.Action
    public int hashCode() {
        return Objects.hash(this.webTarget, this.templateTarget, Integer.valueOf(super.hashCode()));
    }

    @InterfaceC1166w(JSON_PROPERTY_TEMPLATE_TARGET)
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public void setTemplateTarget(String str) {
        this.templateTarget = str;
    }

    @InterfaceC1166w("webTarget")
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public void setWebTarget(WebAddress webAddress) {
        this.webTarget = webAddress;
    }

    public FormNavigateAction templateTarget(String str) {
        this.templateTarget = str;
        return this;
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.Action
    public String toString() {
        return "class FormNavigateAction {\n    " + toIndentedString(super.toString()) + "\n    webTarget: " + toIndentedString(this.webTarget) + "\n    templateTarget: " + toIndentedString(this.templateTarget) + "\n}";
    }

    public FormNavigateAction webTarget(WebAddress webAddress) {
        this.webTarget = webAddress;
        return this;
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.Action
    public FormNavigateAction name(String str) {
        setName(str);
        return this;
    }
}
