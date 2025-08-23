package com.expediagroup.p150ui.platform.mojo.protocol.model;

import aj3.InterfaceC1135e0;
import aj3.InterfaceC1156p;
import aj3.InterfaceC1160r;
import aj3.InterfaceC1166w;
import aj3.InterfaceC1168y;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@InterfaceC1156p(allowSetters = true, value = {"name"})
@InterfaceC1135e0(include = InterfaceC1135e0.a.PROPERTY, property = "name", use = InterfaceC1135e0.b.NAME, visible = true)
@InterfaceC1168y({"properties"})
/* loaded from: classes6.dex */
public class LocalStateScopeElement extends ParentElement {
    public static final String JSON_PROPERTY_PROPERTIES = "properties";
    private List<StateProperty> properties;

    private String toIndentedString(Object obj) {
        return obj == null ? "null" : obj.toString().replace("\n", "\n    ");
    }

    public LocalStateScopeElement addPropertiesItem(StateProperty stateProperty) {
        if (this.properties == null) {
            this.properties = new ArrayList();
        }
        this.properties.add(stateProperty);
        return this;
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.ParentElement, com.expediagroup.p150ui.platform.mojo.protocol.model.Element
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && getClass() == obj.getClass() && Objects.equals(this.properties, ((LocalStateScopeElement) obj).properties) && super.equals(obj);
    }

    @InterfaceC1166w("properties")
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public List<StateProperty> getProperties() {
        return this.properties;
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.ParentElement, com.expediagroup.p150ui.platform.mojo.protocol.model.Element
    public int hashCode() {
        return Objects.hash(this.properties, Integer.valueOf(super.hashCode()));
    }

    public LocalStateScopeElement properties(List<StateProperty> list) {
        this.properties = list;
        return this;
    }

    @InterfaceC1166w("properties")
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public void setProperties(List<StateProperty> list) {
        this.properties = list;
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.ParentElement, com.expediagroup.p150ui.platform.mojo.protocol.model.Element
    public String toString() {
        return "class LocalStateScopeElement {\n    " + toIndentedString(super.toString()) + "\n    properties: " + toIndentedString(this.properties) + "\n}";
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.ParentElement, com.expediagroup.p150ui.platform.mojo.protocol.model.Element
    /* renamed from: id */
    public LocalStateScopeElement mo48618id(String str) {
        setId(str);
        return this;
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.ParentElement, com.expediagroup.p150ui.platform.mojo.protocol.model.Element
    public LocalStateScopeElement key(String str) {
        setKey(str);
        return this;
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.ParentElement, com.expediagroup.p150ui.platform.mojo.protocol.model.Element
    public LocalStateScopeElement name(String str) {
        setName(str);
        return this;
    }
}
