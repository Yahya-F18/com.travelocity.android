package com.onetrust.otpublishers.headless.Public.DataModel;

import androidx.annotation.NonNull;
import org.json.JSONObject;

/* loaded from: classes11.dex */
public class OTUXParams {

    /* renamed from: a */
    public final JSONObject f65048a;

    /* renamed from: b */
    public final String f65049b;

    public static class OTUXParamsBuilder {

        /* renamed from: a */
        public String f65050a;

        /* renamed from: b */
        public JSONObject f65051b;

        @NonNull
        public static OTUXParamsBuilder newInstance() {
            return new OTUXParamsBuilder();
        }

        @NonNull
        public OTUXParams build() {
            return new OTUXParams(this);
        }

        @NonNull
        public OTUXParamsBuilder setOTSDKTheme(String str) {
            this.f65050a = str;
            return this;
        }

        @NonNull
        public OTUXParamsBuilder setUXParams(@NonNull JSONObject jSONObject) {
            this.f65051b = jSONObject;
            return this;
        }
    }

    public OTUXParams(@NonNull OTUXParamsBuilder oTUXParamsBuilder) {
        this.f65048a = oTUXParamsBuilder.f65051b;
        this.f65049b = oTUXParamsBuilder.f65050a;
    }

    public String getOTSDKTheme() {
        return this.f65049b;
    }

    public JSONObject getUxParam() {
        return this.f65048a;
    }

    @NonNull
    public String toString() {
        return "OTUXParams{uxParam=" + this.f65048a + ", otSDKTheme='" + this.f65049b + "'}";
    }
}
