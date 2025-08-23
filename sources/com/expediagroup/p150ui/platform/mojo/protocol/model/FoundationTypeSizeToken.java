package com.expediagroup.p150ui.platform.mojo.protocol.model;

import aj3.InterfaceC1160r;
import aj3.InterfaceC1166w;
import aj3.InterfaceC1168y;
import java.util.Objects;

@InterfaceC1168y({"name", "type"})
/* loaded from: classes6.dex */
public class FoundationTypeSizeToken {
    public static final String JSON_PROPERTY_NAME = "name";
    public static final String JSON_PROPERTY_TYPE = "type";
    private String name;
    private String type;

    private String toIndentedString(Object obj) {
        return obj == null ? "null" : obj.toString().replace("\n", "\n    ");
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            FoundationTypeSizeToken foundationTypeSizeToken = (FoundationTypeSizeToken) obj;
            if (Objects.equals(this.name, foundationTypeSizeToken.name) && Objects.equals(this.type, foundationTypeSizeToken.type)) {
                return true;
            }
        }
        return false;
    }

    @InterfaceC1166w("name")
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public String getName() {
        return this.name;
    }

    @InterfaceC1166w("type")
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public String getType() {
        return this.type;
    }

    public int hashCode() {
        return Objects.hash(this.name, this.type);
    }

    public FoundationTypeSizeToken name(String str) {
        this.name = str;
        return this;
    }

    @InterfaceC1166w("name")
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public void setName(String str) {
        this.name = str;
    }

    @InterfaceC1166w("type")
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public void setType(String str) {
        this.type = str;
    }

    public String toString() {
        return "class FoundationTypeSizeToken {\n    name: " + toIndentedString(this.name) + "\n    type: " + toIndentedString(this.type) + "\n}";
    }

    public FoundationTypeSizeToken type(String str) {
        this.type = str;
        return this;
    }
}
