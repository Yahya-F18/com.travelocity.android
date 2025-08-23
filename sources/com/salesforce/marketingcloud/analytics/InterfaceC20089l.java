package com.salesforce.marketingcloud.analytics;

import androidx.annotation.NonNull;
import org.json.JSONObject;

/* renamed from: com.salesforce.marketingcloud.analytics.l */
/* loaded from: classes11.dex */
public interface InterfaceC20089l {

    /* renamed from: com.salesforce.marketingcloud.analytics.l$a */
    public enum a {
        SYNC_API("deviceSyncCallTimeMs"),
        TRIGGER_PROCESS("inAppMsgProcessingTimeMs");


        /* renamed from: a */
        private final String f68320a;

        a(@NonNull String str) {
            this.f68320a = str;
        }

        @NonNull
        /* renamed from: b */
        public String m57671b() {
            return this.f68320a;
        }
    }

    /* renamed from: a */
    void mo57665a(@NonNull a aVar, @NonNull JSONObject jSONObject);
}
