package com.expediagroup.p150ui.platform.mojo.protocol.model;

import aj3.InterfaceC1160r;
import aj3.InterfaceC1166w;
import aj3.InterfaceC1168y;
import java.util.Objects;

@InterfaceC1168y({"name", "type", "value"})
/* loaded from: classes6.dex */
public class StateProperty {
    public static final String JSON_PROPERTY_NAME = "name";
    public static final String JSON_PROPERTY_TYPE = "type";
    public static final String JSON_PROPERTY_VALUE = "value";
    private String name;
    private String type;
    private String value;

    private String toIndentedString(Object obj) {
        return obj == null ? "null" : obj.toString().replace("\n", "\n    ");
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            StateProperty stateProperty = (StateProperty) obj;
            if (Objects.equals(this.name, stateProperty.name) && Objects.equals(this.type, stateProperty.type) && Objects.equals(this.value, stateProperty.value)) {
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

    @InterfaceC1166w("value")
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public String getValue() {
        return this.value;
    }

    public int hashCode() {
        return Objects.hash(this.name, this.type, this.value);
    }

    public StateProperty name(String str) {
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

    @InterfaceC1166w("value")
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public void setValue(String str) {
        this.value = str;
    }

    public String toString() {
        return "class StateProperty {\n    name: " + toIndentedString(this.name) + "\n    type: " + toIndentedString(this.type) + "\n    value: " + toIndentedString(this.value) + "\n}";
    }

    public StateProperty type(String str) {
        this.type = str;
        return this;
    }

    public StateProperty value(String str) {
        this.value = str;
        return this;
    }
}
