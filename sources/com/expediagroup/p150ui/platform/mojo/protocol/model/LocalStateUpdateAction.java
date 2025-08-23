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
@InterfaceC1168y({"properties", "onSuccess", "onFailure"})
/* loaded from: classes6.dex */
public class LocalStateUpdateAction extends Action {
    public static final String JSON_PROPERTY_ON_FAILURE = "onFailure";
    public static final String JSON_PROPERTY_ON_SUCCESS = "onSuccess";
    public static final String JSON_PROPERTY_PROPERTIES = "properties";
    private List<Action> onFailure;
    private List<Action> onSuccess;
    private List<LocalStatePropertyMutation> properties;

    private String toIndentedString(Object obj) {
        return obj == null ? "null" : obj.toString().replace("\n", "\n    ");
    }

    public LocalStateUpdateAction addOnFailureItem(Action action) {
        if (this.onFailure == null) {
            this.onFailure = new ArrayList();
        }
        this.onFailure.add(action);
        return this;
    }

    public LocalStateUpdateAction addOnSuccessItem(Action action) {
        if (this.onSuccess == null) {
            this.onSuccess = new ArrayList();
        }
        this.onSuccess.add(action);
        return this;
    }

    public LocalStateUpdateAction addPropertiesItem(LocalStatePropertyMutation localStatePropertyMutation) {
        if (this.properties == null) {
            this.properties = new ArrayList();
        }
        this.properties.add(localStatePropertyMutation);
        return this;
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.Action
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            LocalStateUpdateAction localStateUpdateAction = (LocalStateUpdateAction) obj;
            if (Objects.equals(this.properties, localStateUpdateAction.properties) && Objects.equals(this.onSuccess, localStateUpdateAction.onSuccess) && Objects.equals(this.onFailure, localStateUpdateAction.onFailure) && super.equals(obj)) {
                return true;
            }
        }
        return false;
    }

    @InterfaceC1166w("onFailure")
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public List<Action> getOnFailure() {
        return this.onFailure;
    }

    @InterfaceC1166w("onSuccess")
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public List<Action> getOnSuccess() {
        return this.onSuccess;
    }

    @InterfaceC1166w("properties")
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public List<LocalStatePropertyMutation> getProperties() {
        return this.properties;
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.Action
    public int hashCode() {
        return Objects.hash(this.properties, this.onSuccess, this.onFailure, Integer.valueOf(super.hashCode()));
    }

    public LocalStateUpdateAction onFailure(List<Action> list) {
        this.onFailure = list;
        return this;
    }

    public LocalStateUpdateAction onSuccess(List<Action> list) {
        this.onSuccess = list;
        return this;
    }

    public LocalStateUpdateAction properties(List<LocalStatePropertyMutation> list) {
        this.properties = list;
        return this;
    }

    @InterfaceC1166w("onFailure")
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public void setOnFailure(List<Action> list) {
        this.onFailure = list;
    }

    @InterfaceC1166w("onSuccess")
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public void setOnSuccess(List<Action> list) {
        this.onSuccess = list;
    }

    @InterfaceC1166w("properties")
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public void setProperties(List<LocalStatePropertyMutation> list) {
        this.properties = list;
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.Action
    public String toString() {
        return "class LocalStateUpdateAction {\n    " + toIndentedString(super.toString()) + "\n    properties: " + toIndentedString(this.properties) + "\n    onSuccess: " + toIndentedString(this.onSuccess) + "\n    onFailure: " + toIndentedString(this.onFailure) + "\n}";
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.Action
    public LocalStateUpdateAction name(String str) {
        setName(str);
        return this;
    }
}
