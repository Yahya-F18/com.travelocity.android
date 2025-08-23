package com.expediagroup.p150ui.platform.mojo.protocol.model;

import aj3.InterfaceC1135e0;
import aj3.InterfaceC1156p;
import aj3.InterfaceC1160r;
import aj3.InterfaceC1166w;
import aj3.InterfaceC1168y;
import java.util.Objects;

@InterfaceC1156p(allowSetters = true, value = {"name"})
@InterfaceC1135e0(include = InterfaceC1135e0.a.PROPERTY, property = "name", use = InterfaceC1135e0.b.NAME, visible = true)
@InterfaceC1168y({IconElement.JSON_PROPERTY_ICON, IconElement.JSON_PROPERTY_ICON_NAME, "title", "description", "size", IconElement.JSON_PROPERTY_SHADOW, IconElement.JSON_PROPERTY_SPOTLIGHT, IconElement.JSON_PROPERTY_SPOTLIGHT_COLOR, IconElement.JSON_PROPERTY_SPOTLIGHT_THEME, "theme", "color"})
/* loaded from: classes6.dex */
public class IconElement extends ParentElement {
    public static final String JSON_PROPERTY_COLOR = "color";
    public static final String JSON_PROPERTY_DESCRIPTION = "description";
    public static final String JSON_PROPERTY_ICON = "icon";
    public static final String JSON_PROPERTY_ICON_NAME = "iconName";
    public static final String JSON_PROPERTY_SHADOW = "shadow";
    public static final String JSON_PROPERTY_SIZE = "size";
    public static final String JSON_PROPERTY_SPOTLIGHT = "spotlight";
    public static final String JSON_PROPERTY_SPOTLIGHT_COLOR = "spotlightColor";
    public static final String JSON_PROPERTY_SPOTLIGHT_THEME = "spotlightTheme";
    public static final String JSON_PROPERTY_THEME = "theme";
    public static final String JSON_PROPERTY_TITLE = "title";
    private String color;
    private String description;
    private String icon;
    private String iconName;
    private Boolean shadow;
    private String size;
    private Boolean spotlight;
    private String spotlightColor;
    private String spotlightTheme;
    private String theme;
    private String title;

    private String toIndentedString(Object obj) {
        return obj == null ? "null" : obj.toString().replace("\n", "\n    ");
    }

    public IconElement color(String str) {
        this.color = str;
        return this;
    }

    public IconElement description(String str) {
        this.description = str;
        return this;
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.ParentElement, com.expediagroup.p150ui.platform.mojo.protocol.model.Element
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            IconElement iconElement = (IconElement) obj;
            if (Objects.equals(this.icon, iconElement.icon) && Objects.equals(this.iconName, iconElement.iconName) && Objects.equals(this.title, iconElement.title) && Objects.equals(this.description, iconElement.description) && Objects.equals(this.size, iconElement.size) && Objects.equals(this.shadow, iconElement.shadow) && Objects.equals(this.spotlight, iconElement.spotlight) && Objects.equals(this.spotlightColor, iconElement.spotlightColor) && Objects.equals(this.spotlightTheme, iconElement.spotlightTheme) && Objects.equals(this.theme, iconElement.theme) && Objects.equals(this.color, iconElement.color) && super.equals(obj)) {
                return true;
            }
        }
        return false;
    }

    @InterfaceC1166w("color")
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public String getColor() {
        return this.color;
    }

    @InterfaceC1166w("description")
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public String getDescription() {
        return this.description;
    }

    @InterfaceC1166w(JSON_PROPERTY_ICON)
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public String getIcon() {
        return this.icon;
    }

    @InterfaceC1166w(JSON_PROPERTY_ICON_NAME)
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public String getIconName() {
        return this.iconName;
    }

    @InterfaceC1166w(JSON_PROPERTY_SHADOW)
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public Boolean getShadow() {
        return this.shadow;
    }

    @InterfaceC1166w("size")
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public String getSize() {
        return this.size;
    }

    @InterfaceC1166w(JSON_PROPERTY_SPOTLIGHT)
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public Boolean getSpotlight() {
        return this.spotlight;
    }

    @InterfaceC1166w(JSON_PROPERTY_SPOTLIGHT_COLOR)
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public String getSpotlightColor() {
        return this.spotlightColor;
    }

    @InterfaceC1166w(JSON_PROPERTY_SPOTLIGHT_THEME)
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public String getSpotlightTheme() {
        return this.spotlightTheme;
    }

    @InterfaceC1166w("theme")
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public String getTheme() {
        return this.theme;
    }

    @InterfaceC1166w("title")
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public String getTitle() {
        return this.title;
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.ParentElement, com.expediagroup.p150ui.platform.mojo.protocol.model.Element
    public int hashCode() {
        return Objects.hash(this.icon, this.iconName, this.title, this.description, this.size, this.shadow, this.spotlight, this.spotlightColor, this.spotlightTheme, this.theme, this.color, Integer.valueOf(super.hashCode()));
    }

    public IconElement icon(String str) {
        this.icon = str;
        return this;
    }

    public IconElement iconName(String str) {
        this.iconName = str;
        return this;
    }

    @InterfaceC1166w("color")
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public void setColor(String str) {
        this.color = str;
    }

    @InterfaceC1166w("description")
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public void setDescription(String str) {
        this.description = str;
    }

    @InterfaceC1166w(JSON_PROPERTY_ICON)
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public void setIcon(String str) {
        this.icon = str;
    }

    @InterfaceC1166w(JSON_PROPERTY_ICON_NAME)
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public void setIconName(String str) {
        this.iconName = str;
    }

    @InterfaceC1166w(JSON_PROPERTY_SHADOW)
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public void setShadow(Boolean bool) {
        this.shadow = bool;
    }

    @InterfaceC1166w("size")
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public void setSize(String str) {
        this.size = str;
    }

    @InterfaceC1166w(JSON_PROPERTY_SPOTLIGHT)
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public void setSpotlight(Boolean bool) {
        this.spotlight = bool;
    }

    @InterfaceC1166w(JSON_PROPERTY_SPOTLIGHT_COLOR)
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public void setSpotlightColor(String str) {
        this.spotlightColor = str;
    }

    @InterfaceC1166w(JSON_PROPERTY_SPOTLIGHT_THEME)
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public void setSpotlightTheme(String str) {
        this.spotlightTheme = str;
    }

    @InterfaceC1166w("theme")
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public void setTheme(String str) {
        this.theme = str;
    }

    @InterfaceC1166w("title")
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public void setTitle(String str) {
        this.title = str;
    }

    public IconElement shadow(Boolean bool) {
        this.shadow = bool;
        return this;
    }

    public IconElement size(String str) {
        this.size = str;
        return this;
    }

    public IconElement spotlight(Boolean bool) {
        this.spotlight = bool;
        return this;
    }

    public IconElement spotlightColor(String str) {
        this.spotlightColor = str;
        return this;
    }

    public IconElement spotlightTheme(String str) {
        this.spotlightTheme = str;
        return this;
    }

    public IconElement theme(String str) {
        this.theme = str;
        return this;
    }

    public IconElement title(String str) {
        this.title = str;
        return this;
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.ParentElement, com.expediagroup.p150ui.platform.mojo.protocol.model.Element
    public String toString() {
        return "class IconElement {\n    " + toIndentedString(super.toString()) + "\n    icon: " + toIndentedString(this.icon) + "\n    iconName: " + toIndentedString(this.iconName) + "\n    title: " + toIndentedString(this.title) + "\n    description: " + toIndentedString(this.description) + "\n    size: " + toIndentedString(this.size) + "\n    shadow: " + toIndentedString(this.shadow) + "\n    spotlight: " + toIndentedString(this.spotlight) + "\n    spotlightColor: " + toIndentedString(this.spotlightColor) + "\n    spotlightTheme: " + toIndentedString(this.spotlightTheme) + "\n    theme: " + toIndentedString(this.theme) + "\n    color: " + toIndentedString(this.color) + "\n}";
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.ParentElement, com.expediagroup.p150ui.platform.mojo.protocol.model.Element
    /* renamed from: id */
    public IconElement mo48618id(String str) {
        setId(str);
        return this;
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.ParentElement, com.expediagroup.p150ui.platform.mojo.protocol.model.Element
    public IconElement key(String str) {
        setKey(str);
        return this;
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.ParentElement, com.expediagroup.p150ui.platform.mojo.protocol.model.Element
    public IconElement name(String str) {
        setName(str);
        return this;
    }
}
