package com.expediagroup.p150ui.platform.mojo.protocol.model;

import aj3.InterfaceC1135e0;
import aj3.InterfaceC1156p;
import aj3.InterfaceC1160r;
import aj3.InterfaceC1166w;
import aj3.InterfaceC1168y;
import java.util.Objects;

@InterfaceC1156p(allowSetters = true, value = {"name"})
@InterfaceC1135e0(include = InterfaceC1135e0.a.PROPERTY, property = "name", use = InterfaceC1135e0.b.NAME, visible = true)
@InterfaceC1168y({TextNodeElement.JSON_PROPERTY_TEXT})
/* loaded from: classes6.dex */
public class TextNodeElement extends Element {
    public static final String JSON_PROPERTY_TEXT = "text";
    private String text;

    private String toIndentedString(Object obj) {
        return obj == null ? "null" : obj.toString().replace("\n", "\n    ");
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.Element
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && getClass() == obj.getClass() && Objects.equals(this.text, ((TextNodeElement) obj).text) && super.equals(obj);
    }

    @InterfaceC1166w(JSON_PROPERTY_TEXT)
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public String getText() {
        return this.text;
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.Element
    public int hashCode() {
        return Objects.hash(this.text, Integer.valueOf(super.hashCode()));
    }

    @InterfaceC1166w(JSON_PROPERTY_TEXT)
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public void setText(String str) {
        this.text = str;
    }

    public TextNodeElement text(String str) {
        this.text = str;
        return this;
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.Element
    public String toString() {
        return "class TextNodeElement {\n    " + toIndentedString(super.toString()) + "\n    text: " + toIndentedString(this.text) + "\n}";
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.Element
    /* renamed from: id */
    public TextNodeElement mo48618id(String str) {
        setId(str);
        return this;
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.Element
    public TextNodeElement key(String str) {
        setKey(str);
        return this;
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.Element
    public TextNodeElement name(String str) {
        setName(str);
        return this;
    }
}
