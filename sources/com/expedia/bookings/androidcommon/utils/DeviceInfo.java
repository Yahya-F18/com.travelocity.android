package com.expedia.bookings.androidcommon.utils;

import com.expedia.bookings.jacoco.NoTestCoverageGenerated;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: DeviceInfoProvider.kt */
@NoTestCoverageGenerated
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0018\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B?\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\fJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0006HÆ\u0003JR\u0010\u001a\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\t\u001a\u00020\u0006HÆ\u0001¢\u0006\u0002\u0010\u001bJ\u0013\u0010\u001c\u001a\u00020\u00032\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\t\u0010 \u001a\u00020\u0006HÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u0002\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u000eR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0011\u0010\t\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010¨\u0006!"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/utils/DeviceInfo;", "", "isRooted", "", "isEmulator", "deviceCarrierName", "", "deviceMCC", "deviceMNC", "deviceTimezone", "<init>", "(Ljava/lang/Boolean;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "()Z", "getDeviceCarrierName", "()Ljava/lang/String;", "getDeviceMCC", "getDeviceMNC", "getDeviceTimezone", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Ljava/lang/Boolean;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/expedia/bookings/androidcommon/utils/DeviceInfo;", "equals", "other", "hashCode", "", "toString", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class DeviceInfo {
    public static final int $stable = 0;
    private final String deviceCarrierName;
    private final String deviceMCC;
    private final String deviceMNC;

    @NotNull
    private final String deviceTimezone;
    private final boolean isEmulator;
    private final Boolean isRooted;

    public DeviceInfo(Boolean bool, boolean z14, String str, String str2, String str3, @NotNull String deviceTimezone) {
        Intrinsics.checkNotNullParameter(deviceTimezone, "deviceTimezone");
        this.isRooted = bool;
        this.isEmulator = z14;
        this.deviceCarrierName = str;
        this.deviceMCC = str2;
        this.deviceMNC = str3;
        this.deviceTimezone = deviceTimezone;
    }

    public static /* synthetic */ DeviceInfo copy$default(DeviceInfo deviceInfo, Boolean bool, boolean z14, String str, String str2, String str3, String str4, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            bool = deviceInfo.isRooted;
        }
        if ((i14 & 2) != 0) {
            z14 = deviceInfo.isEmulator;
        }
        if ((i14 & 4) != 0) {
            str = deviceInfo.deviceCarrierName;
        }
        if ((i14 & 8) != 0) {
            str2 = deviceInfo.deviceMCC;
        }
        if ((i14 & 16) != 0) {
            str3 = deviceInfo.deviceMNC;
        }
        if ((i14 & 32) != 0) {
            str4 = deviceInfo.deviceTimezone;
        }
        String str5 = str3;
        String str6 = str4;
        return deviceInfo.copy(bool, z14, str, str2, str5, str6);
    }

    /* renamed from: component1, reason: from getter */
    public final Boolean getIsRooted() {
        return this.isRooted;
    }

    /* renamed from: component2, reason: from getter */
    public final boolean getIsEmulator() {
        return this.isEmulator;
    }

    /* renamed from: component3, reason: from getter */
    public final String getDeviceCarrierName() {
        return this.deviceCarrierName;
    }

    /* renamed from: component4, reason: from getter */
    public final String getDeviceMCC() {
        return this.deviceMCC;
    }

    /* renamed from: component5, reason: from getter */
    public final String getDeviceMNC() {
        return this.deviceMNC;
    }

    @NotNull
    /* renamed from: component6, reason: from getter */
    public final String getDeviceTimezone() {
        return this.deviceTimezone;
    }

    @NotNull
    public final DeviceInfo copy(Boolean isRooted, boolean isEmulator, String deviceCarrierName, String deviceMCC, String deviceMNC, @NotNull String deviceTimezone) {
        Intrinsics.checkNotNullParameter(deviceTimezone, "deviceTimezone");
        return new DeviceInfo(isRooted, isEmulator, deviceCarrierName, deviceMCC, deviceMNC, deviceTimezone);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DeviceInfo)) {
            return false;
        }
        DeviceInfo deviceInfo = (DeviceInfo) other;
        return Intrinsics.m123810e(this.isRooted, deviceInfo.isRooted) && this.isEmulator == deviceInfo.isEmulator && Intrinsics.m123810e(this.deviceCarrierName, deviceInfo.deviceCarrierName) && Intrinsics.m123810e(this.deviceMCC, deviceInfo.deviceMCC) && Intrinsics.m123810e(this.deviceMNC, deviceInfo.deviceMNC) && Intrinsics.m123810e(this.deviceTimezone, deviceInfo.deviceTimezone);
    }

    public final String getDeviceCarrierName() {
        return this.deviceCarrierName;
    }

    public final String getDeviceMCC() {
        return this.deviceMCC;
    }

    public final String getDeviceMNC() {
        return this.deviceMNC;
    }

    @NotNull
    public final String getDeviceTimezone() {
        return this.deviceTimezone;
    }

    public int hashCode() {
        Boolean bool = this.isRooted;
        int iHashCode = (((bool == null ? 0 : bool.hashCode()) * 31) + Boolean.hashCode(this.isEmulator)) * 31;
        String str = this.deviceCarrierName;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.deviceMCC;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.deviceMNC;
        return ((iHashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31) + this.deviceTimezone.hashCode();
    }

    public final boolean isEmulator() {
        return this.isEmulator;
    }

    public final Boolean isRooted() {
        return this.isRooted;
    }

    @NotNull
    public String toString() {
        return "DeviceInfo(isRooted=" + this.isRooted + ", isEmulator=" + this.isEmulator + ", deviceCarrierName=" + this.deviceCarrierName + ", deviceMCC=" + this.deviceMCC + ", deviceMNC=" + this.deviceMNC + ", deviceTimezone=" + this.deviceTimezone + ")";
    }
}
