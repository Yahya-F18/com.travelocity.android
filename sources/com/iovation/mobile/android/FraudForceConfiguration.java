package com.iovation.mobile.android;

import android.util.Log;

/* loaded from: classes11.dex */
public class FraudForceConfiguration {

    /* renamed from: a */
    public boolean f64767a;

    /* renamed from: b */
    public String f64768b;

    public static class Builder {

        /* renamed from: a */
        public final FraudForceConfiguration f64769a;

        public Builder() {
            FraudForceConfiguration fraudForceConfiguration = new FraudForceConfiguration();
            this.f64769a = fraudForceConfiguration;
            fraudForceConfiguration.f64767a = false;
        }

        public FraudForceConfiguration build() {
            FraudForceConfiguration fraudForceConfiguration = this.f64769a;
            String str = fraudForceConfiguration.f64768b;
            if (str != null) {
                fraudForceConfiguration.f64768b = str.trim();
            }
            String str2 = this.f64769a.f64768b;
            if (str2 == null || str2.isEmpty() || this.f64769a.f64768b.equals("")) {
                Log.w("fraudforce-lib", "Subscriber key is missing.");
            }
            return this.f64769a;
        }

        public Builder enableNetworkCalls(boolean z14) {
            this.f64769a.f64767a = z14;
            return this;
        }

        public Builder subscriberKey(String str) {
            this.f64769a.f64768b = str;
            return this;
        }
    }
}
