package com.expediagroup.p150ui.platform.mojo.protocol.model;

import aj3.InterfaceC1135e0;
import aj3.InterfaceC1156p;
import aj3.InterfaceC1160r;
import aj3.InterfaceC1166w;
import aj3.InterfaceC1168y;
import java.util.Objects;

@InterfaceC1156p(allowSetters = true, value = {"name"})
@InterfaceC1135e0(include = InterfaceC1135e0.a.PROPERTY, property = "name", use = InterfaceC1135e0.b.NAME, visible = true)
@InterfaceC1168y({ThemeElement.JSON_PROPERTY_LIGHT, ThemeElement.JSON_PROPERTY_DARK})
/* loaded from: classes6.dex */
public class ThemeElement extends ParentElement {
    public static final String JSON_PROPERTY_DARK = "dark";
    public static final String JSON_PROPERTY_LIGHT = "light";
    private String dark;
    private String light;

    private String toIndentedString(Object obj) {
        return obj == null ? "null" : obj.toString().replace("\n", "\n    ");
    }

    public ThemeElement dark(String str) {
        this.dark = str;
        return this;
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.ParentElement, com.expediagroup.p150ui.platform.mojo.protocol.model.Element
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            ThemeElement themeElement = (ThemeElement) obj;
            if (Objects.equals(this.light, themeElement.light) && Objects.equals(this.dark, themeElement.dark) && super.equals(obj)) {
                return true;
            }
        }
        return false;
    }

    @InterfaceC1166w(JSON_PROPERTY_DARK)
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public String getDark() {
        return this.dark;
    }

    @InterfaceC1166w(JSON_PROPERTY_LIGHT)
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public String getLight() {
        return this.light;
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.ParentElement, com.expediagroup.p150ui.platform.mojo.protocol.model.Element
    public int hashCode() {
        return Objects.hash(this.light, this.dark, Integer.valueOf(super.hashCode()));
    }

    public ThemeElement light(String str) {
        this.light = str;
        return this;
    }

    @InterfaceC1166w(JSON_PROPERTY_DARK)
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public void setDark(String str) {
        this.dark = str;
    }

    @InterfaceC1166w(JSON_PROPERTY_LIGHT)
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public void setLight(String str) {
        this.light = str;
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.ParentElement, com.expediagroup.p150ui.platform.mojo.protocol.model.Element
    public String toString() {
        return "class ThemeElement {\n    " + toIndentedString(super.toString()) + "\n    light: " + toIndentedString(this.light) + "\n    dark: " + toIndentedString(this.dark) + "\n}";
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.ParentElement, com.expediagroup.p150ui.platform.mojo.protocol.model.Element
    /* renamed from: id */
    public ThemeElement mo48618id(String str) {
        setId(str);
        return this;
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.ParentElement, com.expediagroup.p150ui.platform.mojo.protocol.model.Element
    public ThemeElement key(String str) {
        setKey(str);
        return this;
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.ParentElement, com.expediagroup.p150ui.platform.mojo.protocol.model.Element
    public ThemeElement name(String str) {
        setName(str);
        return this;
    }
}
