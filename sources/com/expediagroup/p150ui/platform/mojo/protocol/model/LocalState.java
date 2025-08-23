package com.expediagroup.p150ui.platform.mojo.protocol.model;

import aj3.InterfaceC1160r;
import aj3.InterfaceC1166w;
import aj3.InterfaceC1168y;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

@InterfaceC1168y({"properties", LocalState.JSON_PROPERTY_PARENT})
/* loaded from: classes6.dex */
public class LocalState {
    public static final String JSON_PROPERTY_PARENT = "parent";
    public static final String JSON_PROPERTY_PROPERTIES = "properties";
    private LocalState parent;
    private Map<String, StateProperty> properties = new HashMap();

    private String toIndentedString(Object obj) {
        return obj == null ? "null" : obj.toString().replace("\n", "\n    ");
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            LocalState localState = (LocalState) obj;
            if (Objects.equals(this.properties, localState.properties) && Objects.equals(this.parent, localState.parent)) {
                return true;
            }
        }
        return false;
    }

    @InterfaceC1166w(JSON_PROPERTY_PARENT)
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public LocalState getParent() {
        return this.parent;
    }

    @InterfaceC1166w("properties")
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public Map<String, StateProperty> getProperties() {
        return this.properties;
    }

    public int hashCode() {
        return Objects.hash(this.properties, this.parent);
    }

    public LocalState parent(LocalState localState) {
        this.parent = localState;
        return this;
    }

    public LocalState properties(Map<String, StateProperty> map) {
        this.properties = map;
        return this;
    }

    public LocalState putPropertiesItem(String str, StateProperty stateProperty) {
        if (this.properties == null) {
            this.properties = new HashMap();
        }
        this.properties.put(str, stateProperty);
        return this;
    }

    @InterfaceC1166w(JSON_PROPERTY_PARENT)
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public void setParent(LocalState localState) {
        this.parent = localState;
    }

    @InterfaceC1166w("properties")
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public void setProperties(Map<String, StateProperty> map) {
        this.properties = map;
    }

    public String toString() {
        return "class LocalState {\n    properties: " + toIndentedString(this.properties) + "\n    parent: " + toIndentedString(this.parent) + "\n}";
    }
}
