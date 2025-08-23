package com.expedia.bookings.shaketoreport.service;

import com.expedia.analytics.legacy.carnival.model.CarnivalConstants;
import com.expedia.bookings.utils.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import np3.InterfaceC55851c;
import org.jetbrains.annotations.NotNull;

/* compiled from: DirectWordMetaData.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B]\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u000f\u001a\u00020\u0003HÂ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÂ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÂ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÂ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÂ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÂ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÂ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÂ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÂ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÂ\u0003Jo\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001R\u0010\u0010\u0002\u001a\u00020\u00038\u0002X\u0083\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u00020\u00038\u0002X\u0083\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u00020\u00038\u0002X\u0083\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u00020\u00038\u0002X\u0083\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u00020\u00038\u0002X\u0083\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u00020\u00038\u0002X\u0083\u0004¢\u0006\u0002\n\u0000¨\u0006 "}, m122960d2 = {"Lcom/expedia/bookings/shaketoreport/service/DirectWordMetaData;", "", Constants.APP_VERSION_COOKIE, "", "brand", CarnivalConstants.APP_OPEN_LAUNCH_RELAUNCH_DUAID, "screen", "topic", "pageName", "lob", "path", "severity", "deviceType", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "equals", "", "other", "hashCode", "", "toString", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class DirectWordMetaData {
    public static final int $stable = 0;

    @InterfaceC55851c("appversion")
    @NotNull
    private final String appVersion;

    @NotNull
    private final String brand;

    @InterfaceC55851c("device_type")
    @NotNull
    private final String deviceType;

    @NotNull
    private final String duaid;

    @InterfaceC55851c("LOB")
    @NotNull
    private final String lob;

    @InterfaceC55851c("page_name")
    @NotNull
    private final String pageName;

    @InterfaceC55851c("visit_reason")
    @NotNull
    private final String path;
    private final String screen;

    @InterfaceC55851c("severity")
    @NotNull
    private final String severity;

    @NotNull
    private final String topic;

    public DirectWordMetaData(@NotNull String appVersion, @NotNull String brand, @NotNull String duaid, String str, @NotNull String topic, @NotNull String pageName, @NotNull String lob, @NotNull String path, @NotNull String severity, @NotNull String deviceType) {
        Intrinsics.checkNotNullParameter(appVersion, "appVersion");
        Intrinsics.checkNotNullParameter(brand, "brand");
        Intrinsics.checkNotNullParameter(duaid, "duaid");
        Intrinsics.checkNotNullParameter(topic, "topic");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        Intrinsics.checkNotNullParameter(lob, "lob");
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(severity, "severity");
        Intrinsics.checkNotNullParameter(deviceType, "deviceType");
        this.appVersion = appVersion;
        this.brand = brand;
        this.duaid = duaid;
        this.screen = str;
        this.topic = topic;
        this.pageName = pageName;
        this.lob = lob;
        this.path = path;
        this.severity = severity;
        this.deviceType = deviceType;
    }

    /* renamed from: component1, reason: from getter */
    private final String getAppVersion() {
        return this.appVersion;
    }

    /* renamed from: component10, reason: from getter */
    private final String getDeviceType() {
        return this.deviceType;
    }

    /* renamed from: component2, reason: from getter */
    private final String getBrand() {
        return this.brand;
    }

    /* renamed from: component3, reason: from getter */
    private final String getDuaid() {
        return this.duaid;
    }

    /* renamed from: component4, reason: from getter */
    private final String getScreen() {
        return this.screen;
    }

    /* renamed from: component5, reason: from getter */
    private final String getTopic() {
        return this.topic;
    }

    /* renamed from: component6, reason: from getter */
    private final String getPageName() {
        return this.pageName;
    }

    /* renamed from: component7, reason: from getter */
    private final String getLob() {
        return this.lob;
    }

    /* renamed from: component8, reason: from getter */
    private final String getPath() {
        return this.path;
    }

    /* renamed from: component9, reason: from getter */
    private final String getSeverity() {
        return this.severity;
    }

    public static /* synthetic */ DirectWordMetaData copy$default(DirectWordMetaData directWordMetaData, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = directWordMetaData.appVersion;
        }
        if ((i14 & 2) != 0) {
            str2 = directWordMetaData.brand;
        }
        if ((i14 & 4) != 0) {
            str3 = directWordMetaData.duaid;
        }
        if ((i14 & 8) != 0) {
            str4 = directWordMetaData.screen;
        }
        if ((i14 & 16) != 0) {
            str5 = directWordMetaData.topic;
        }
        if ((i14 & 32) != 0) {
            str6 = directWordMetaData.pageName;
        }
        if ((i14 & 64) != 0) {
            str7 = directWordMetaData.lob;
        }
        if ((i14 & 128) != 0) {
            str8 = directWordMetaData.path;
        }
        if ((i14 & 256) != 0) {
            str9 = directWordMetaData.severity;
        }
        if ((i14 & 512) != 0) {
            str10 = directWordMetaData.deviceType;
        }
        String str11 = str9;
        String str12 = str10;
        String str13 = str7;
        String str14 = str8;
        String str15 = str5;
        String str16 = str6;
        return directWordMetaData.copy(str, str2, str3, str4, str15, str16, str13, str14, str11, str12);
    }

    @NotNull
    public final DirectWordMetaData copy(@NotNull String appVersion, @NotNull String brand, @NotNull String duaid, String screen, @NotNull String topic, @NotNull String pageName, @NotNull String lob, @NotNull String path, @NotNull String severity, @NotNull String deviceType) {
        Intrinsics.checkNotNullParameter(appVersion, "appVersion");
        Intrinsics.checkNotNullParameter(brand, "brand");
        Intrinsics.checkNotNullParameter(duaid, "duaid");
        Intrinsics.checkNotNullParameter(topic, "topic");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        Intrinsics.checkNotNullParameter(lob, "lob");
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(severity, "severity");
        Intrinsics.checkNotNullParameter(deviceType, "deviceType");
        return new DirectWordMetaData(appVersion, brand, duaid, screen, topic, pageName, lob, path, severity, deviceType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DirectWordMetaData)) {
            return false;
        }
        DirectWordMetaData directWordMetaData = (DirectWordMetaData) other;
        return Intrinsics.m123810e(this.appVersion, directWordMetaData.appVersion) && Intrinsics.m123810e(this.brand, directWordMetaData.brand) && Intrinsics.m123810e(this.duaid, directWordMetaData.duaid) && Intrinsics.m123810e(this.screen, directWordMetaData.screen) && Intrinsics.m123810e(this.topic, directWordMetaData.topic) && Intrinsics.m123810e(this.pageName, directWordMetaData.pageName) && Intrinsics.m123810e(this.lob, directWordMetaData.lob) && Intrinsics.m123810e(this.path, directWordMetaData.path) && Intrinsics.m123810e(this.severity, directWordMetaData.severity) && Intrinsics.m123810e(this.deviceType, directWordMetaData.deviceType);
    }

    public int hashCode() {
        int iHashCode = ((((this.appVersion.hashCode() * 31) + this.brand.hashCode()) * 31) + this.duaid.hashCode()) * 31;
        String str = this.screen;
        return ((((((((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.topic.hashCode()) * 31) + this.pageName.hashCode()) * 31) + this.lob.hashCode()) * 31) + this.path.hashCode()) * 31) + this.severity.hashCode()) * 31) + this.deviceType.hashCode();
    }

    @NotNull
    public String toString() {
        return "DirectWordMetaData(appVersion=" + this.appVersion + ", brand=" + this.brand + ", duaid=" + this.duaid + ", screen=" + this.screen + ", topic=" + this.topic + ", pageName=" + this.pageName + ", lob=" + this.lob + ", path=" + this.path + ", severity=" + this.severity + ", deviceType=" + this.deviceType + ")";
    }

    public /* synthetic */ DirectWordMetaData(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, str5, (i14 & 32) != 0 ? "dogfoodIntake" : str6, str7, str8, str9, (i14 & 512) != 0 ? "Android" : str10);
    }
}
