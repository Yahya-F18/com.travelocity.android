package com.onetrust.otpublishers.headless.Public.DataModel;

import androidx.annotation.NonNull;

/* loaded from: classes11.dex */
public class OTProfileSyncParams {

    /* renamed from: a */
    public String f65014a;

    /* renamed from: b */
    public String f65015b;

    /* renamed from: c */
    public String f65016c;

    /* renamed from: d */
    public String f65017d;

    /* renamed from: e */
    public String f65018e;

    /* renamed from: f */
    public String f65019f;

    public static class OTProfileSyncParamsBuilder {

        /* renamed from: a */
        public String f65020a;

        /* renamed from: b */
        public String f65021b;

        /* renamed from: c */
        public String f65022c;

        /* renamed from: d */
        public String f65023d;

        /* renamed from: e */
        public String f65024e;

        /* renamed from: f */
        public String f65025f;

        @NonNull
        public static OTProfileSyncParamsBuilder newInstance() {
            return new OTProfileSyncParamsBuilder();
        }

        @NonNull
        public OTProfileSyncParams build() {
            return new OTProfileSyncParams(this);
        }

        public OTProfileSyncParamsBuilder setIdentifier(@NonNull String str) {
            this.f65021b = str;
            return this;
        }

        public OTProfileSyncParamsBuilder setIdentifierType(@NonNull String str) {
            this.f65022c = str;
            return this;
        }

        public OTProfileSyncParamsBuilder setSyncGroupId(@NonNull String str) {
            this.f65025f = str;
            return this;
        }

        public OTProfileSyncParamsBuilder setSyncProfile(@NonNull String str) {
            this.f65020a = str;
            return this;
        }

        public OTProfileSyncParamsBuilder setSyncProfileAuth(@NonNull String str) {
            this.f65023d = str;
            return this;
        }

        public OTProfileSyncParamsBuilder setTenantId(@NonNull String str) {
            this.f65024e = str;
            return this;
        }
    }

    public OTProfileSyncParams(@NonNull OTProfileSyncParamsBuilder oTProfileSyncParamsBuilder) {
        this.f65014a = oTProfileSyncParamsBuilder.f65020a;
        this.f65015b = oTProfileSyncParamsBuilder.f65021b;
        this.f65016c = oTProfileSyncParamsBuilder.f65022c;
        this.f65017d = oTProfileSyncParamsBuilder.f65023d;
        this.f65018e = oTProfileSyncParamsBuilder.f65024e;
        this.f65019f = oTProfileSyncParamsBuilder.f65025f;
    }

    public String getIdentifier() {
        return this.f65015b;
    }

    public String getIdentifierType() {
        return this.f65016c;
    }

    public String getSyncGroupId() {
        return this.f65019f;
    }

    public String getSyncProfile() {
        return this.f65014a;
    }

    public String getSyncProfileAuth() {
        return this.f65017d;
    }

    public String getTenantId() {
        return this.f65018e;
    }

    @NonNull
    public String toString() {
        return "OTProfileSyncParams{syncProfile=" + this.f65014a + ", identifier='" + this.f65015b + "', identifierType='" + this.f65016c + "', syncProfileAuth='" + this.f65017d + "', tenantId='" + this.f65018e + "', syncGroupId='" + this.f65019f + "'}";
    }
}
