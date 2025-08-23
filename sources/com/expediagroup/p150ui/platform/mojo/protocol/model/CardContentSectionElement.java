package com.expediagroup.p150ui.platform.mojo.protocol.model;

import aj3.InterfaceC1135e0;
import aj3.InterfaceC1156p;
import aj3.InterfaceC1160r;
import aj3.InterfaceC1166w;
import aj3.InterfaceC1168y;
import java.util.Objects;

@InterfaceC1156p(allowSetters = true, value = {"name"})
@InterfaceC1135e0(include = InterfaceC1135e0.a.PROPERTY, property = "name", use = InterfaceC1135e0.b.NAME, visible = true)
@InterfaceC1168y({"border"})
/* loaded from: classes6.dex */
public class CardContentSectionElement extends ParentElement {
    public static final String JSON_PROPERTY_BORDER = "border";
    private String border;

    private String toIndentedString(Object obj) {
        return obj == null ? "null" : obj.toString().replace("\n", "\n    ");
    }

    public CardContentSectionElement border(String str) {
        this.border = str;
        return this;
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.ParentElement, com.expediagroup.p150ui.platform.mojo.protocol.model.Element
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && getClass() == obj.getClass() && Objects.equals(this.border, ((CardContentSectionElement) obj).border) && super.equals(obj);
    }

    @InterfaceC1166w("border")
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public String getBorder() {
        return this.border;
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.ParentElement, com.expediagroup.p150ui.platform.mojo.protocol.model.Element
    public int hashCode() {
        return Objects.hash(this.border, Integer.valueOf(super.hashCode()));
    }

    @InterfaceC1166w("border")
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public void setBorder(String str) {
        this.border = str;
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.ParentElement, com.expediagroup.p150ui.platform.mojo.protocol.model.Element
    public String toString() {
        return "class CardContentSectionElement {\n    " + toIndentedString(super.toString()) + "\n    border: " + toIndentedString(this.border) + "\n}";
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.ParentElement, com.expediagroup.p150ui.platform.mojo.protocol.model.Element
    /* renamed from: id */
    public CardContentSectionElement mo48618id(String str) {
        setId(str);
        return this;
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.ParentElement, com.expediagroup.p150ui.platform.mojo.protocol.model.Element
    public CardContentSectionElement key(String str) {
        setKey(str);
        return this;
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.ParentElement, com.expediagroup.p150ui.platform.mojo.protocol.model.Element
    public CardContentSectionElement name(String str) {
        setName(str);
        return this;
    }
}
