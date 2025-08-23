package com.onetrust.otpublishers.headless.Public.DataModel;

import androidx.annotation.NonNull;

/* loaded from: classes11.dex */
public class OTRenameProfileParams {

    /* renamed from: a */
    public String f65026a;

    /* renamed from: b */
    public String f65027b;

    /* renamed from: c */
    public String f65028c;

    public static class OTRenameProfileParamsBuilder {

        /* renamed from: a */
        public String f65029a;

        /* renamed from: b */
        public String f65030b;

        /* renamed from: c */
        public String f65031c;

        @NonNull
        public static OTRenameProfileParamsBuilder newInstance() {
            return new OTRenameProfileParamsBuilder();
        }

        @NonNull
        public OTRenameProfileParams build() {
            return new OTRenameProfileParams(this);
        }

        public OTRenameProfileParamsBuilder setIdentifierType(@NonNull String str) {
            this.f65031c = str;
            return this;
        }

        public OTRenameProfileParamsBuilder setNewProfileID(@NonNull String str) {
            this.f65030b = str;
            return this;
        }

        public OTRenameProfileParamsBuilder setOldProfileID(@NonNull String str) {
            this.f65029a = str;
            return this;
        }
    }

    public OTRenameProfileParams(@NonNull OTRenameProfileParamsBuilder oTRenameProfileParamsBuilder) {
        this.f65026a = oTRenameProfileParamsBuilder.f65029a;
        this.f65027b = oTRenameProfileParamsBuilder.f65030b;
        this.f65028c = oTRenameProfileParamsBuilder.f65031c;
    }

    public String getIdentifierType() {
        return this.f65028c;
    }

    public String getNewProfileID() {
        return this.f65027b;
    }

    public String getOldProfileID() {
        return this.f65026a;
    }

    @NonNull
    public String toString() {
        return "OTProfileSyncParams{oldProfileID=" + this.f65026a + ", newProfileID='" + this.f65027b + "', identifierType='" + this.f65028c + "'}";
    }
}
