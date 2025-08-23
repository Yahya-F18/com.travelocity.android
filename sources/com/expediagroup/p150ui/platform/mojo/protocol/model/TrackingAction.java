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
@InterfaceC1168y({TrackingAction.JSON_PROPERTY_CLICKSTREAM, "onSuccess", "onFailure"})
/* loaded from: classes6.dex */
public class TrackingAction extends Action {
    public static final String JSON_PROPERTY_CLICKSTREAM = "clickstream";
    public static final String JSON_PROPERTY_ON_FAILURE = "onFailure";
    public static final String JSON_PROPERTY_ON_SUCCESS = "onSuccess";
    private ClickstreamPayload clickstream;
    private List<Action> onFailure;
    private List<Action> onSuccess;

    private String toIndentedString(Object obj) {
        return obj == null ? "null" : obj.toString().replace("\n", "\n    ");
    }

    public TrackingAction addOnFailureItem(Action action) {
        if (this.onFailure == null) {
            this.onFailure = new ArrayList();
        }
        this.onFailure.add(action);
        return this;
    }

    public TrackingAction addOnSuccessItem(Action action) {
        if (this.onSuccess == null) {
            this.onSuccess = new ArrayList();
        }
        this.onSuccess.add(action);
        return this;
    }

    public TrackingAction clickstream(ClickstreamPayload clickstreamPayload) {
        this.clickstream = clickstreamPayload;
        return this;
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.Action
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            TrackingAction trackingAction = (TrackingAction) obj;
            if (Objects.equals(this.clickstream, trackingAction.clickstream) && Objects.equals(this.onSuccess, trackingAction.onSuccess) && Objects.equals(this.onFailure, trackingAction.onFailure) && super.equals(obj)) {
                return true;
            }
        }
        return false;
    }

    @InterfaceC1166w(JSON_PROPERTY_CLICKSTREAM)
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public ClickstreamPayload getClickstream() {
        return this.clickstream;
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

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.Action
    public int hashCode() {
        return Objects.hash(this.clickstream, this.onSuccess, this.onFailure, Integer.valueOf(super.hashCode()));
    }

    public TrackingAction onFailure(List<Action> list) {
        this.onFailure = list;
        return this;
    }

    public TrackingAction onSuccess(List<Action> list) {
        this.onSuccess = list;
        return this;
    }

    @InterfaceC1166w(JSON_PROPERTY_CLICKSTREAM)
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public void setClickstream(ClickstreamPayload clickstreamPayload) {
        this.clickstream = clickstreamPayload;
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

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.Action
    public String toString() {
        return "class TrackingAction {\n    " + toIndentedString(super.toString()) + "\n    clickstream: " + toIndentedString(this.clickstream) + "\n    onSuccess: " + toIndentedString(this.onSuccess) + "\n    onFailure: " + toIndentedString(this.onFailure) + "\n}";
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.Action
    public TrackingAction name(String str) {
        setName(str);
        return this;
    }
}
