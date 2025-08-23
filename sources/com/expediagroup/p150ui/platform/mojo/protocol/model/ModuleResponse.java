package com.expediagroup.p150ui.platform.mojo.protocol.model;

import aj3.InterfaceC1160r;
import aj3.InterfaceC1166w;
import aj3.InterfaceC1168y;
import java.util.Objects;

@InterfaceC1168y({ModuleResponse.JSON_PROPERTY_ELEMENT})
/* loaded from: classes6.dex */
public class ModuleResponse {
    public static final String JSON_PROPERTY_ELEMENT = "element";
    private Element element;

    private String toIndentedString(Object obj) {
        return obj == null ? "null" : obj.toString().replace("\n", "\n    ");
    }

    public ModuleResponse element(Element element) {
        this.element = element;
        return this;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return Objects.equals(this.element, ((ModuleResponse) obj).element);
    }

    @InterfaceC1166w(JSON_PROPERTY_ELEMENT)
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public Element getElement() {
        return this.element;
    }

    public int hashCode() {
        return Objects.hash(this.element);
    }

    @InterfaceC1166w(JSON_PROPERTY_ELEMENT)
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public void setElement(Element element) {
        this.element = element;
    }

    public String toString() {
        return "class ModuleResponse {\n    element: " + toIndentedString(this.element) + "\n}";
    }
}
