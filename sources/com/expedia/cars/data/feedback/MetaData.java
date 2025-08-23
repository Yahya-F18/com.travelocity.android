package com.expedia.cars.data.feedback;

import android.os.Build;
import com.expedia.analytics.legacy.carnival.model.CarnivalConstants;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import np3.InterfaceC55851c;
import org.jetbrains.annotations.NotNull;

/* compiled from: MetaData.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003JO\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020 HÖ\u0001J\t\u0010!\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0016\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0016\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0016\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\rR\u0016\u0010\t\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\r¨\u0006\""}, m122960d2 = {"Lcom/expedia/cars/data/feedback/MetaData;", "", "currentUrl", "", "tuid", CarnivalConstants.APP_OPEN_LAUNCH_RELAUNCH_DUAID, "guid", "mobileOs", "osVersion", "deviceId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getCurrentUrl", "()Ljava/lang/String;", "getTuid", "getDuaid", "getGuid", "getMobileOs", "getOsVersion", "getDeviceId", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "", "toString", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class MetaData {
    public static final int $stable = 0;

    @InterfaceC55851c("current_url")
    @NotNull
    private final String currentUrl;

    @InterfaceC55851c(C20314k.a.f69544p)
    @NotNull
    private final String deviceId;

    @InterfaceC55851c(CarnivalConstants.APP_OPEN_LAUNCH_RELAUNCH_DUAID)
    @NotNull
    private final String duaid;

    @InterfaceC55851c("guid")
    @NotNull
    private final String guid;

    @InterfaceC55851c("mobile_os")
    @NotNull
    private final String mobileOs;

    @InterfaceC55851c("os_version")
    @NotNull
    private final String osVersion;

    @InterfaceC55851c("tuid")
    @NotNull
    private final String tuid;

    public MetaData(@NotNull String currentUrl, @NotNull String tuid, @NotNull String duaid, @NotNull String guid, @NotNull String mobileOs, @NotNull String osVersion, @NotNull String deviceId) {
        Intrinsics.checkNotNullParameter(currentUrl, "currentUrl");
        Intrinsics.checkNotNullParameter(tuid, "tuid");
        Intrinsics.checkNotNullParameter(duaid, "duaid");
        Intrinsics.checkNotNullParameter(guid, "guid");
        Intrinsics.checkNotNullParameter(mobileOs, "mobileOs");
        Intrinsics.checkNotNullParameter(osVersion, "osVersion");
        Intrinsics.checkNotNullParameter(deviceId, "deviceId");
        this.currentUrl = currentUrl;
        this.tuid = tuid;
        this.duaid = duaid;
        this.guid = guid;
        this.mobileOs = mobileOs;
        this.osVersion = osVersion;
        this.deviceId = deviceId;
    }

    public static /* synthetic */ MetaData copy$default(MetaData metaData, String str, String str2, String str3, String str4, String str5, String str6, String str7, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = metaData.currentUrl;
        }
        if ((i14 & 2) != 0) {
            str2 = metaData.tuid;
        }
        if ((i14 & 4) != 0) {
            str3 = metaData.duaid;
        }
        if ((i14 & 8) != 0) {
            str4 = metaData.guid;
        }
        if ((i14 & 16) != 0) {
            str5 = metaData.mobileOs;
        }
        if ((i14 & 32) != 0) {
            str6 = metaData.osVersion;
        }
        if ((i14 & 64) != 0) {
            str7 = metaData.deviceId;
        }
        String str8 = str6;
        String str9 = str7;
        String str10 = str5;
        String str11 = str3;
        return metaData.copy(str, str2, str11, str4, str10, str8, str9);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getCurrentUrl() {
        return this.currentUrl;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getTuid() {
        return this.tuid;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getDuaid() {
        return this.duaid;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final String getGuid() {
        return this.guid;
    }

    @NotNull
    /* renamed from: component5, reason: from getter */
    public final String getMobileOs() {
        return this.mobileOs;
    }

    @NotNull
    /* renamed from: component6, reason: from getter */
    public final String getOsVersion() {
        return this.osVersion;
    }

    @NotNull
    /* renamed from: component7, reason: from getter */
    public final String getDeviceId() {
        return this.deviceId;
    }

    @NotNull
    public final MetaData copy(@NotNull String currentUrl, @NotNull String tuid, @NotNull String duaid, @NotNull String guid, @NotNull String mobileOs, @NotNull String osVersion, @NotNull String deviceId) {
        Intrinsics.checkNotNullParameter(currentUrl, "currentUrl");
        Intrinsics.checkNotNullParameter(tuid, "tuid");
        Intrinsics.checkNotNullParameter(duaid, "duaid");
        Intrinsics.checkNotNullParameter(guid, "guid");
        Intrinsics.checkNotNullParameter(mobileOs, "mobileOs");
        Intrinsics.checkNotNullParameter(osVersion, "osVersion");
        Intrinsics.checkNotNullParameter(deviceId, "deviceId");
        return new MetaData(currentUrl, tuid, duaid, guid, mobileOs, osVersion, deviceId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MetaData)) {
            return false;
        }
        MetaData metaData = (MetaData) other;
        return Intrinsics.m123810e(this.currentUrl, metaData.currentUrl) && Intrinsics.m123810e(this.tuid, metaData.tuid) && Intrinsics.m123810e(this.duaid, metaData.duaid) && Intrinsics.m123810e(this.guid, metaData.guid) && Intrinsics.m123810e(this.mobileOs, metaData.mobileOs) && Intrinsics.m123810e(this.osVersion, metaData.osVersion) && Intrinsics.m123810e(this.deviceId, metaData.deviceId);
    }

    @NotNull
    public final String getCurrentUrl() {
        return this.currentUrl;
    }

    @NotNull
    public final String getDeviceId() {
        return this.deviceId;
    }

    @NotNull
    public final String getDuaid() {
        return this.duaid;
    }

    @NotNull
    public final String getGuid() {
        return this.guid;
    }

    @NotNull
    public final String getMobileOs() {
        return this.mobileOs;
    }

    @NotNull
    public final String getOsVersion() {
        return this.osVersion;
    }

    @NotNull
    public final String getTuid() {
        return this.tuid;
    }

    public int hashCode() {
        return (((((((((((this.currentUrl.hashCode() * 31) + this.tuid.hashCode()) * 31) + this.duaid.hashCode()) * 31) + this.guid.hashCode()) * 31) + this.mobileOs.hashCode()) * 31) + this.osVersion.hashCode()) * 31) + this.deviceId.hashCode();
    }

    @NotNull
    public String toString() {
        return "MetaData(currentUrl=" + this.currentUrl + ", tuid=" + this.tuid + ", duaid=" + this.duaid + ", guid=" + this.guid + ", mobileOs=" + this.mobileOs + ", osVersion=" + this.osVersion + ", deviceId=" + this.deviceId + ")";
    }

    public /* synthetic */ MetaData(String str, String str2, String str3, String str4, String str5, String str6, String str7, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, (i14 & 16) != 0 ? "Android" : str5, (i14 & 32) != 0 ? Build.VERSION.RELEASE : str6, (i14 & 64) != 0 ? Build.DEVICE : str7);
    }
}
