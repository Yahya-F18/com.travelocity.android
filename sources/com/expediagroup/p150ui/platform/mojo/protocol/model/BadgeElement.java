package com.expediagroup.p150ui.platform.mojo.protocol.model;

import aj3.InterfaceC1135e0;
import aj3.InterfaceC1156p;
import aj3.InterfaceC1160r;
import aj3.InterfaceC1166w;
import aj3.InterfaceC1168y;
import java.util.Objects;

@InterfaceC1156p(allowSetters = true, value = {"name"})
@InterfaceC1135e0(include = InterfaceC1135e0.a.PROPERTY, property = "name", use = InterfaceC1135e0.b.NAME, visible = true)
@InterfaceC1168y({"backgroundColor", "description", "size", "backgroundTheme"})
/* loaded from: classes6.dex */
public class BadgeElement extends ParentElement {
    public static final String JSON_PROPERTY_BACKGROUND_COLOR = "backgroundColor";
    public static final String JSON_PROPERTY_BACKGROUND_THEME = "backgroundTheme";
    public static final String JSON_PROPERTY_DESCRIPTION = "description";
    public static final String JSON_PROPERTY_SIZE = "size";
    private String backgroundColor;
    private String backgroundTheme;
    private String description;
    private String size;

    private String toIndentedString(Object obj) {
        return obj == null ? "null" : obj.toString().replace("\n", "\n    ");
    }

    public BadgeElement backgroundColor(String str) {
        this.backgroundColor = str;
        return this;
    }

    public BadgeElement backgroundTheme(String str) {
        this.backgroundTheme = str;
        return this;
    }

    public BadgeElement description(String str) {
        this.description = str;
        return this;
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.ParentElement, com.expediagroup.p150ui.platform.mojo.protocol.model.Element
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            BadgeElement badgeElement = (BadgeElement) obj;
            if (Objects.equals(this.backgroundColor, badgeElement.backgroundColor) && Objects.equals(this.description, badgeElement.description) && Objects.equals(this.size, badgeElement.size) && Objects.equals(this.backgroundTheme, badgeElement.backgroundTheme) && super.equals(obj)) {
                return true;
            }
        }
        return false;
    }

    @InterfaceC1166w("backgroundColor")
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public String getBackgroundColor() {
        return this.backgroundColor;
    }

    @InterfaceC1166w("backgroundTheme")
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public String getBackgroundTheme() {
        return this.backgroundTheme;
    }

    @InterfaceC1166w("description")
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public String getDescription() {
        return this.description;
    }

    @InterfaceC1166w("size")
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public String getSize() {
        return this.size;
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.ParentElement, com.expediagroup.p150ui.platform.mojo.protocol.model.Element
    public int hashCode() {
        return Objects.hash(this.backgroundColor, this.description, this.size, this.backgroundTheme, Integer.valueOf(super.hashCode()));
    }

    @InterfaceC1166w("backgroundColor")
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public void setBackgroundColor(String str) {
        this.backgroundColor = str;
    }

    @InterfaceC1166w("backgroundTheme")
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public void setBackgroundTheme(String str) {
        this.backgroundTheme = str;
    }

    @InterfaceC1166w("description")
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public void setDescription(String str) {
        this.description = str;
    }

    @InterfaceC1166w("size")
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public void setSize(String str) {
        this.size = str;
    }

    public BadgeElement size(String str) {
        this.size = str;
        return this;
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.ParentElement, com.expediagroup.p150ui.platform.mojo.protocol.model.Element
    public String toString() {
        return "class BadgeElement {\n    " + toIndentedString(super.toString()) + "\n    backgroundColor: " + toIndentedString(this.backgroundColor) + "\n    description: " + toIndentedString(this.description) + "\n    size: " + toIndentedString(this.size) + "\n    backgroundTheme: " + toIndentedString(this.backgroundTheme) + "\n}";
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.ParentElement, com.expediagroup.p150ui.platform.mojo.protocol.model.Element
    /* renamed from: id */
    public BadgeElement mo48618id(String str) {
        setId(str);
        return this;
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.ParentElement, com.expediagroup.p150ui.platform.mojo.protocol.model.Element
    public BadgeElement key(String str) {
        setKey(str);
        return this;
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.ParentElement, com.expediagroup.p150ui.platform.mojo.protocol.model.Element
    public BadgeElement name(String str) {
        setName(str);
        return this;
    }
}
