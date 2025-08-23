package com.expedia.performance.analytics.collector.p136v2.model;

import com.expedia.p125lx.common.MapConstants;
import com.google.android.libraries.places.api.model.PlaceTypes;
import com.salesforce.marketingcloud.storage.p158db.C20311h;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: DataStreamCollectorRequestV2.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001eB7\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0006HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0006HÆ\u0003J=\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0006HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000f¨\u0006\u001f"}, m122960d2 = {"Lcom/expedia/performance/analytics/collector/v2/model/DataStreamCollectorPerformanceMetricsGeolocationV2;", "", C20311h.a.f69492b, "", C20311h.a.f69493c, "countryCode", "", PlaceTypes.CONTINENT, "postalCode", "<init>", "(DDLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getLatitude", "()D", "getLongitude", "getCountryCode", "()Ljava/lang/String;", "getContinent", "getPostalCode", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "PerformanceTracker_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final /* data */ class DataStreamCollectorPerformanceMetricsGeolocationV2 {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final DataStreamCollectorPerformanceMetricsGeolocationV2 UNKNOWN = new DataStreamCollectorPerformanceMetricsGeolocationV2(MapConstants.DEFAULT_COORDINATE, MapConstants.DEFAULT_COORDINATE, "unknown", "unknown", null, 19, null);

    @NotNull
    private final String continent;

    @NotNull
    private final String countryCode;
    private final double latitude;
    private final double longitude;
    private final String postalCode;

    /* compiled from: DataStreamCollectorRequestV2.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/performance/analytics/collector/v2/model/DataStreamCollectorPerformanceMetricsGeolocationV2$Companion;", "", "<init>", "()V", "UNKNOWN", "Lcom/expedia/performance/analytics/collector/v2/model/DataStreamCollectorPerformanceMetricsGeolocationV2;", "getUNKNOWN", "()Lcom/expedia/performance/analytics/collector/v2/model/DataStreamCollectorPerformanceMetricsGeolocationV2;", "PerformanceTracker_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final DataStreamCollectorPerformanceMetricsGeolocationV2 getUNKNOWN() {
            return DataStreamCollectorPerformanceMetricsGeolocationV2.UNKNOWN;
        }

        private Companion() {
        }
    }

    public DataStreamCollectorPerformanceMetricsGeolocationV2(double d14, double d15, @NotNull String countryCode, @NotNull String continent, String str) {
        Intrinsics.checkNotNullParameter(countryCode, "countryCode");
        Intrinsics.checkNotNullParameter(continent, "continent");
        this.latitude = d14;
        this.longitude = d15;
        this.countryCode = countryCode;
        this.continent = continent;
        this.postalCode = str;
    }

    public static /* synthetic */ DataStreamCollectorPerformanceMetricsGeolocationV2 copy$default(DataStreamCollectorPerformanceMetricsGeolocationV2 dataStreamCollectorPerformanceMetricsGeolocationV2, double d14, double d15, String str, String str2, String str3, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            d14 = dataStreamCollectorPerformanceMetricsGeolocationV2.latitude;
        }
        double d16 = d14;
        if ((i14 & 2) != 0) {
            d15 = dataStreamCollectorPerformanceMetricsGeolocationV2.longitude;
        }
        double d17 = d15;
        if ((i14 & 4) != 0) {
            str = dataStreamCollectorPerformanceMetricsGeolocationV2.countryCode;
        }
        String str4 = str;
        if ((i14 & 8) != 0) {
            str2 = dataStreamCollectorPerformanceMetricsGeolocationV2.continent;
        }
        String str5 = str2;
        if ((i14 & 16) != 0) {
            str3 = dataStreamCollectorPerformanceMetricsGeolocationV2.postalCode;
        }
        return dataStreamCollectorPerformanceMetricsGeolocationV2.copy(d16, d17, str4, str5, str3);
    }

    /* renamed from: component1, reason: from getter */
    public final double getLatitude() {
        return this.latitude;
    }

    /* renamed from: component2, reason: from getter */
    public final double getLongitude() {
        return this.longitude;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getCountryCode() {
        return this.countryCode;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final String getContinent() {
        return this.continent;
    }

    /* renamed from: component5, reason: from getter */
    public final String getPostalCode() {
        return this.postalCode;
    }

    @NotNull
    public final DataStreamCollectorPerformanceMetricsGeolocationV2 copy(double latitude, double longitude, @NotNull String countryCode, @NotNull String continent, String postalCode) {
        Intrinsics.checkNotNullParameter(countryCode, "countryCode");
        Intrinsics.checkNotNullParameter(continent, "continent");
        return new DataStreamCollectorPerformanceMetricsGeolocationV2(latitude, longitude, countryCode, continent, postalCode);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DataStreamCollectorPerformanceMetricsGeolocationV2)) {
            return false;
        }
        DataStreamCollectorPerformanceMetricsGeolocationV2 dataStreamCollectorPerformanceMetricsGeolocationV2 = (DataStreamCollectorPerformanceMetricsGeolocationV2) other;
        return Double.compare(this.latitude, dataStreamCollectorPerformanceMetricsGeolocationV2.latitude) == 0 && Double.compare(this.longitude, dataStreamCollectorPerformanceMetricsGeolocationV2.longitude) == 0 && Intrinsics.m123810e(this.countryCode, dataStreamCollectorPerformanceMetricsGeolocationV2.countryCode) && Intrinsics.m123810e(this.continent, dataStreamCollectorPerformanceMetricsGeolocationV2.continent) && Intrinsics.m123810e(this.postalCode, dataStreamCollectorPerformanceMetricsGeolocationV2.postalCode);
    }

    @NotNull
    public final String getContinent() {
        return this.continent;
    }

    @NotNull
    public final String getCountryCode() {
        return this.countryCode;
    }

    public final double getLatitude() {
        return this.latitude;
    }

    public final double getLongitude() {
        return this.longitude;
    }

    public final String getPostalCode() {
        return this.postalCode;
    }

    public int hashCode() {
        int iHashCode = ((((((Double.hashCode(this.latitude) * 31) + Double.hashCode(this.longitude)) * 31) + this.countryCode.hashCode()) * 31) + this.continent.hashCode()) * 31;
        String str = this.postalCode;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    @NotNull
    public String toString() {
        return "DataStreamCollectorPerformanceMetricsGeolocationV2(latitude=" + this.latitude + ", longitude=" + this.longitude + ", countryCode=" + this.countryCode + ", continent=" + this.continent + ", postalCode=" + this.postalCode + ")";
    }

    public /* synthetic */ DataStreamCollectorPerformanceMetricsGeolocationV2(double d14, double d15, String str, String str2, String str3, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? 0.0d : d14, (i14 & 2) != 0 ? 0.0d : d15, str, str2, (i14 & 16) != 0 ? null : str3);
    }
}
