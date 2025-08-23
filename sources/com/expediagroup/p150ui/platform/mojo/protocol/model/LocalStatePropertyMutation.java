package com.expediagroup.p150ui.platform.mojo.protocol.model;

import aj3.InterfaceC1160r;
import aj3.InterfaceC1166w;
import aj3.InterfaceC1168y;
import java.math.BigDecimal;
import java.util.Objects;

@InterfaceC1168y({"name", "type", "operation", "value", LocalStatePropertyMutation.JSON_PROPERTY_INDEX})
/* loaded from: classes6.dex */
public class LocalStatePropertyMutation {
    public static final String JSON_PROPERTY_INDEX = "index";
    public static final String JSON_PROPERTY_NAME = "name";
    public static final String JSON_PROPERTY_OPERATION = "operation";
    public static final String JSON_PROPERTY_TYPE = "type";
    public static final String JSON_PROPERTY_VALUE = "value";
    private BigDecimal index;
    private String name;
    private String operation;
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
            LocalStatePropertyMutation localStatePropertyMutation = (LocalStatePropertyMutation) obj;
            if (Objects.equals(this.name, localStatePropertyMutation.name) && Objects.equals(this.type, localStatePropertyMutation.type) && Objects.equals(this.operation, localStatePropertyMutation.operation) && Objects.equals(this.value, localStatePropertyMutation.value) && Objects.equals(this.index, localStatePropertyMutation.index)) {
                return true;
            }
        }
        return false;
    }

    @InterfaceC1166w(JSON_PROPERTY_INDEX)
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public BigDecimal getIndex() {
        return this.index;
    }

    @InterfaceC1166w("name")
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public String getName() {
        return this.name;
    }

    @InterfaceC1166w("operation")
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public String getOperation() {
        return this.operation;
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
        return Objects.hash(this.name, this.type, this.operation, this.value, this.index);
    }

    public LocalStatePropertyMutation index(BigDecimal bigDecimal) {
        this.index = bigDecimal;
        return this;
    }

    public LocalStatePropertyMutation name(String str) {
        this.name = str;
        return this;
    }

    public LocalStatePropertyMutation operation(String str) {
        this.operation = str;
        return this;
    }

    @InterfaceC1166w(JSON_PROPERTY_INDEX)
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public void setIndex(BigDecimal bigDecimal) {
        this.index = bigDecimal;
    }

    @InterfaceC1166w("name")
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public void setName(String str) {
        this.name = str;
    }

    @InterfaceC1166w("operation")
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public void setOperation(String str) {
        this.operation = str;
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
        return "class LocalStatePropertyMutation {\n    name: " + toIndentedString(this.name) + "\n    type: " + toIndentedString(this.type) + "\n    operation: " + toIndentedString(this.operation) + "\n    value: " + toIndentedString(this.value) + "\n    index: " + toIndentedString(this.index) + "\n}";
    }

    public LocalStatePropertyMutation type(String str) {
        this.type = str;
        return this;
    }

    public LocalStatePropertyMutation value(String str) {
        this.value = str;
        return this;
    }
}
