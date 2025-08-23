package com.expediagroup.p150ui.platform.mojo.protocol.model;

import aj3.InterfaceC1160r;
import aj3.InterfaceC1166w;
import aj3.InterfaceC1168y;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@InterfaceC1168y({"operation", Condition.JSON_PROPERTY_ARGUMENTS})
/* loaded from: classes6.dex */
public class Condition {
    public static final String JSON_PROPERTY_ARGUMENTS = "arguments";
    public static final String JSON_PROPERTY_OPERATION = "operation";
    private List<ConditionArgument> arguments;
    private String operation;

    private String toIndentedString(Object obj) {
        return obj == null ? "null" : obj.toString().replace("\n", "\n    ");
    }

    public Condition addArgumentsItem(ConditionArgument conditionArgument) {
        if (this.arguments == null) {
            this.arguments = new ArrayList();
        }
        this.arguments.add(conditionArgument);
        return this;
    }

    public Condition arguments(List<ConditionArgument> list) {
        this.arguments = list;
        return this;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            Condition condition = (Condition) obj;
            if (Objects.equals(this.operation, condition.operation) && Objects.equals(this.arguments, condition.arguments)) {
                return true;
            }
        }
        return false;
    }

    @InterfaceC1166w(JSON_PROPERTY_ARGUMENTS)
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public List<ConditionArgument> getArguments() {
        return this.arguments;
    }

    @InterfaceC1166w("operation")
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public String getOperation() {
        return this.operation;
    }

    public int hashCode() {
        return Objects.hash(this.operation, this.arguments);
    }

    public Condition operation(String str) {
        this.operation = str;
        return this;
    }

    @InterfaceC1166w(JSON_PROPERTY_ARGUMENTS)
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public void setArguments(List<ConditionArgument> list) {
        this.arguments = list;
    }

    @InterfaceC1166w("operation")
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public void setOperation(String str) {
        this.operation = str;
    }

    public String toString() {
        return "class Condition {\n    operation: " + toIndentedString(this.operation) + "\n    arguments: " + toIndentedString(this.arguments) + "\n}";
    }
}
