package com.expediagroup.p150ui.platform.mojo.protocol.model;

import aj3.InterfaceC1135e0;
import aj3.InterfaceC1156p;
import aj3.InterfaceC1160r;
import aj3.InterfaceC1166w;
import aj3.InterfaceC1168y;
import java.util.Objects;

@InterfaceC1156p(allowSetters = true, value = {"name"})
@InterfaceC1135e0(include = InterfaceC1135e0.a.PROPERTY, property = "name", use = InterfaceC1135e0.b.NAME, visible = true)
@InterfaceC1168y({"url", MarkElement.JSON_PROPERTY_DARK_THEME_URL, "description", "size"})
/* loaded from: classes6.dex */
public class MarkElement extends Element {
    public static final String JSON_PROPERTY_DARK_THEME_URL = "darkThemeUrl";
    public static final String JSON_PROPERTY_DESCRIPTION = "description";
    public static final String JSON_PROPERTY_SIZE = "size";
    public static final String JSON_PROPERTY_URL = "url";
    private String darkThemeUrl;
    private String description;
    private Integer size;
    private String url;

    private String toIndentedString(Object obj) {
        return obj == null ? "null" : obj.toString().replace("\n", "\n    ");
    }

    public MarkElement darkThemeUrl(String str) {
        this.darkThemeUrl = str;
        return this;
    }

    public MarkElement description(String str) {
        this.description = str;
        return this;
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.Element
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            MarkElement markElement = (MarkElement) obj;
            if (Objects.equals(this.url, markElement.url) && Objects.equals(this.darkThemeUrl, markElement.darkThemeUrl) && Objects.equals(this.description, markElement.description) && Objects.equals(this.size, markElement.size) && super.equals(obj)) {
                return true;
            }
        }
        return false;
    }

    @InterfaceC1166w(JSON_PROPERTY_DARK_THEME_URL)
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public String getDarkThemeUrl() {
        return this.darkThemeUrl;
    }

    @InterfaceC1166w("description")
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public String getDescription() {
        return this.description;
    }

    @InterfaceC1166w("size")
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public Integer getSize() {
        return this.size;
    }

    @InterfaceC1166w("url")
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public String getUrl() {
        return this.url;
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.Element
    public int hashCode() {
        return Objects.hash(this.url, this.darkThemeUrl, this.description, this.size, Integer.valueOf(super.hashCode()));
    }

    @InterfaceC1166w(JSON_PROPERTY_DARK_THEME_URL)
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public void setDarkThemeUrl(String str) {
        this.darkThemeUrl = str;
    }

    @InterfaceC1166w("description")
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public void setDescription(String str) {
        this.description = str;
    }

    @InterfaceC1166w("size")
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public void setSize(Integer num) {
        this.size = num;
    }

    @InterfaceC1166w("url")
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public void setUrl(String str) {
        this.url = str;
    }

    public MarkElement size(Integer num) {
        this.size = num;
        return this;
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.Element
    public String toString() {
        return "class MarkElement {\n    " + toIndentedString(super.toString()) + "\n    url: " + toIndentedString(this.url) + "\n    darkThemeUrl: " + toIndentedString(this.darkThemeUrl) + "\n    description: " + toIndentedString(this.description) + "\n    size: " + toIndentedString(this.size) + "\n}";
    }

    public MarkElement url(String str) {
        this.url = str;
        return this;
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.Element
    /* renamed from: id */
    public MarkElement mo48618id(String str) {
        setId(str);
        return this;
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.Element
    public MarkElement key(String str) {
        setKey(str);
        return this;
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.Element
    public MarkElement name(String str) {
        setName(str);
        return this;
    }
}
