package com.expedia.bookings.data.device;

import com.salesforce.marketingcloud.storage.p158db.C20314k;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: UserDevice.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cBK\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\r\u001a\u00020\u0003HÂ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÂ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÂ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÂ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÂ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÂ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÂ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÂ\u0003JY\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001d"}, m122960d2 = {"Lcom/expedia/bookings/data/device/UserDevice;", "", "deviceId", "", "deviceType", "vendorName", "deviceToken", "applicationName", "applicationVersion", "siteName", C20314k.a.f69542n, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class UserDevice {

    @NotNull
    private static final Companion Companion = new Companion(null);

    @Deprecated
    @NotNull
    public static final String DEFAULT_DEVICE_TYPE = "ANDROID";

    @Deprecated
    @NotNull
    public static final String DEFAULT_VENDOR_NAME = "FIREBASE";

    @NotNull
    private final String applicationName;

    @NotNull
    private final String applicationVersion;

    @NotNull
    private final String deviceId;

    @NotNull
    private final String deviceToken;

    @NotNull
    private final String deviceType;

    @NotNull
    private final String locale;

    @NotNull
    private final String siteName;

    @NotNull
    private final String vendorName;

    /* compiled from: UserDevice.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, m122960d2 = {"Lcom/expedia/bookings/data/device/UserDevice$Companion;", "", "<init>", "()V", "DEFAULT_DEVICE_TYPE", "", "DEFAULT_VENDOR_NAME", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public UserDevice(@NotNull String deviceId, @NotNull String deviceType, @NotNull String vendorName, @NotNull String deviceToken, @NotNull String applicationName, @NotNull String applicationVersion, @NotNull String siteName, @NotNull String locale) {
        Intrinsics.checkNotNullParameter(deviceId, "deviceId");
        Intrinsics.checkNotNullParameter(deviceType, "deviceType");
        Intrinsics.checkNotNullParameter(vendorName, "vendorName");
        Intrinsics.checkNotNullParameter(deviceToken, "deviceToken");
        Intrinsics.checkNotNullParameter(applicationName, "applicationName");
        Intrinsics.checkNotNullParameter(applicationVersion, "applicationVersion");
        Intrinsics.checkNotNullParameter(siteName, "siteName");
        Intrinsics.checkNotNullParameter(locale, "locale");
        this.deviceId = deviceId;
        this.deviceType = deviceType;
        this.vendorName = vendorName;
        this.deviceToken = deviceToken;
        this.applicationName = applicationName;
        this.applicationVersion = applicationVersion;
        this.siteName = siteName;
        this.locale = locale;
    }

    /* renamed from: component1, reason: from getter */
    private final String getDeviceId() {
        return this.deviceId;
    }

    /* renamed from: component2, reason: from getter */
    private final String getDeviceType() {
        return this.deviceType;
    }

    /* renamed from: component3, reason: from getter */
    private final String getVendorName() {
        return this.vendorName;
    }

    /* renamed from: component4, reason: from getter */
    private final String getDeviceToken() {
        return this.deviceToken;
    }

    /* renamed from: component5, reason: from getter */
    private final String getApplicationName() {
        return this.applicationName;
    }

    /* renamed from: component6, reason: from getter */
    private final String getApplicationVersion() {
        return this.applicationVersion;
    }

    /* renamed from: component7, reason: from getter */
    private final String getSiteName() {
        return this.siteName;
    }

    /* renamed from: component8, reason: from getter */
    private final String getLocale() {
        return this.locale;
    }

    public static /* synthetic */ UserDevice copy$default(UserDevice userDevice, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = userDevice.deviceId;
        }
        if ((i14 & 2) != 0) {
            str2 = userDevice.deviceType;
        }
        if ((i14 & 4) != 0) {
            str3 = userDevice.vendorName;
        }
        if ((i14 & 8) != 0) {
            str4 = userDevice.deviceToken;
        }
        if ((i14 & 16) != 0) {
            str5 = userDevice.applicationName;
        }
        if ((i14 & 32) != 0) {
            str6 = userDevice.applicationVersion;
        }
        if ((i14 & 64) != 0) {
            str7 = userDevice.siteName;
        }
        if ((i14 & 128) != 0) {
            str8 = userDevice.locale;
        }
        String str9 = str7;
        String str10 = str8;
        String str11 = str5;
        String str12 = str6;
        return userDevice.copy(str, str2, str3, str4, str11, str12, str9, str10);
    }

    @NotNull
    public final UserDevice copy(@NotNull String deviceId, @NotNull String deviceType, @NotNull String vendorName, @NotNull String deviceToken, @NotNull String applicationName, @NotNull String applicationVersion, @NotNull String siteName, @NotNull String locale) {
        Intrinsics.checkNotNullParameter(deviceId, "deviceId");
        Intrinsics.checkNotNullParameter(deviceType, "deviceType");
        Intrinsics.checkNotNullParameter(vendorName, "vendorName");
        Intrinsics.checkNotNullParameter(deviceToken, "deviceToken");
        Intrinsics.checkNotNullParameter(applicationName, "applicationName");
        Intrinsics.checkNotNullParameter(applicationVersion, "applicationVersion");
        Intrinsics.checkNotNullParameter(siteName, "siteName");
        Intrinsics.checkNotNullParameter(locale, "locale");
        return new UserDevice(deviceId, deviceType, vendorName, deviceToken, applicationName, applicationVersion, siteName, locale);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UserDevice)) {
            return false;
        }
        UserDevice userDevice = (UserDevice) other;
        return Intrinsics.m123810e(this.deviceId, userDevice.deviceId) && Intrinsics.m123810e(this.deviceType, userDevice.deviceType) && Intrinsics.m123810e(this.vendorName, userDevice.vendorName) && Intrinsics.m123810e(this.deviceToken, userDevice.deviceToken) && Intrinsics.m123810e(this.applicationName, userDevice.applicationName) && Intrinsics.m123810e(this.applicationVersion, userDevice.applicationVersion) && Intrinsics.m123810e(this.siteName, userDevice.siteName) && Intrinsics.m123810e(this.locale, userDevice.locale);
    }

    public int hashCode() {
        return (((((((((((((this.deviceId.hashCode() * 31) + this.deviceType.hashCode()) * 31) + this.vendorName.hashCode()) * 31) + this.deviceToken.hashCode()) * 31) + this.applicationName.hashCode()) * 31) + this.applicationVersion.hashCode()) * 31) + this.siteName.hashCode()) * 31) + this.locale.hashCode();
    }

    @NotNull
    public String toString() {
        return "UserDevice(deviceId=" + this.deviceId + ", deviceType=" + this.deviceType + ", vendorName=" + this.vendorName + ", deviceToken=" + this.deviceToken + ", applicationName=" + this.applicationName + ", applicationVersion=" + this.applicationVersion + ", siteName=" + this.siteName + ", locale=" + this.locale + ")";
    }

    public /* synthetic */ UserDevice(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i14 & 2) != 0 ? "ANDROID" : str2, (i14 & 4) != 0 ? DEFAULT_VENDOR_NAME : str3, str4, str5, str6, str7, str8);
    }
}
