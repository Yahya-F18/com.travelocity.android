package com.expediagroup.p150ui.platform.mojo.protocol.model;

import aj3.InterfaceC1131c0;
import aj3.InterfaceC1135e0;
import aj3.InterfaceC1156p;
import aj3.InterfaceC1160r;
import aj3.InterfaceC1166w;
import aj3.InterfaceC1168y;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

@InterfaceC1131c0({@InterfaceC1131c0.a(name = "ProtocolExtension", value = ProtocolExtension.class)})
@InterfaceC1156p(allowSetters = true, value = {"name"})
@InterfaceC1135e0(include = InterfaceC1135e0.a.PROPERTY, property = "name", use = InterfaceC1135e0.b.NAME, visible = true)
@InterfaceC1168y({"children"})
/* loaded from: classes6.dex */
public class ParentMultiElement extends Element {
    public static final String JSON_PROPERTY_CHILDREN = "children";
    private Map<String, List<Element>> children = new HashMap();

    private String toIndentedString(Object obj) {
        return obj == null ? "null" : obj.toString().replace("\n", "\n    ");
    }

    public ParentMultiElement children(Map<String, List<Element>> map) {
        this.children = map;
        return this;
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.Element
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && getClass() == obj.getClass() && Objects.equals(this.children, ((ParentMultiElement) obj).children) && super.equals(obj);
    }

    @InterfaceC1166w("children")
    @InterfaceC1160r(InterfaceC1160r.a.ALWAYS)
    public Map<String, List<Element>> getChildren() {
        return this.children;
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.Element
    public int hashCode() {
        return Objects.hash(this.children, Integer.valueOf(super.hashCode()));
    }

    public ParentMultiElement putChildrenItem(String str, List<Element> list) {
        this.children.put(str, list);
        return this;
    }

    @InterfaceC1166w("children")
    @InterfaceC1160r(InterfaceC1160r.a.ALWAYS)
    public void setChildren(Map<String, List<Element>> map) {
        this.children = map;
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.Element
    public String toString() {
        return "class ParentMultiElement {\n    " + toIndentedString(super.toString()) + "\n    children: " + toIndentedString(this.children) + "\n}";
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.Element
    /* renamed from: id */
    public ParentMultiElement mo48618id(String str) {
        setId(str);
        return this;
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.Element
    public ParentMultiElement key(String str) {
        setKey(str);
        return this;
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.Element
    public ParentMultiElement name(String str) {
        setName(str);
        return this;
    }
}
