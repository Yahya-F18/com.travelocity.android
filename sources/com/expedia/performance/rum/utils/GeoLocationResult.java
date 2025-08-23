package com.expedia.performance.rum.utils;

import com.google.android.libraries.places.api.model.PlaceTypes;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: GeoLocator.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, m122960d2 = {"Lcom/expedia/performance/rum/utils/GeoLocationResult;", "", "countryCode", "", "postalCode", PlaceTypes.CONTINENT, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getCountryCode", "()Ljava/lang/String;", "getPostalCode", "getContinent", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "PerformanceTracker_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final /* data */ class GeoLocationResult {
    private final String continent;
    private final String countryCode;
    private final String postalCode;

    public GeoLocationResult(String str, String str2, String str3) {
        this.countryCode = str;
        this.postalCode = str2;
        this.continent = str3;
    }

    public static /* synthetic */ GeoLocationResult copy$default(GeoLocationResult geoLocationResult, String str, String str2, String str3, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = geoLocationResult.countryCode;
        }
        if ((i14 & 2) != 0) {
            str2 = geoLocationResult.postalCode;
        }
        if ((i14 & 4) != 0) {
            str3 = geoLocationResult.continent;
        }
        return geoLocationResult.copy(str, str2, str3);
    }

    /* renamed from: component1, reason: from getter */
    public final String getCountryCode() {
        return this.countryCode;
    }

    /* renamed from: component2, reason: from getter */
    public final String getPostalCode() {
        return this.postalCode;
    }

    /* renamed from: component3, reason: from getter */
    public final String getContinent() {
        return this.continent;
    }

    @NotNull
    public final GeoLocationResult copy(String countryCode, String postalCode, String continent) {
        return new GeoLocationResult(countryCode, postalCode, continent);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GeoLocationResult)) {
            return false;
        }
        GeoLocationResult geoLocationResult = (GeoLocationResult) other;
        return Intrinsics.m123810e(this.countryCode, geoLocationResult.countryCode) && Intrinsics.m123810e(this.postalCode, geoLocationResult.postalCode) && Intrinsics.m123810e(this.continent, geoLocationResult.continent);
    }

    public final String getContinent() {
        return this.continent;
    }

    public final String getCountryCode() {
        return this.countryCode;
    }

    public final String getPostalCode() {
        return this.postalCode;
    }

    public int hashCode() {
        String str = this.countryCode;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.postalCode;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.continent;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "GeoLocationResult(countryCode=" + this.countryCode + ", postalCode=" + this.postalCode + ", continent=" + this.continent + ")";
    }
}
