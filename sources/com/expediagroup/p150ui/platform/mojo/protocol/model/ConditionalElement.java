package com.expediagroup.p150ui.platform.mojo.protocol.model;

import aj3.InterfaceC1135e0;
import aj3.InterfaceC1156p;
import aj3.InterfaceC1160r;
import aj3.InterfaceC1166w;
import aj3.InterfaceC1168y;
import java.util.Objects;

@InterfaceC1156p(allowSetters = true, value = {"name"})
@InterfaceC1135e0(include = InterfaceC1135e0.a.PROPERTY, property = "name", use = InterfaceC1135e0.b.NAME, visible = true)
@InterfaceC1168y({ConditionalElement.JSON_PROPERTY_CONDITION})
/* loaded from: classes6.dex */
public class ConditionalElement extends ParentElement {
    public static final String JSON_PROPERTY_CONDITION = "condition";
    private Condition condition;

    private String toIndentedString(Object obj) {
        return obj == null ? "null" : obj.toString().replace("\n", "\n    ");
    }

    public ConditionalElement condition(Condition condition) {
        this.condition = condition;
        return this;
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.ParentElement, com.expediagroup.p150ui.platform.mojo.protocol.model.Element
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && getClass() == obj.getClass() && Objects.equals(this.condition, ((ConditionalElement) obj).condition) && super.equals(obj);
    }

    @InterfaceC1166w(JSON_PROPERTY_CONDITION)
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public Condition getCondition() {
        return this.condition;
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.ParentElement, com.expediagroup.p150ui.platform.mojo.protocol.model.Element
    public int hashCode() {
        return Objects.hash(this.condition, Integer.valueOf(super.hashCode()));
    }

    @InterfaceC1166w(JSON_PROPERTY_CONDITION)
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public void setCondition(Condition condition) {
        this.condition = condition;
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.ParentElement, com.expediagroup.p150ui.platform.mojo.protocol.model.Element
    public String toString() {
        return "class ConditionalElement {\n    " + toIndentedString(super.toString()) + "\n    condition: " + toIndentedString(this.condition) + "\n}";
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.ParentElement, com.expediagroup.p150ui.platform.mojo.protocol.model.Element
    /* renamed from: id */
    public ConditionalElement mo48618id(String str) {
        setId(str);
        return this;
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.ParentElement, com.expediagroup.p150ui.platform.mojo.protocol.model.Element
    public ConditionalElement key(String str) {
        setKey(str);
        return this;
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.ParentElement, com.expediagroup.p150ui.platform.mojo.protocol.model.Element
    public ConditionalElement name(String str) {
        setName(str);
        return this;
    }
}
