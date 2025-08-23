package com.expedia.mobile.egtnl.bucket.android;

import android.content.Context;
import com.p063eg.clickstream.DataCaptureTracker;

/* loaded from: classes6.dex */
public class ExperimentApplicationSetup {
    private static final String APP_VERSION_REGEX = "[0-9]+(\\.[0-9]+)*";
    private static final String CLIENT_ID_REGEX = "[A-Za-z][A-Za-z0-9]*";
    private static final int DEFAULT_CONNECT_TIMEOUT_MS = 15000;
    private static final int DEFAULT_READ_TIMEOUT_MS = 15000;
    private final String appVersion;
    private final Context applicationContext;
    private final String clientId;
    private final int connectTimeoutMs;
    private final DataCaptureTracker dataCaptureTracker;
    private final boolean isProd;
    private final String nonProdBaseUrlOverride;
    private final int readTimeoutMs;

    public static class Builder {
        private String appVersion;
        private Context applicationContext;
        private String clientId;
        private int connectTimeoutMs;
        private DataCaptureTracker dataCaptureTracker;
        private final boolean isProd;
        private String nonProdBaseUrlOverride;
        private int readTimeoutMs;

        public ExperimentApplicationSetup build() {
            if (this.applicationContext == null) {
                throw new IllegalArgumentException("application context cannot be null");
            }
            if (this.connectTimeoutMs < 0) {
                throw new IllegalArgumentException("connect timeout (ms) must be >= 0");
            }
            if (this.readTimeoutMs < 0) {
                throw new IllegalArgumentException("read timeout (ms) must be >= 0");
            }
            String str = this.clientId;
            if (str == null) {
                throw new IllegalArgumentException("client ID cannot be null");
            }
            if (!str.matches(ExperimentApplicationSetup.CLIENT_ID_REGEX)) {
                throw new IllegalArgumentException("client ID must match [A-Za-z][A-Za-z0-9]*");
            }
            String str2 = this.appVersion;
            if (str2 == null) {
                throw new IllegalArgumentException("app version cannot be null");
            }
            if (str2.matches(ExperimentApplicationSetup.APP_VERSION_REGEX)) {
                return new ExperimentApplicationSetup(this.isProd, this.applicationContext, this.connectTimeoutMs, this.readTimeoutMs, this.clientId, this.appVersion, this.dataCaptureTracker, this.nonProdBaseUrlOverride);
            }
            throw new IllegalArgumentException("app version must match [0-9]+(\\.[0-9]+)*");
        }

        public Builder withAppVersion(String str) {
            this.appVersion = str;
            return this;
        }

        public Builder withApplicationContext(Context context) {
            this.applicationContext = context;
            return this;
        }

        public Builder withClientId(String str) {
            this.clientId = str;
            return this;
        }

        public Builder withConnectTimeoutMs(int i14) {
            this.connectTimeoutMs = i14;
            return this;
        }

        public Builder withDataCaptureTracker(DataCaptureTracker dataCaptureTracker) {
            this.dataCaptureTracker = dataCaptureTracker;
            return this;
        }

        public Builder withNonProdBaseUrlOverride(String str) {
            this.nonProdBaseUrlOverride = str;
            return this;
        }

        public Builder withReadTimeoutMs(int i14) {
            this.readTimeoutMs = i14;
            return this;
        }

        private Builder(boolean z14, int i14, int i15) {
            this.isProd = z14;
            this.connectTimeoutMs = i14;
            this.readTimeoutMs = i15;
        }
    }

    public static Builder builder(boolean z14) {
        int i14 = 15000;
        return new Builder(z14, i14, i14);
    }

    public String getAppVersion() {
        return this.appVersion;
    }

    public Context getApplicationContext() {
        return this.applicationContext;
    }

    public String getClientId() {
        return this.clientId;
    }

    public int getConnectTimeoutMs() {
        return this.connectTimeoutMs;
    }

    public DataCaptureTracker getDataCaptureTracker() {
        return this.dataCaptureTracker;
    }

    public String getNonProdBaseUrlOverride() {
        return this.nonProdBaseUrlOverride;
    }

    public int getReadTimeoutMs() {
        return this.readTimeoutMs;
    }

    public boolean isProd() {
        return this.isProd;
    }

    private ExperimentApplicationSetup(boolean z14, Context context, int i14, int i15, String str, String str2, DataCaptureTracker dataCaptureTracker, String str3) {
        this.isProd = z14;
        this.applicationContext = context;
        this.connectTimeoutMs = i14;
        this.readTimeoutMs = i15;
        this.clientId = str;
        this.appVersion = str2;
        this.dataCaptureTracker = dataCaptureTracker;
        this.nonProdBaseUrlOverride = str3;
    }
}
