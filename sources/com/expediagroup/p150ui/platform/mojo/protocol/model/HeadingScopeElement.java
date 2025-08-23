package com.expediagroup.p150ui.platform.mojo.protocol.model;

import aj3.InterfaceC1135e0;
import aj3.InterfaceC1156p;
import aj3.InterfaceC1160r;
import aj3.InterfaceC1166w;
import aj3.InterfaceC1168y;
import java.util.Objects;

@InterfaceC1156p(allowSetters = true, value = {"name"})
@InterfaceC1135e0(include = InterfaceC1135e0.a.PROPERTY, property = "name", use = InterfaceC1135e0.b.NAME, visible = true)
@InterfaceC1168y({HeadingScopeElement.JSON_PROPERTY_OVERRIDE_HEADING_LEVEL})
/* loaded from: classes6.dex */
public class HeadingScopeElement extends ParentElement {
    public static final String JSON_PROPERTY_OVERRIDE_HEADING_LEVEL = "overrideHeadingLevel";
    private Integer overrideHeadingLevel;

    private String toIndentedString(Object obj) {
        return obj == null ? "null" : obj.toString().replace("\n", "\n    ");
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.ParentElement, com.expediagroup.p150ui.platform.mojo.protocol.model.Element
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && getClass() == obj.getClass() && Objects.equals(this.overrideHeadingLevel, ((HeadingScopeElement) obj).overrideHeadingLevel) && super.equals(obj);
    }

    @InterfaceC1166w(JSON_PROPERTY_OVERRIDE_HEADING_LEVEL)
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public Integer getOverrideHeadingLevel() {
        return this.overrideHeadingLevel;
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.ParentElement, com.expediagroup.p150ui.platform.mojo.protocol.model.Element
    public int hashCode() {
        return Objects.hash(this.overrideHeadingLevel, Integer.valueOf(super.hashCode()));
    }

    public HeadingScopeElement overrideHeadingLevel(Integer num) {
        this.overrideHeadingLevel = num;
        return this;
    }

    @InterfaceC1166w(JSON_PROPERTY_OVERRIDE_HEADING_LEVEL)
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public void setOverrideHeadingLevel(Integer num) {
        this.overrideHeadingLevel = num;
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.ParentElement, com.expediagroup.p150ui.platform.mojo.protocol.model.Element
    public String toString() {
        return "class HeadingScopeElement {\n    " + toIndentedString(super.toString()) + "\n    overrideHeadingLevel: " + toIndentedString(this.overrideHeadingLevel) + "\n}";
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.ParentElement, com.expediagroup.p150ui.platform.mojo.protocol.model.Element
    /* renamed from: id */
    public HeadingScopeElement mo48618id(String str) {
        setId(str);
        return this;
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.ParentElement, com.expediagroup.p150ui.platform.mojo.protocol.model.Element
    public HeadingScopeElement key(String str) {
        setKey(str);
        return this;
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.ParentElement, com.expediagroup.p150ui.platform.mojo.protocol.model.Element
    public HeadingScopeElement name(String str) {
        setName(str);
        return this;
    }
}
