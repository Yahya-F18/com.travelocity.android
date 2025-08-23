package cg0;

import cf0.EnumC8118c;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: NoOpAndroidInfoProvider.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\t\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\f\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\n\u0010\u0006\u001a\u0004\b\u000b\u0010\bR\u001a\u0010\u000e\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\r\u0010\bR\u001a\u0010\u0014\u001a\u00020\u000f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0016\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0015\u0010\u0006\u001a\u0004\b\n\u0010\bR\u001a\u0010\u0017\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\r\u0010\u0006\u001a\u0004\b\u0015\u0010\bR\u001a\u0010\u0019\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0018\u0010\u0006\u001a\u0004\b\u0010\u0010\bR\u001a\u0010\u001b\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u001a\u0010\u0006\u001a\u0004\b\u0018\u0010\bR\u001a\u0010\u001c\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0007\u0010\u0006\u001a\u0004\b\u0005\u0010\bR\u001c\u0010!\u001a\u0004\u0018\u00010\u001d8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001a\u0010 ¨\u0006\""}, m122960d2 = {"Lcg0/f;", "Lcg0/a;", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "i", "()Ljava/lang/String;", "deviceName", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "deviceBrand", PhoneLaunchActivity.TAG, "deviceModel", "Lcf0/c;", "d", "Lcf0/c;", "getDeviceType", "()Lcf0/c;", "deviceType", "e", "deviceBuildId", "osName", "g", "osMajorVersion", "h", "osVersion", "architecture", "", "j", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "numberOfDisplays", "dd-sdk-android-core_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
/* renamed from: cg0.f */
/* loaded from: classes17.dex */
public final class C8157f implements InterfaceC8152a {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final String deviceName = "";

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final String deviceBrand = "";

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final String deviceModel = "";

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final EnumC8118c deviceType = EnumC8118c.MOBILE;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final String deviceBuildId = "";

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final String osName = "";

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final String osMajorVersion = "";

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final String osVersion = "";

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final String architecture = "";

    /* renamed from: j, reason: from kotlin metadata */
    public final Integer numberOfDisplays;

    @Override // cg0.InterfaceC8152a
    @NotNull
    /* renamed from: a, reason: from getter */
    public String getArchitecture() {
        return this.architecture;
    }

    @Override // cg0.InterfaceC8152a
    @NotNull
    /* renamed from: b, reason: from getter */
    public String getDeviceBuildId() {
        return this.deviceBuildId;
    }

    @Override // cg0.InterfaceC8152a
    @NotNull
    /* renamed from: c, reason: from getter */
    public String getDeviceBrand() {
        return this.deviceBrand;
    }

    @Override // cg0.InterfaceC8152a
    @NotNull
    /* renamed from: d, reason: from getter */
    public String getOsMajorVersion() {
        return this.osMajorVersion;
    }

    @Override // cg0.InterfaceC8152a
    @NotNull
    /* renamed from: e, reason: from getter */
    public String getOsName() {
        return this.osName;
    }

    @Override // cg0.InterfaceC8152a
    @NotNull
    /* renamed from: f, reason: from getter */
    public String getDeviceModel() {
        return this.deviceModel;
    }

    @Override // cg0.InterfaceC8152a
    @NotNull
    /* renamed from: g, reason: from getter */
    public String getOsVersion() {
        return this.osVersion;
    }

    @Override // cg0.InterfaceC8152a
    @NotNull
    public EnumC8118c getDeviceType() {
        return this.deviceType;
    }

    @Override // cg0.InterfaceC8152a
    /* renamed from: h, reason: from getter */
    public Integer getNumberOfDisplays() {
        return this.numberOfDisplays;
    }

    @Override // cg0.InterfaceC8152a
    @NotNull
    /* renamed from: i, reason: from getter */
    public String getDeviceName() {
        return this.deviceName;
    }
}
