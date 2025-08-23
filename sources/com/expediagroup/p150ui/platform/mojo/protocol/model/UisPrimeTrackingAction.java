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
@InterfaceC1168y({UisPrimeTrackingAction.JSON_PROPERTY_REFERRER_ID, UisPrimeTrackingAction.JSON_PROPERTY_LINK_NAME, UisPrimeTrackingAction.JSON_PROPERTY_ADDITIONAL_MICRO_MESSAGES, "onSuccess", "onFailure"})
/* loaded from: classes6.dex */
public class UisPrimeTrackingAction extends Action {
    public static final String JSON_PROPERTY_ADDITIONAL_MICRO_MESSAGES = "additionalMicroMessages";
    public static final String JSON_PROPERTY_LINK_NAME = "linkName";
    public static final String JSON_PROPERTY_ON_FAILURE = "onFailure";
    public static final String JSON_PROPERTY_ON_SUCCESS = "onSuccess";
    public static final String JSON_PROPERTY_REFERRER_ID = "referrerId";
    private List<UisPrimeMicroMessage> additionalMicroMessages;
    private String linkName;
    private List<Action> onFailure;
    private List<Action> onSuccess;
    private String referrerId;

    private String toIndentedString(Object obj) {
        return obj == null ? "null" : obj.toString().replace("\n", "\n    ");
    }

    public UisPrimeTrackingAction addAdditionalMicroMessagesItem(UisPrimeMicroMessage uisPrimeMicroMessage) {
        if (this.additionalMicroMessages == null) {
            this.additionalMicroMessages = new ArrayList();
        }
        this.additionalMicroMessages.add(uisPrimeMicroMessage);
        return this;
    }

    public UisPrimeTrackingAction addOnFailureItem(Action action) {
        if (this.onFailure == null) {
            this.onFailure = new ArrayList();
        }
        this.onFailure.add(action);
        return this;
    }

    public UisPrimeTrackingAction addOnSuccessItem(Action action) {
        if (this.onSuccess == null) {
            this.onSuccess = new ArrayList();
        }
        this.onSuccess.add(action);
        return this;
    }

    public UisPrimeTrackingAction additionalMicroMessages(List<UisPrimeMicroMessage> list) {
        this.additionalMicroMessages = list;
        return this;
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.Action
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            UisPrimeTrackingAction uisPrimeTrackingAction = (UisPrimeTrackingAction) obj;
            if (Objects.equals(this.referrerId, uisPrimeTrackingAction.referrerId) && Objects.equals(this.linkName, uisPrimeTrackingAction.linkName) && Objects.equals(this.additionalMicroMessages, uisPrimeTrackingAction.additionalMicroMessages) && Objects.equals(this.onSuccess, uisPrimeTrackingAction.onSuccess) && Objects.equals(this.onFailure, uisPrimeTrackingAction.onFailure) && super.equals(obj)) {
                return true;
            }
        }
        return false;
    }

    @InterfaceC1166w(JSON_PROPERTY_ADDITIONAL_MICRO_MESSAGES)
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public List<UisPrimeMicroMessage> getAdditionalMicroMessages() {
        return this.additionalMicroMessages;
    }

    @InterfaceC1166w(JSON_PROPERTY_LINK_NAME)
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public String getLinkName() {
        return this.linkName;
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

    @InterfaceC1166w(JSON_PROPERTY_REFERRER_ID)
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public String getReferrerId() {
        return this.referrerId;
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.Action
    public int hashCode() {
        return Objects.hash(this.referrerId, this.linkName, this.additionalMicroMessages, this.onSuccess, this.onFailure, Integer.valueOf(super.hashCode()));
    }

    public UisPrimeTrackingAction linkName(String str) {
        this.linkName = str;
        return this;
    }

    public UisPrimeTrackingAction onFailure(List<Action> list) {
        this.onFailure = list;
        return this;
    }

    public UisPrimeTrackingAction onSuccess(List<Action> list) {
        this.onSuccess = list;
        return this;
    }

    public UisPrimeTrackingAction referrerId(String str) {
        this.referrerId = str;
        return this;
    }

    @InterfaceC1166w(JSON_PROPERTY_ADDITIONAL_MICRO_MESSAGES)
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public void setAdditionalMicroMessages(List<UisPrimeMicroMessage> list) {
        this.additionalMicroMessages = list;
    }

    @InterfaceC1166w(JSON_PROPERTY_LINK_NAME)
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public void setLinkName(String str) {
        this.linkName = str;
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

    @InterfaceC1166w(JSON_PROPERTY_REFERRER_ID)
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public void setReferrerId(String str) {
        this.referrerId = str;
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.Action
    public String toString() {
        return "class UisPrimeTrackingAction {\n    " + toIndentedString(super.toString()) + "\n    referrerId: " + toIndentedString(this.referrerId) + "\n    linkName: " + toIndentedString(this.linkName) + "\n    additionalMicroMessages: " + toIndentedString(this.additionalMicroMessages) + "\n    onSuccess: " + toIndentedString(this.onSuccess) + "\n    onFailure: " + toIndentedString(this.onFailure) + "\n}";
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.Action
    public UisPrimeTrackingAction name(String str) {
        setName(str);
        return this;
    }
}
