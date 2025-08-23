package com.expediagroup.p150ui.platform.mojo.protocol.model;

import aj3.InterfaceC1135e0;
import aj3.InterfaceC1156p;
import aj3.InterfaceC1160r;
import aj3.InterfaceC1166w;
import aj3.InterfaceC1168y;
import java.util.Objects;

@InterfaceC1156p(allowSetters = true, value = {"name"})
@InterfaceC1135e0(include = InterfaceC1135e0.a.PROPERTY, property = "name", use = InterfaceC1135e0.b.NAME, visible = true)
@InterfaceC1168y({StackElement.JSON_PROPERTY_DIR, "alignment", "spacing"})
/* loaded from: classes6.dex */
public class StackElement extends ParentElement {
    public static final String JSON_PROPERTY_ALIGNMENT = "alignment";
    public static final String JSON_PROPERTY_DIR = "dir";
    public static final String JSON_PROPERTY_SPACING = "spacing";
    private String alignment;
    private String dir;
    private String spacing;

    private String toIndentedString(Object obj) {
        return obj == null ? "null" : obj.toString().replace("\n", "\n    ");
    }

    public StackElement alignment(String str) {
        this.alignment = str;
        return this;
    }

    public StackElement dir(String str) {
        this.dir = str;
        return this;
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.ParentElement, com.expediagroup.p150ui.platform.mojo.protocol.model.Element
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            StackElement stackElement = (StackElement) obj;
            if (Objects.equals(this.dir, stackElement.dir) && Objects.equals(this.alignment, stackElement.alignment) && Objects.equals(this.spacing, stackElement.spacing) && super.equals(obj)) {
                return true;
            }
        }
        return false;
    }

    @InterfaceC1166w("alignment")
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public String getAlignment() {
        return this.alignment;
    }

    @InterfaceC1166w(JSON_PROPERTY_DIR)
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public String getDir() {
        return this.dir;
    }

    @InterfaceC1166w("spacing")
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public String getSpacing() {
        return this.spacing;
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.ParentElement, com.expediagroup.p150ui.platform.mojo.protocol.model.Element
    public int hashCode() {
        return Objects.hash(this.dir, this.alignment, this.spacing, Integer.valueOf(super.hashCode()));
    }

    @InterfaceC1166w("alignment")
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public void setAlignment(String str) {
        this.alignment = str;
    }

    @InterfaceC1166w(JSON_PROPERTY_DIR)
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public void setDir(String str) {
        this.dir = str;
    }

    @InterfaceC1166w("spacing")
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public void setSpacing(String str) {
        this.spacing = str;
    }

    public StackElement spacing(String str) {
        this.spacing = str;
        return this;
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.ParentElement, com.expediagroup.p150ui.platform.mojo.protocol.model.Element
    public String toString() {
        return "class StackElement {\n    " + toIndentedString(super.toString()) + "\n    dir: " + toIndentedString(this.dir) + "\n    alignment: " + toIndentedString(this.alignment) + "\n    spacing: " + toIndentedString(this.spacing) + "\n}";
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.ParentElement, com.expediagroup.p150ui.platform.mojo.protocol.model.Element
    /* renamed from: id */
    public StackElement mo48618id(String str) {
        setId(str);
        return this;
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.ParentElement, com.expediagroup.p150ui.platform.mojo.protocol.model.Element
    public StackElement key(String str) {
        setKey(str);
        return this;
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.ParentElement, com.expediagroup.p150ui.platform.mojo.protocol.model.Element
    public StackElement name(String str) {
        setName(str);
        return this;
    }
}
