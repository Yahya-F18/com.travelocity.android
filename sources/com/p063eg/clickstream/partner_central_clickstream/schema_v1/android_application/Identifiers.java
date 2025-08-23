package com.p063eg.clickstream.partner_central_clickstream.schema_v1.android_application;

import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import np3.InterfaceC55851c;
import org.jetbrains.annotations.NotNull;

/* compiled from: Identifiers.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u0000 \u001a2\u00020\u0001:\u0002\u0019\u001aB)\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0006J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R \u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR \u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\b\"\u0004\b\f\u0010\nR \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\b\"\u0004\b\u000e\u0010\n¨\u0006\u001b"}, m122960d2 = {"Lcom/eg/clickstream/partner_central_clickstream/schema_v1/android_application/Identifiers;", "", "deviceUserAgentId", "", "advertiserId", "advertisingId", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAdvertiserId", "()Ljava/lang/String;", "setAdvertiserId", "(Ljava/lang/String;)V", "getAdvertisingId", "setAdvertisingId", "getDeviceUserAgentId", "setDeviceUserAgentId", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "Builder", "Companion", "clickstream-sdk-android_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* loaded from: classes13.dex */
public final /* data */ class Identifiers {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @InterfaceC55851c("advertiser_id")
    private String advertiserId;

    @InterfaceC55851c("advertising_id")
    private String advertisingId;

    @InterfaceC55851c("device_user_agent_id")
    private String deviceUserAgentId;

    /* compiled from: Identifiers.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007\b\u0000¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004J\u0010\u0010\u0005\u001a\u00020\u00002\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004J\u0006\u0010\u0007\u001a\u00020\bJ\u0010\u0010\u0006\u001a\u00020\u00002\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\t"}, m122960d2 = {"Lcom/eg/clickstream/partner_central_clickstream/schema_v1/android_application/Identifiers$Builder;", "", "()V", "advertiserId", "", "advertisingId", "deviceUserAgentId", "build", "Lcom/eg/clickstream/partner_central_clickstream/schema_v1/android_application/Identifiers;", "clickstream-sdk-android_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    public static final class Builder {
        private String advertiserId;
        private String advertisingId;
        private String deviceUserAgentId;

        @NotNull
        public final Builder advertiserId(String advertiserId) {
            this.advertiserId = advertiserId;
            return this;
        }

        @NotNull
        public final Builder advertisingId(String advertisingId) {
            this.advertisingId = advertisingId;
            return this;
        }

        @NotNull
        public final Identifiers build() {
            return new Identifiers(this.deviceUserAgentId, this.advertiserId, this.advertisingId);
        }

        @NotNull
        public final Builder deviceUserAgentId(String deviceUserAgentId) {
            this.deviceUserAgentId = deviceUserAgentId;
            return this;
        }
    }

    /* compiled from: Identifiers.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0007¨\u0006\u0005"}, m122960d2 = {"Lcom/eg/clickstream/partner_central_clickstream/schema_v1/android_application/Identifiers$Companion;", "", "()V", "builder", "Lcom/eg/clickstream/partner_central_clickstream/schema_v1/android_application/Identifiers$Builder;", "clickstream-sdk-android_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final Builder builder() {
            return new Builder();
        }

        private Companion() {
        }
    }

    public Identifiers() {
        this(null, null, null, 7, null);
    }

    @JvmStatic
    @NotNull
    public static final Builder builder() {
        return INSTANCE.builder();
    }

    public static /* synthetic */ Identifiers copy$default(Identifiers identifiers, String str, String str2, String str3, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = identifiers.deviceUserAgentId;
        }
        if ((i14 & 2) != 0) {
            str2 = identifiers.advertiserId;
        }
        if ((i14 & 4) != 0) {
            str3 = identifiers.advertisingId;
        }
        return identifiers.copy(str, str2, str3);
    }

    /* renamed from: component1, reason: from getter */
    public final String getDeviceUserAgentId() {
        return this.deviceUserAgentId;
    }

    /* renamed from: component2, reason: from getter */
    public final String getAdvertiserId() {
        return this.advertiserId;
    }

    /* renamed from: component3, reason: from getter */
    public final String getAdvertisingId() {
        return this.advertisingId;
    }

    @NotNull
    public final Identifiers copy(String deviceUserAgentId, String advertiserId, String advertisingId) {
        return new Identifiers(deviceUserAgentId, advertiserId, advertisingId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Identifiers)) {
            return false;
        }
        Identifiers identifiers = (Identifiers) other;
        return Intrinsics.m123810e(this.deviceUserAgentId, identifiers.deviceUserAgentId) && Intrinsics.m123810e(this.advertiserId, identifiers.advertiserId) && Intrinsics.m123810e(this.advertisingId, identifiers.advertisingId);
    }

    public final String getAdvertiserId() {
        return this.advertiserId;
    }

    public final String getAdvertisingId() {
        return this.advertisingId;
    }

    public final String getDeviceUserAgentId() {
        return this.deviceUserAgentId;
    }

    public int hashCode() {
        String str = this.deviceUserAgentId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.advertiserId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.advertisingId;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final void setAdvertiserId(String str) {
        this.advertiserId = str;
    }

    public final void setAdvertisingId(String str) {
        this.advertisingId = str;
    }

    public final void setDeviceUserAgentId(String str) {
        this.deviceUserAgentId = str;
    }

    @NotNull
    public String toString() {
        return "Identifiers(deviceUserAgentId=" + this.deviceUserAgentId + ", advertiserId=" + this.advertiserId + ", advertisingId=" + this.advertisingId + ")";
    }

    public Identifiers(String str, String str2, String str3) {
        this.deviceUserAgentId = str;
        this.advertiserId = str2;
        this.advertisingId = str3;
    }

    public /* synthetic */ Identifiers(String str, String str2, String str3, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : str, (i14 & 2) != 0 ? null : str2, (i14 & 4) != 0 ? null : str3);
    }
}
