package com.onetrust.otpublishers.headless.Public.DataModel;

import androidx.annotation.NonNull;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;

/* loaded from: classes11.dex */
public class OTSdkParams {

    /* renamed from: a */
    public final String f65032a;

    /* renamed from: b */
    public final String f65033b;

    /* renamed from: c */
    public final String f65034c;

    /* renamed from: d */
    public final OTProfileSyncParams f65035d;

    /* renamed from: e */
    public final OTUXParams f65036e;

    /* renamed from: f */
    public final String f65037f;

    /* renamed from: g */
    public final String f65038g;

    /* renamed from: h */
    public final boolean f65039h;

    public static class SdkParamsBuilder {

        /* renamed from: a */
        public String f65040a;

        /* renamed from: b */
        public String f65041b;

        /* renamed from: c */
        public String f65042c;

        /* renamed from: d */
        public OTProfileSyncParams f65043d;

        /* renamed from: e */
        public String f65044e;

        /* renamed from: f */
        public String f65045f;

        /* renamed from: g */
        public OTUXParams f65046g;

        /* renamed from: h */
        public boolean f65047h;

        @NonNull
        public static SdkParamsBuilder newInstance() {
            return new SdkParamsBuilder();
        }

        @NonNull
        public OTSdkParams build() {
            return new OTSdkParams(this);
        }

        @NonNull
        public SdkParamsBuilder setAPIVersion(@NonNull String str) {
            this.f65042c = str;
            return this;
        }

        @NonNull
        public SdkParamsBuilder setOTCountryCode(@NonNull String str) {
            this.f65040a = str;
            return this;
        }

        @NonNull
        public SdkParamsBuilder setOTRegionCode(@NonNull String str) {
            this.f65041b = str;
            return this;
        }

        @NonNull
        public SdkParamsBuilder setOTUXParams(@NonNull OTUXParams oTUXParams) {
            this.f65046g = oTUXParams;
            return this;
        }

        @NonNull
        @Deprecated
        public SdkParamsBuilder setOtBannerHeightRatio(@NonNull String str) {
            OTLogger.m55341a(5, "OneTrust", "setOtBannerHeightRatio() method is deprecated and eventually will get removed from SDK. Please configure the banner height from OT admin UI template settings");
            this.f65045f = str;
            return this;
        }

        @NonNull
        public SdkParamsBuilder setProfileSyncParams(@NonNull OTProfileSyncParams oTProfileSyncParams) {
            this.f65043d = oTProfileSyncParams;
            return this;
        }

        @NonNull
        public SdkParamsBuilder setSyncWebSDKConsent(boolean z14) {
            this.f65047h = z14;
            return this;
        }

        @NonNull
        public SdkParamsBuilder shouldCreateProfile(@NonNull String str) {
            this.f65044e = str;
            return this;
        }
    }

    public OTSdkParams(@NonNull SdkParamsBuilder sdkParamsBuilder) {
        this.f65032a = sdkParamsBuilder.f65040a;
        this.f65033b = sdkParamsBuilder.f65041b;
        this.f65034c = sdkParamsBuilder.f65042c;
        this.f65035d = sdkParamsBuilder.f65043d;
        this.f65037f = sdkParamsBuilder.f65044e;
        this.f65038g = sdkParamsBuilder.f65045f;
        this.f65036e = sdkParamsBuilder.f65046g;
        this.f65039h = sdkParamsBuilder.f65047h;
    }

    public String getCreateProfile() {
        return this.f65037f;
    }

    public String getOTCountryCode() {
        return this.f65032a;
    }

    public String getOTRegionCode() {
        return this.f65033b;
    }

    public String getOTSdkAPIVersion() {
        return this.f65034c;
    }

    public OTUXParams getOTUXParams() {
        return this.f65036e;
    }

    public String getOtBannerHeight() {
        return this.f65038g;
    }

    public OTProfileSyncParams getOtProfileSyncParams() {
        return this.f65035d;
    }

    public boolean getSyncWebSDKConsent() {
        return this.f65039h;
    }
}
