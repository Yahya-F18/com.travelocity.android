package com.expediagroup.p150ui.platform.mojo.protocol.model;

import aj3.InterfaceC1131c0;
import aj3.InterfaceC1135e0;
import aj3.InterfaceC1156p;
import aj3.InterfaceC1160r;
import aj3.InterfaceC1166w;
import aj3.InterfaceC1168y;
import java.util.Objects;

@InterfaceC1131c0({@InterfaceC1131c0.a(name = "FormNavigateAction", value = FormNavigateAction.class), @InterfaceC1131c0.a(name = "GraphQLAction", value = GraphQLAction.class), @InterfaceC1131c0.a(name = "LocalStateUpdateAction", value = LocalStateUpdateAction.class), @InterfaceC1131c0.a(name = "NavigateAction", value = NavigateAction.class), @InterfaceC1131c0.a(name = "TrackingAction", value = TrackingAction.class), @InterfaceC1131c0.a(name = "UisPrimeTrackingAction", value = UisPrimeTrackingAction.class)})
@InterfaceC1156p(allowSetters = true, value = {"name"})
@InterfaceC1135e0(include = InterfaceC1135e0.a.PROPERTY, property = "name", use = InterfaceC1135e0.b.NAME, visible = true)
@InterfaceC1168y({"name"})
/* loaded from: classes6.dex */
public class Action {
    public static final String JSON_PROPERTY_NAME = "name";
    protected String name;

    private String toIndentedString(Object obj) {
        return obj == null ? "null" : obj.toString().replace("\n", "\n    ");
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return Objects.equals(this.name, ((Action) obj).name);
    }

    @InterfaceC1166w("name")
    @InterfaceC1160r(InterfaceC1160r.a.ALWAYS)
    public String getName() {
        return this.name;
    }

    public int hashCode() {
        return Objects.hash(this.name);
    }

    public Action name(String str) {
        this.name = str;
        return this;
    }

    @InterfaceC1166w("name")
    @InterfaceC1160r(InterfaceC1160r.a.ALWAYS)
    public void setName(String str) {
        this.name = str;
    }

    public String toString() {
        return "class Action {\n    name: " + toIndentedString(this.name) + "\n}";
    }
}
