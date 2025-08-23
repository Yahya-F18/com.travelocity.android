package com.p063eg.shareduicomponents.common.typeahead.typeaheadservice;

import com.google.android.libraries.places.api.model.PlaceTypes;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TypeAheadResponse.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, m122960d2 = {"Lcom/eg/shareduicomponents/common/typeahead/typeaheadservice/HierarchyInfo;", "", PlaceTypes.AIRPORT, "Lcom/eg/shareduicomponents/common/typeahead/typeaheadservice/Airport;", "country", "Lcom/eg/shareduicomponents/common/typeahead/typeaheadservice/Country;", "<init>", "(Lcom/eg/shareduicomponents/common/typeahead/typeaheadservice/Airport;Lcom/eg/shareduicomponents/common/typeahead/typeaheadservice/Country;)V", "getAirport", "()Lcom/eg/shareduicomponents/common/typeahead/typeaheadservice/Airport;", "getCountry", "()Lcom/eg/shareduicomponents/common/typeahead/typeaheadservice/Country;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "common_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes18.dex */
public final /* data */ class HierarchyInfo {
    public static final int $stable = 0;
    private final Airport airport;
    private final Country country;

    /* JADX WARN: Multi-variable type inference failed */
    public HierarchyInfo() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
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

    /* renamed from: component1, reason: from getter */
    public final Airport getAirport() {
        return this.airport;
    }

    /* renamed from: component2, reason: from getter */
    public final Country getCountry() {
        return this.country;
    }

    @NotNull
    public final HierarchyInfo copy(Airport airport, Country country) {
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

    public final Airport getAirport() {
        return this.airport;
    }

    public final Country getCountry() {
        return this.country;
    }

    public int hashCode() {
        Airport airport = this.airport;
        int iHashCode = (airport == null ? 0 : airport.hashCode()) * 31;
        Country country = this.country;
        return iHashCode + (country != null ? country.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "HierarchyInfo(airport=" + this.airport + ", country=" + this.country + ")";
    }

    public HierarchyInfo(Airport airport, Country country) {
        this.airport = airport;
        this.country = country;
    }

    public /* synthetic */ HierarchyInfo(Airport airport, Country country, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : airport, (i14 & 2) != 0 ? null : country);
    }
}
