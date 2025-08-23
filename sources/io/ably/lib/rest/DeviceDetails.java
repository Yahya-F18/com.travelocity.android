package io.ably.lib.rest;

import com.google.gson.AbstractC19433k;
import com.google.gson.C19435m;
import com.p063eg.clickstream.serde.Key;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import io.ably.lib.http.HttpCore;
import io.ably.lib.realtime.Presence;
import io.ably.lib.types.ErrorInfo;
import io.ably.lib.util.JsonUtils;
import io.ably.lib.util.Serialisation;

/* loaded from: classes11.dex */
public class DeviceDetails {
    private static Serialisation.FromJsonElement<DeviceDetails> fromJsonElement;
    public static HttpCore.BodyHandler<DeviceDetails> httpBodyHandler;
    public static HttpCore.ResponseHandler<DeviceDetails> httpResponseHandler;
    public String clientId;
    public String formFactor;

    /* renamed from: id */
    public String f133615id;
    public C19435m metadata;
    public String platform;
    public Push push;

    public static class Push {
        public ErrorInfo errorReason;
        public C19435m recipient;
        public State state;

        public enum State {
            ACTIVE("ACTIVE"),
            FAILING("FAILING"),
            FAILED("FAILED");

            public String code;

            State(String str) {
                this.code = str;
            }

            public static State fromCode(String str) {
                for (State state : values()) {
                    if (state.code.equals(str)) {
                        return state;
                    }
                }
                return null;
            }

            public static State fromInt(int i14) {
                State[] stateArrValues = values();
                if (i14 < 0 || i14 >= stateArrValues.length) {
                    return null;
                }
                return stateArrValues[i14];
            }

            public int toInt() {
                State[] stateArrValues = values();
                for (int i14 = 0; i14 < stateArrValues.length; i14++) {
                    if (this == stateArrValues[i14]) {
                        return i14;
                    }
                }
                return -1;
            }
        }

        public C19435m toJsonObject() {
            C19435m c19435m = new C19435m();
            c19435m.m53972u("recipient", this.recipient);
            return c19435m;
        }
    }

    static {
        Serialisation.FromJsonElement<DeviceDetails> fromJsonElement2 = new Serialisation.FromJsonElement<DeviceDetails>() { // from class: io.ably.lib.rest.DeviceDetails.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // io.ably.lib.util.Serialisation.FromJsonElement
            public DeviceDetails fromJsonElement(AbstractC19433k abstractC19433k) {
                return DeviceDetails.fromJsonObject((C19435m) abstractC19433k);
            }
        };
        fromJsonElement = fromJsonElement2;
        httpResponseHandler = new Serialisation.HttpResponseHandler(DeviceDetails.class, fromJsonElement2);
        httpBodyHandler = new Serialisation.HttpBodyHandler(DeviceDetails[].class, fromJsonElement);
    }

    public static DeviceDetails fromJsonObject(C19435m c19435m) {
        return (DeviceDetails) Serialisation.gson.m53901g(c19435m, DeviceDetails.class);
    }

    public boolean equals(Object obj) {
        C19435m c19435m;
        if (!(obj instanceof DeviceDetails)) {
            return false;
        }
        DeviceDetails deviceDetails = (DeviceDetails) obj;
        C19435m jsonObject = toJsonObject();
        C19435m jsonObject2 = deviceDetails.toJsonObject();
        jsonObject.m53971K("deviceSecret");
        jsonObject2.m53971K("deviceSecret");
        C19435m c19435m2 = this.metadata;
        if ((c19435m2 == null || c19435m2.m53964C().isEmpty()) && ((c19435m = deviceDetails.metadata) == null || c19435m.m53964C().isEmpty())) {
            jsonObject.m53971K(Key.METADATA);
            jsonObject2.m53971K(Key.METADATA);
        }
        return jsonObject.equals(jsonObject2);
    }

    public C19435m pushRecipientJsonObject() {
        return JsonUtils.object().add("push", JsonUtils.object().add("recipient", this.push.recipient)).toJson();
    }

    public C19435m toJsonObject() {
        C19435m c19435m = new C19435m();
        c19435m.m53962A("id", this.f133615id);
        c19435m.m53962A(C20314k.a.f69530b, this.platform);
        c19435m.m53962A("formFactor", this.formFactor);
        c19435m.m53962A(Presence.GET_CLIENTID, this.clientId);
        C19435m c19435m2 = this.metadata;
        if (c19435m2 != null) {
            c19435m.m53972u(Key.METADATA, c19435m2);
        }
        Push push = this.push;
        if (push != null) {
            c19435m.m53972u("push", push.toJsonObject());
        }
        return c19435m;
    }

    public String toString() {
        return toJsonObject().toString();
    }
}
