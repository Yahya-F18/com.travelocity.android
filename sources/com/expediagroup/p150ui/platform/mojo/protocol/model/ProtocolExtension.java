package com.expediagroup.p150ui.platform.mojo.protocol.model;

import aj3.InterfaceC1135e0;
import aj3.InterfaceC1156p;
import aj3.InterfaceC1160r;
import aj3.InterfaceC1166w;
import aj3.InterfaceC1168y;
import java.util.Objects;

@InterfaceC1156p(allowSetters = true, value = {"name"})
@InterfaceC1135e0(include = InterfaceC1135e0.a.PROPERTY, property = "name", use = InterfaceC1135e0.b.NAME, visible = true)
@InterfaceC1168y({ProtocolExtension.JSON_PROPERTY_EXTENSION_NAME, "data"})
/* loaded from: classes6.dex */
public class ProtocolExtension extends ParentMultiElement {
    public static final String JSON_PROPERTY_DATA = "data";
    public static final String JSON_PROPERTY_EXTENSION_NAME = "extensionName";
    private Object data = null;
    private String extensionName;

    private String toIndentedString(Object obj) {
        return obj == null ? "null" : obj.toString().replace("\n", "\n    ");
    }

    public ProtocolExtension data(Object obj) {
        this.data = obj;
        return this;
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.ParentMultiElement, com.expediagroup.p150ui.platform.mojo.protocol.model.Element
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            ProtocolExtension protocolExtension = (ProtocolExtension) obj;
            if (Objects.equals(this.extensionName, protocolExtension.extensionName) && Objects.equals(this.data, protocolExtension.data) && super.equals(obj)) {
                return true;
            }
        }
        return false;
    }

    public ProtocolExtension extensionName(String str) {
        this.extensionName = str;
        return this;
    }

    @InterfaceC1166w("data")
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public Object getData() {
        return this.data;
    }

    @InterfaceC1166w(JSON_PROPERTY_EXTENSION_NAME)
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public String getExtensionName() {
        return this.extensionName;
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.ParentMultiElement, com.expediagroup.p150ui.platform.mojo.protocol.model.Element
    public int hashCode() {
        return Objects.hash(this.extensionName, this.data, Integer.valueOf(super.hashCode()));
    }

    @InterfaceC1166w("data")
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public void setData(Object obj) {
        this.data = obj;
    }

    @InterfaceC1166w(JSON_PROPERTY_EXTENSION_NAME)
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public void setExtensionName(String str) {
        this.extensionName = str;
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.ParentMultiElement, com.expediagroup.p150ui.platform.mojo.protocol.model.Element
    public String toString() {
        return "class ProtocolExtension {\n    " + toIndentedString(super.toString()) + "\n    extensionName: " + toIndentedString(this.extensionName) + "\n    data: " + toIndentedString(this.data) + "\n}";
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.ParentMultiElement, com.expediagroup.p150ui.platform.mojo.protocol.model.Element
    /* renamed from: id */
    public ProtocolExtension mo48618id(String str) {
        setId(str);
        return this;
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.ParentMultiElement, com.expediagroup.p150ui.platform.mojo.protocol.model.Element
    public ProtocolExtension key(String str) {
        setKey(str);
        return this;
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.ParentMultiElement, com.expediagroup.p150ui.platform.mojo.protocol.model.Element
    public ProtocolExtension name(String str) {
        setName(str);
        return this;
    }
}
