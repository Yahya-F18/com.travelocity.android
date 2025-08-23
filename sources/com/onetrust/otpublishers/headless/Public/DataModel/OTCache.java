package com.onetrust.otpublishers.headless.Public.DataModel;

import androidx.annotation.NonNull;

/* loaded from: classes11.dex */
public class OTCache {

    /* renamed from: a */
    public final String f64994a;

    public static class OTCacheBuilder {

        /* renamed from: a */
        public String f64995a;

        @NonNull
        public static OTCacheBuilder newInstance() {
            return new OTCacheBuilder();
        }

        @NonNull
        public OTCache build() {
            return new OTCache(this);
        }

        @NonNull
        @Deprecated
        public OTCacheBuilder setDataSubjectIdentifier(@NonNull String str) {
            this.f64995a = str;
            return this;
        }
    }

    public OTCache(@NonNull OTCacheBuilder oTCacheBuilder) {
        this.f64994a = oTCacheBuilder.f64995a;
    }

    public String getDataSubjectIdentifier() {
        return this.f64994a;
    }

    @NonNull
    public String toString() {
        return "OTCache{dataSubjectIdentifier='" + this.f64994a + "'}";
    }
}
