package com.expedia.bookings.data.clientlog;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ConfigDownloadStatusClientLog.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00062\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/data/clientlog/ConfigDownloadStatusClientLog;", "", "pageName", "", "deviceType", "status", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Z)V", "getPageName", "()Ljava/lang/String;", "getDeviceType", "getStatus", "()Z", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class ConfigDownloadStatusClientLog {

    @NotNull
    private final String deviceType;

    @NotNull
    private final String pageName;
    private final boolean status;

    public ConfigDownloadStatusClientLog(@NotNull String pageName, @NotNull String deviceType, boolean z14) {
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        Intrinsics.checkNotNullParameter(deviceType, "deviceType");
        this.pageName = pageName;
        this.deviceType = deviceType;
        this.status = z14;
    }

    public static /* synthetic */ ConfigDownloadStatusClientLog copy$default(ConfigDownloadStatusClientLog configDownloadStatusClientLog, String str, String str2, boolean z14, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = configDownloadStatusClientLog.pageName;
        }
        if ((i14 & 2) != 0) {
            str2 = configDownloadStatusClientLog.deviceType;
        }
        if ((i14 & 4) != 0) {
            z14 = configDownloadStatusClientLog.status;
        }
        return configDownloadStatusClientLog.copy(str, str2, z14);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getPageName() {
        return this.pageName;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getDeviceType() {
        return this.deviceType;
    }

    /* renamed from: component3, reason: from getter */
    public final boolean getStatus() {
        return this.status;
    }

    @NotNull
    public final ConfigDownloadStatusClientLog copy(@NotNull String pageName, @NotNull String deviceType, boolean status) {
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        Intrinsics.checkNotNullParameter(deviceType, "deviceType");
        return new ConfigDownloadStatusClientLog(pageName, deviceType, status);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ConfigDownloadStatusClientLog)) {
            return false;
        }
        ConfigDownloadStatusClientLog configDownloadStatusClientLog = (ConfigDownloadStatusClientLog) other;
        return Intrinsics.m123810e(this.pageName, configDownloadStatusClientLog.pageName) && Intrinsics.m123810e(this.deviceType, configDownloadStatusClientLog.deviceType) && this.status == configDownloadStatusClientLog.status;
    }

    @NotNull
    public final String getDeviceType() {
        return this.deviceType;
    }

    @NotNull
    public final String getPageName() {
        return this.pageName;
    }

    public final boolean getStatus() {
        return this.status;
    }

    public int hashCode() {
        return (((this.pageName.hashCode() * 31) + this.deviceType.hashCode()) * 31) + Boolean.hashCode(this.status);
    }

    @NotNull
    public String toString() {
        return "ConfigDownloadStatusClientLog(pageName=" + this.pageName + ", deviceType=" + this.deviceType + ", status=" + this.status + ")";
    }
}
