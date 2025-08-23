package com.p063eg.shareduicomponents.searchtools.forms.internal.typeaheadservice;

import com.google.android.libraries.places.api.model.PlaceTypes;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TypeAheadResponse.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, m122960d2 = {"Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/HierarchyInfo;", "", PlaceTypes.AIRPORT, "Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/Airport;", "country", "Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/Country;", "<init>", "(Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/Airport;Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/Country;)V", "getAirport", "()Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/Airport;", "getCountry", "()Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/Country;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes2.dex */
public final /* data */ class HierarchyInfo {
    public static final int $stable = 0;

    @NotNull
    private final Airport airport;

    @NotNull
    private final Country country;

    public HierarchyInfo(@NotNull Airport airport, @NotNull Country country) {
        Intrinsics.checkNotNullParameter(airport, "airport");
        Intrinsics.checkNotNullParameter(country, "country");
        this.airport = airport;
        this.country = country;
    }

    public static /* synthetic */ HierarchyInfo copy$default(HierarchyInfo hierarchyInfo, Airport airport, Country country, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            airport = hierarchyInfo.airport;
        }
        if ((i14 & 2) != 0) {
            country = hierarchyInfo.country;
        }
        return hierarchyInfo.copy(airport, country);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final Airport getAirport() {
        return this.airport;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final Country getCountry() {
        return this.country;
    }

    @NotNull
    public final HierarchyInfo copy(@NotNull Airport airport, @NotNull Country country) {
        Intrinsics.checkNotNullParameter(airport, "airport");
        Intrinsics.checkNotNullParameter(country, "country");
        return new HierarchyInfo(airport, country);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HierarchyInfo)) {
            return false;
        }
        HierarchyInfo hierarchyInfo = (HierarchyInfo) other;
        return Intrinsics.m123810e(this.airport, hierarchyInfo.airport) && Intrinsics.m123810e(this.country, hierarchyInfo.country);
    }

    @NotNull
    public final Airport getAirport() {
        return this.airport;
    }

    @NotNull
    public final Country getCountry() {
        return this.country;
    }

    public int hashCode() {
        return (this.airport.hashCode() * 31) + this.country.hashCode();
    }

    @NotNull
    public String toString() {
        return "HierarchyInfo(airport=" + this.airport + ", country=" + this.country + ")";
    }
}
