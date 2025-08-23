package com.p063eg.clickstream.api;

import java.io.Serializable;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ClickstreamEvent.kt */
@Deprecated
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007R\u0014\u0010\t\u001a\u00020\u0003X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u0007¨\u0006\u0015"}, m122960d2 = {"Lcom/eg/clickstream/api/DeviceInformation;", "Ljava/io/Serializable;", "device_os", "", "device_os_version", "(Ljava/lang/String;Ljava/lang/String;)V", "getDevice_os", "()Ljava/lang/String;", "getDevice_os_version", "device_type", "getDevice_type", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "clickstream-sdk-android_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* loaded from: classes12.dex */
public final /* data */ class DeviceInformation implements Serializable {

    @NotNull
    private final String device_os;

    @NotNull
    private final String device_os_version;

    @NotNull
    private final String device_type;

    public DeviceInformation(@NotNull String device_os, @NotNull String device_os_version) {
        Intrinsics.checkNotNullParameter(device_os, "device_os");
        Intrinsics.checkNotNullParameter(device_os_version, "device_os_version");
        this.device_os = device_os;
        this.device_os_version = device_os_version;
        this.device_type = "Mobile";
    }

    public static /* synthetic */ DeviceInformation copy$default(DeviceInformation deviceInformation, String str, String str2, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = deviceInformation.device_os;
        }
        if ((i14 & 2) != 0) {
            str2 = deviceInformation.device_os_version;
        }
        return deviceInformation.copy(str, str2);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getDevice_os() {
        return this.device_os;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getDevice_os_version() {
        return this.device_os_version;
    }

    @NotNull
    public final DeviceInformation copy(@NotNull String device_os, @NotNull String device_os_version) {
        Intrinsics.checkNotNullParameter(device_os, "device_os");
        Intrinsics.checkNotNullParameter(device_os_version, "device_os_version");
        return new DeviceInformation(device_os, device_os_version);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DeviceInformation)) {
            return false;
        }
        DeviceInformation deviceInformation = (DeviceInformation) other;
        return Intrinsics.m123810e(this.device_os, deviceInformation.device_os) && Intrinsics.m123810e(this.device_os_version, deviceInformation.device_os_version);
    }

    @NotNull
    public final String getDevice_os() {
        return this.device_os;
    }

    @NotNull
    public final String getDevice_os_version() {
        return this.device_os_version;
    }

    @NotNull
    public final String getDevice_type() {
        return this.device_type;
    }

    public int hashCode() {
        return (this.device_os.hashCode() * 31) + this.device_os_version.hashCode();
    }

    @NotNull
    public String toString() {
        return "DeviceInformation(device_os=" + this.device_os + ", device_os_version=" + this.device_os_version + ")";
    }
}
