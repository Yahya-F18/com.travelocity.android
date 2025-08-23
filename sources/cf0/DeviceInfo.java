package cf0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: DeviceInfo.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0086\b\u0018\u00002\u00020\u0001BY\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\u0002\u0012\u0006\u0010\f\u001a\u00020\u0002\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u0012R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001a\u001a\u0004\b\u001c\u0010\u0012R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001a\u001a\u0004\b\u001e\u0010\u0012R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001a\u001a\u0004\b\u001d\u0010\u0012R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b \u0010\u001a\u001a\u0004\b\"\u0010\u0012R\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b#\u0010\u001a\u001a\u0004\b$\u0010\u0012R\u0017\u0010\u000b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b$\u0010\u001a\u001a\u0004\b%\u0010\u0012R\u0017\u0010\f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010\u001a\u001a\u0004\b\u0019\u0010\u0012R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b#\u0010'¨\u0006("}, m122960d2 = {"Lcf0/b;", "", "", "deviceName", "deviceBrand", "deviceModel", "Lcf0/c;", "deviceType", "deviceBuildId", "osName", "osMajorVersion", "osVersion", "architecture", "", "numberOfDisplays", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcf0/c;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "e", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "Lcf0/c;", PhoneLaunchActivity.TAG, "()Lcf0/c;", "i", "g", "h", "j", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "dd-sdk-android-core_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
/* renamed from: cf0.b, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class DeviceInfo {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String deviceName;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String deviceBrand;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String deviceModel;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final EnumC8118c deviceType;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final String deviceBuildId;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final String osName;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final String osMajorVersion;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final String osVersion;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @NotNull
    public final String architecture;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final Integer numberOfDisplays;

    public DeviceInfo(@NotNull String deviceName, @NotNull String deviceBrand, @NotNull String deviceModel, @NotNull EnumC8118c deviceType, @NotNull String deviceBuildId, @NotNull String osName, @NotNull String osMajorVersion, @NotNull String osVersion, @NotNull String architecture, Integer num) {
        Intrinsics.checkNotNullParameter(deviceName, "deviceName");
        Intrinsics.checkNotNullParameter(deviceBrand, "deviceBrand");
        Intrinsics.checkNotNullParameter(deviceModel, "deviceModel");
        Intrinsics.checkNotNullParameter(deviceType, "deviceType");
        Intrinsics.checkNotNullParameter(deviceBuildId, "deviceBuildId");
        Intrinsics.checkNotNullParameter(osName, "osName");
        Intrinsics.checkNotNullParameter(osMajorVersion, "osMajorVersion");
        Intrinsics.checkNotNullParameter(osVersion, "osVersion");
        Intrinsics.checkNotNullParameter(architecture, "architecture");
        this.deviceName = deviceName;
        this.deviceBrand = deviceBrand;
        this.deviceModel = deviceModel;
        this.deviceType = deviceType;
        this.deviceBuildId = deviceBuildId;
        this.osName = osName;
        this.osMajorVersion = osMajorVersion;
        this.osVersion = osVersion;
        this.architecture = architecture;
        this.numberOfDisplays = num;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getArchitecture() {
        return this.architecture;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getDeviceBrand() {
        return this.deviceBrand;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getDeviceBuildId() {
        return this.deviceBuildId;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getDeviceModel() {
        return this.deviceModel;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final String getDeviceName() {
        return this.deviceName;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DeviceInfo)) {
            return false;
        }
        DeviceInfo deviceInfo = (DeviceInfo) other;
        return Intrinsics.m123810e(this.deviceName, deviceInfo.deviceName) && Intrinsics.m123810e(this.deviceBrand, deviceInfo.deviceBrand) && Intrinsics.m123810e(this.deviceModel, deviceInfo.deviceModel) && this.deviceType == deviceInfo.deviceType && Intrinsics.m123810e(this.deviceBuildId, deviceInfo.deviceBuildId) && Intrinsics.m123810e(this.osName, deviceInfo.osName) && Intrinsics.m123810e(this.osMajorVersion, deviceInfo.osMajorVersion) && Intrinsics.m123810e(this.osVersion, deviceInfo.osVersion) && Intrinsics.m123810e(this.architecture, deviceInfo.architecture) && Intrinsics.m123810e(this.numberOfDisplays, deviceInfo.numberOfDisplays);
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final EnumC8118c getDeviceType() {
        return this.deviceType;
    }

    /* renamed from: g, reason: from getter */
    public final Integer getNumberOfDisplays() {
        return this.numberOfDisplays;
    }

    @NotNull
    /* renamed from: h, reason: from getter */
    public final String getOsMajorVersion() {
        return this.osMajorVersion;
    }

    public int hashCode() {
        int iHashCode = ((((((((((((((((this.deviceName.hashCode() * 31) + this.deviceBrand.hashCode()) * 31) + this.deviceModel.hashCode()) * 31) + this.deviceType.hashCode()) * 31) + this.deviceBuildId.hashCode()) * 31) + this.osName.hashCode()) * 31) + this.osMajorVersion.hashCode()) * 31) + this.osVersion.hashCode()) * 31) + this.architecture.hashCode()) * 31;
        Integer num = this.numberOfDisplays;
        return iHashCode + (num == null ? 0 : num.hashCode());
    }

    @NotNull
    /* renamed from: i, reason: from getter */
    public final String getOsName() {
        return this.osName;
    }

    @NotNull
    /* renamed from: j, reason: from getter */
    public final String getOsVersion() {
        return this.osVersion;
    }

    @NotNull
    public String toString() {
        return "DeviceInfo(deviceName=" + this.deviceName + ", deviceBrand=" + this.deviceBrand + ", deviceModel=" + this.deviceModel + ", deviceType=" + this.deviceType + ", deviceBuildId=" + this.deviceBuildId + ", osName=" + this.osName + ", osMajorVersion=" + this.osMajorVersion + ", osVersion=" + this.osVersion + ", architecture=" + this.architecture + ", numberOfDisplays=" + this.numberOfDisplays + ")";
    }
}
