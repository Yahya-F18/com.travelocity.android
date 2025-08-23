package com.expedia.performance.analytics.collector.p136v2.model;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: DataStreamCollectorRequestV2.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001c\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 %2\u00020\u0001:\u0001%BI\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003JY\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\"\u001a\u00020#HÖ\u0001J\t\u0010$\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000eR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000eR\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000e¨\u0006&"}, m122960d2 = {"Lcom/expedia/performance/analytics/collector/v2/model/DataStreamCollectorDeviceInformationV2;", "", "deviceModel", "", "deviceManufacturer", "deviceOs", "deviceOsVersion", "deviceLocale", "deviceTimeZoneOffset", "networkType", "backgroundFetchEnabled", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getDeviceModel", "()Ljava/lang/String;", "getDeviceManufacturer", "getDeviceOs", "getDeviceOsVersion", "getDeviceLocale", "getDeviceTimeZoneOffset", "getNetworkType", "getBackgroundFetchEnabled", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "PerformanceTracker_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final /* data */ class DataStreamCollectorDeviceInformationV2 {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final DataStreamCollectorDeviceInformationV2 UNKNOWN = new DataStreamCollectorDeviceInformationV2("unknown", "unknown", null, "unknown", "unknown", "unknown", "unknown", "unknown", 4, null);

    @NotNull
    private final String backgroundFetchEnabled;

    @NotNull
    private final String deviceLocale;

    @NotNull
    private final String deviceManufacturer;

    @NotNull
    private final String deviceModel;

    @NotNull
    private final String deviceOs;

    @NotNull
    private final String deviceOsVersion;

    @NotNull
    private final String deviceTimeZoneOffset;

    @NotNull
    private final String networkType;

    /* compiled from: DataStreamCollectorRequestV2.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/performance/analytics/collector/v2/model/DataStreamCollectorDeviceInformationV2$Companion;", "", "<init>", "()V", "UNKNOWN", "Lcom/expedia/performance/analytics/collector/v2/model/DataStreamCollectorDeviceInformationV2;", "getUNKNOWN", "()Lcom/expedia/performance/analytics/collector/v2/model/DataStreamCollectorDeviceInformationV2;", "PerformanceTracker_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final DataStreamCollectorDeviceInformationV2 getUNKNOWN() {
            return DataStreamCollectorDeviceInformationV2.UNKNOWN;
        }

        private Companion() {
        }
    }

    public DataStreamCollectorDeviceInformationV2(@NotNull String deviceModel, @NotNull String deviceManufacturer, @NotNull String deviceOs, @NotNull String deviceOsVersion, @NotNull String deviceLocale, @NotNull String deviceTimeZoneOffset, @NotNull String networkType, @NotNull String backgroundFetchEnabled) {
        Intrinsics.checkNotNullParameter(deviceModel, "deviceModel");
        Intrinsics.checkNotNullParameter(deviceManufacturer, "deviceManufacturer");
        Intrinsics.checkNotNullParameter(deviceOs, "deviceOs");
        Intrinsics.checkNotNullParameter(deviceOsVersion, "deviceOsVersion");
        Intrinsics.checkNotNullParameter(deviceLocale, "deviceLocale");
        Intrinsics.checkNotNullParameter(deviceTimeZoneOffset, "deviceTimeZoneOffset");
        Intrinsics.checkNotNullParameter(networkType, "networkType");
        Intrinsics.checkNotNullParameter(backgroundFetchEnabled, "backgroundFetchEnabled");
        this.deviceModel = deviceModel;
        this.deviceManufacturer = deviceManufacturer;
        this.deviceOs = deviceOs;
        this.deviceOsVersion = deviceOsVersion;
        this.deviceLocale = deviceLocale;
        this.deviceTimeZoneOffset = deviceTimeZoneOffset;
        this.networkType = networkType;
        this.backgroundFetchEnabled = backgroundFetchEnabled;
    }

    public static /* synthetic */ DataStreamCollectorDeviceInformationV2 copy$default(DataStreamCollectorDeviceInformationV2 dataStreamCollectorDeviceInformationV2, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = dataStreamCollectorDeviceInformationV2.deviceModel;
        }
        if ((i14 & 2) != 0) {
            str2 = dataStreamCollectorDeviceInformationV2.deviceManufacturer;
        }
        if ((i14 & 4) != 0) {
            str3 = dataStreamCollectorDeviceInformationV2.deviceOs;
        }
        if ((i14 & 8) != 0) {
            str4 = dataStreamCollectorDeviceInformationV2.deviceOsVersion;
        }
        if ((i14 & 16) != 0) {
            str5 = dataStreamCollectorDeviceInformationV2.deviceLocale;
        }
        if ((i14 & 32) != 0) {
            str6 = dataStreamCollectorDeviceInformationV2.deviceTimeZoneOffset;
        }
        if ((i14 & 64) != 0) {
            str7 = dataStreamCollectorDeviceInformationV2.networkType;
        }
        if ((i14 & 128) != 0) {
            str8 = dataStreamCollectorDeviceInformationV2.backgroundFetchEnabled;
        }
        String str9 = str7;
        String str10 = str8;
        String str11 = str5;
        String str12 = str6;
        return dataStreamCollectorDeviceInformationV2.copy(str, str2, str3, str4, str11, str12, str9, str10);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getDeviceModel() {
        return this.deviceModel;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getDeviceManufacturer() {
        return this.deviceManufacturer;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getDeviceOs() {
        return this.deviceOs;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final String getDeviceOsVersion() {
        return this.deviceOsVersion;
    }

    @NotNull
    /* renamed from: component5, reason: from getter */
    public final String getDeviceLocale() {
        return this.deviceLocale;
    }

    @NotNull
    /* renamed from: component6, reason: from getter */
    public final String getDeviceTimeZoneOffset() {
        return this.deviceTimeZoneOffset;
    }

    @NotNull
    /* renamed from: component7, reason: from getter */
    public final String getNetworkType() {
        return this.networkType;
    }

    @NotNull
    /* renamed from: component8, reason: from getter */
    public final String getBackgroundFetchEnabled() {
        return this.backgroundFetchEnabled;
    }

    @NotNull
    public final DataStreamCollectorDeviceInformationV2 copy(@NotNull String deviceModel, @NotNull String deviceManufacturer, @NotNull String deviceOs, @NotNull String deviceOsVersion, @NotNull String deviceLocale, @NotNull String deviceTimeZoneOffset, @NotNull String networkType, @NotNull String backgroundFetchEnabled) {
        Intrinsics.checkNotNullParameter(deviceModel, "deviceModel");
        Intrinsics.checkNotNullParameter(deviceManufacturer, "deviceManufacturer");
        Intrinsics.checkNotNullParameter(deviceOs, "deviceOs");
        Intrinsics.checkNotNullParameter(deviceOsVersion, "deviceOsVersion");
        Intrinsics.checkNotNullParameter(deviceLocale, "deviceLocale");
        Intrinsics.checkNotNullParameter(deviceTimeZoneOffset, "deviceTimeZoneOffset");
        Intrinsics.checkNotNullParameter(networkType, "networkType");
        Intrinsics.checkNotNullParameter(backgroundFetchEnabled, "backgroundFetchEnabled");
        return new DataStreamCollectorDeviceInformationV2(deviceModel, deviceManufacturer, deviceOs, deviceOsVersion, deviceLocale, deviceTimeZoneOffset, networkType, backgroundFetchEnabled);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DataStreamCollectorDeviceInformationV2)) {
            return false;
        }
        DataStreamCollectorDeviceInformationV2 dataStreamCollectorDeviceInformationV2 = (DataStreamCollectorDeviceInformationV2) other;
        return Intrinsics.m123810e(this.deviceModel, dataStreamCollectorDeviceInformationV2.deviceModel) && Intrinsics.m123810e(this.deviceManufacturer, dataStreamCollectorDeviceInformationV2.deviceManufacturer) && Intrinsics.m123810e(this.deviceOs, dataStreamCollectorDeviceInformationV2.deviceOs) && Intrinsics.m123810e(this.deviceOsVersion, dataStreamCollectorDeviceInformationV2.deviceOsVersion) && Intrinsics.m123810e(this.deviceLocale, dataStreamCollectorDeviceInformationV2.deviceLocale) && Intrinsics.m123810e(this.deviceTimeZoneOffset, dataStreamCollectorDeviceInformationV2.deviceTimeZoneOffset) && Intrinsics.m123810e(this.networkType, dataStreamCollectorDeviceInformationV2.networkType) && Intrinsics.m123810e(this.backgroundFetchEnabled, dataStreamCollectorDeviceInformationV2.backgroundFetchEnabled);
    }

    @NotNull
    public final String getBackgroundFetchEnabled() {
        return this.backgroundFetchEnabled;
    }

    @NotNull
    public final String getDeviceLocale() {
        return this.deviceLocale;
    }

    @NotNull
    public final String getDeviceManufacturer() {
        return this.deviceManufacturer;
    }

    @NotNull
    public final String getDeviceModel() {
        return this.deviceModel;
    }

    @NotNull
    public final String getDeviceOs() {
        return this.deviceOs;
    }

    @NotNull
    public final String getDeviceOsVersion() {
        return this.deviceOsVersion;
    }

    @NotNull
    public final String getDeviceTimeZoneOffset() {
        return this.deviceTimeZoneOffset;
    }

    @NotNull
    public final String getNetworkType() {
        return this.networkType;
    }

    public int hashCode() {
        return (((((((((((((this.deviceModel.hashCode() * 31) + this.deviceManufacturer.hashCode()) * 31) + this.deviceOs.hashCode()) * 31) + this.deviceOsVersion.hashCode()) * 31) + this.deviceLocale.hashCode()) * 31) + this.deviceTimeZoneOffset.hashCode()) * 31) + this.networkType.hashCode()) * 31) + this.backgroundFetchEnabled.hashCode();
    }

    @NotNull
    public String toString() {
        return "DataStreamCollectorDeviceInformationV2(deviceModel=" + this.deviceModel + ", deviceManufacturer=" + this.deviceManufacturer + ", deviceOs=" + this.deviceOs + ", deviceOsVersion=" + this.deviceOsVersion + ", deviceLocale=" + this.deviceLocale + ", deviceTimeZoneOffset=" + this.deviceTimeZoneOffset + ", networkType=" + this.networkType + ", backgroundFetchEnabled=" + this.backgroundFetchEnabled + ")";
    }

    public /* synthetic */ DataStreamCollectorDeviceInformationV2(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i14 & 4) != 0 ? "android" : str3, str4, str5, str6, str7, str8);
    }
}
