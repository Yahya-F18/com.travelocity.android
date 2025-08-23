package com.p063eg.clickstream.partner_central_clickstream.schema_v1.android_sdk;

import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import np3.InterfaceC55851c;
import org.jetbrains.annotations.NotNull;

/* compiled from: DeviceInformation.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u0000 !2\u00020\u0001:\u0002 !B5\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\bJ\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J9\u0010\u0019\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001R \u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR \u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\n\"\u0004\b\u000e\u0010\fR \u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\n\"\u0004\b\u0014\u0010\f¨\u0006\""}, m122960d2 = {"Lcom/eg/clickstream/partner_central_clickstream/schema_v1/android_sdk/DeviceInformation;", "", "userAgent", "", "deviceType", "Lcom/eg/clickstream/partner_central_clickstream/schema_v1/android_sdk/DeviceType;", "deviceOs", "deviceOsVersion", "(Ljava/lang/String;Lcom/eg/clickstream/partner_central_clickstream/schema_v1/android_sdk/DeviceType;Ljava/lang/String;Ljava/lang/String;)V", "getDeviceOs", "()Ljava/lang/String;", "setDeviceOs", "(Ljava/lang/String;)V", "getDeviceOsVersion", "setDeviceOsVersion", "getDeviceType", "()Lcom/eg/clickstream/partner_central_clickstream/schema_v1/android_sdk/DeviceType;", "setDeviceType", "(Lcom/eg/clickstream/partner_central_clickstream/schema_v1/android_sdk/DeviceType;)V", "getUserAgent", "setUserAgent", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "Builder", "Companion", "clickstream-sdk-android_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* loaded from: classes13.dex */
public final /* data */ class DeviceInformation {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @InterfaceC55851c("device_os")
    private String deviceOs;

    @InterfaceC55851c("device_os_version")
    private String deviceOsVersion;

    @InterfaceC55851c("device_type")
    private DeviceType deviceType;

    @InterfaceC55851c("user_agent")
    private String userAgent;

    /* compiled from: DeviceInformation.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007\b\u0000¢\u0006\u0002\u0010\u0002J\u0006\u0010\t\u001a\u00020\nJ\u0010\u0010\u0003\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004J\u0010\u0010\u0005\u001a\u00020\u00002\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004J\u0010\u0010\u0006\u001a\u00020\u00002\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007J\u0010\u0010\b\u001a\u00020\u00002\b\u0010\b\u001a\u0004\u0018\u00010\u0004R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000b"}, m122960d2 = {"Lcom/eg/clickstream/partner_central_clickstream/schema_v1/android_sdk/DeviceInformation$Builder;", "", "()V", "deviceOs", "", "deviceOsVersion", "deviceType", "Lcom/eg/clickstream/partner_central_clickstream/schema_v1/android_sdk/DeviceType;", "userAgent", "build", "Lcom/eg/clickstream/partner_central_clickstream/schema_v1/android_sdk/DeviceInformation;", "clickstream-sdk-android_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    public static final class Builder {
        private String deviceOs;
        private String deviceOsVersion;
        private DeviceType deviceType;
        private String userAgent;

        @NotNull
        public final DeviceInformation build() {
            return new DeviceInformation(this.userAgent, this.deviceType, this.deviceOs, this.deviceOsVersion);
        }

        @NotNull
        public final Builder deviceOs(String deviceOs) {
            this.deviceOs = deviceOs;
            return this;
        }

        @NotNull
        public final Builder deviceOsVersion(String deviceOsVersion) {
            this.deviceOsVersion = deviceOsVersion;
            return this;
        }

        @NotNull
        public final Builder deviceType(DeviceType deviceType) {
            this.deviceType = deviceType;
            return this;
        }

        @NotNull
        public final Builder userAgent(String userAgent) {
            this.userAgent = userAgent;
            return this;
        }
    }

    /* compiled from: DeviceInformation.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0007¨\u0006\u0005"}, m122960d2 = {"Lcom/eg/clickstream/partner_central_clickstream/schema_v1/android_sdk/DeviceInformation$Companion;", "", "()V", "builder", "Lcom/eg/clickstream/partner_central_clickstream/schema_v1/android_sdk/DeviceInformation$Builder;", "clickstream-sdk-android_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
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

    public DeviceInformation() {
        this(null, null, null, null, 15, null);
    }

    @JvmStatic
    @NotNull
    public static final Builder builder() {
        return INSTANCE.builder();
    }

    public static /* synthetic */ DeviceInformation copy$default(DeviceInformation deviceInformation, String str, DeviceType deviceType, String str2, String str3, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = deviceInformation.userAgent;
        }
        if ((i14 & 2) != 0) {
            deviceType = deviceInformation.deviceType;
        }
        if ((i14 & 4) != 0) {
            str2 = deviceInformation.deviceOs;
        }
        if ((i14 & 8) != 0) {
            str3 = deviceInformation.deviceOsVersion;
        }
        return deviceInformation.copy(str, deviceType, str2, str3);
    }

    /* renamed from: component1, reason: from getter */
    public final String getUserAgent() {
        return this.userAgent;
    }

    /* renamed from: component2, reason: from getter */
    public final DeviceType getDeviceType() {
        return this.deviceType;
    }

    /* renamed from: component3, reason: from getter */
    public final String getDeviceOs() {
        return this.deviceOs;
    }

    /* renamed from: component4, reason: from getter */
    public final String getDeviceOsVersion() {
        return this.deviceOsVersion;
    }

    @NotNull
    public final DeviceInformation copy(String userAgent, DeviceType deviceType, String deviceOs, String deviceOsVersion) {
        return new DeviceInformation(userAgent, deviceType, deviceOs, deviceOsVersion);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DeviceInformation)) {
            return false;
        }
        DeviceInformation deviceInformation = (DeviceInformation) other;
        return Intrinsics.m123810e(this.userAgent, deviceInformation.userAgent) && this.deviceType == deviceInformation.deviceType && Intrinsics.m123810e(this.deviceOs, deviceInformation.deviceOs) && Intrinsics.m123810e(this.deviceOsVersion, deviceInformation.deviceOsVersion);
    }

    public final String getDeviceOs() {
        return this.deviceOs;
    }

    public final String getDeviceOsVersion() {
        return this.deviceOsVersion;
    }

    public final DeviceType getDeviceType() {
        return this.deviceType;
    }

    public final String getUserAgent() {
        return this.userAgent;
    }

    public int hashCode() {
        String str = this.userAgent;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        DeviceType deviceType = this.deviceType;
        int iHashCode2 = (iHashCode + (deviceType == null ? 0 : deviceType.hashCode())) * 31;
        String str2 = this.deviceOs;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.deviceOsVersion;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public final void setDeviceOs(String str) {
        this.deviceOs = str;
    }

    public final void setDeviceOsVersion(String str) {
        this.deviceOsVersion = str;
    }

    public final void setDeviceType(DeviceType deviceType) {
        this.deviceType = deviceType;
    }

    public final void setUserAgent(String str) {
        this.userAgent = str;
    }

    @NotNull
    public String toString() {
        return "DeviceInformation(userAgent=" + this.userAgent + ", deviceType=" + this.deviceType + ", deviceOs=" + this.deviceOs + ", deviceOsVersion=" + this.deviceOsVersion + ")";
    }

    public DeviceInformation(String str, DeviceType deviceType, String str2, String str3) {
        this.userAgent = str;
        this.deviceType = deviceType;
        this.deviceOs = str2;
        this.deviceOsVersion = str3;
    }

    public /* synthetic */ DeviceInformation(String str, DeviceType deviceType, String str2, String str3, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : str, (i14 & 2) != 0 ? null : deviceType, (i14 & 4) != 0 ? null : str2, (i14 & 8) != 0 ? null : str3);
    }
}
