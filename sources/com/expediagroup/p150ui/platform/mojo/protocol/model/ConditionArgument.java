package com.expediagroup.p150ui.platform.mojo.protocol.model;

import aj3.InterfaceC1160r;
import aj3.InterfaceC1166w;
import aj3.InterfaceC1168y;
import java.util.Objects;

@InterfaceC1168y({"source", ConditionArgument.JSON_PROPERTY_IDENTIFIER, "value"})
/* loaded from: classes6.dex */
public class ConditionArgument {
    public static final String JSON_PROPERTY_IDENTIFIER = "identifier";
    public static final String JSON_PROPERTY_SOURCE = "source";
    public static final String JSON_PROPERTY_VALUE = "value";
    private String identifier;
    private String source;
    private String value;

    private String toIndentedString(Object obj) {
        return obj == null ? "null" : obj.toString().replace("\n", "\n    ");
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            ConditionArgument conditionArgument = (ConditionArgument) obj;
            if (Objects.equals(this.source, conditionArgument.source) && Objects.equals(this.identifier, conditionArgument.identifier) && Objects.equals(this.value, conditionArgument.value)) {
                return true;
            }
        }
        return false;
    }

    @InterfaceC1166w(JSON_PROPERTY_IDENTIFIER)
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public String getIdentifier() {
        return this.identifier;
    }

    @InterfaceC1166w("source")
    @InterfaceC1160r(InterfaceC1160r.a.ALWAYS)
    public String getSource() {
        return this.source;
    }

    @InterfaceC1166w("value")
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public String getValue() {
        return this.value;
    }

    public int hashCode() {
        return Objects.hash(this.source, this.identifier, this.value);
    }

    public ConditionArgument identifier(String str) {
        this.identifier = str;
        return this;
    }

    @InterfaceC1166w(JSON_PROPERTY_IDENTIFIER)
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public void setIdentifier(String str) {
        this.identifier = str;
    }

    @InterfaceC1166w("source")
    @InterfaceC1160r(InterfaceC1160r.a.ALWAYS)
    public void setSource(String str) {
        this.source = str;
    }

    @InterfaceC1166w("value")
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public void setValue(String str) {
        this.value = str;
    }

    public ConditionArgument source(String str) {
        this.source = str;
        return this;
    }

    public String toString() {
        return "class ConditionArgument {\n    source: " + toIndentedString(this.source) + "\n    identifier: " + toIndentedString(this.identifier) + "\n    value: " + toIndentedString(this.value) + "\n}";
    }

    public ConditionArgument value(String str) {
        this.value = str;
        return this;
    }
}
