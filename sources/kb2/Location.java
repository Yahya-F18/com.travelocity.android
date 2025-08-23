package kb2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CarsSearchCriteria.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0010\b\u0087\b\u0018\u00002\u00020\u0001B9\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0012\u001a\u00020\u00042\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\rR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0015\u001a\u0004\b\u001a\u0010\rR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0015\u001a\u0004\b\u001b\u0010\rR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u001c\u001a\u0004\b\u0016\u0010\u001d¨\u0006\u001e"}, m122960d2 = {"Lkb2/u;", "", "", "airportCode", "", "isExactLocationSearch", "regionId", "searchTerm", "Lkb2/v;", "coordinates", "<init>", "(Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Lkb2/v;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ljava/lang/Boolean;", "e", "()Ljava/lang/Boolean;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "Lkb2/v;", "()Lkb2/v;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: kb2.u, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class Location {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final String airportCode;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final Boolean isExactLocationSearch;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final String regionId;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final String searchTerm;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final LocationCoordinates coordinates;

    public Location(String str, Boolean bool, String str2, String str3, LocationCoordinates locationCoordinates) {
        this.airportCode = str;
        this.isExactLocationSearch = bool;
        this.regionId = str2;
        this.searchTerm = str3;
        this.coordinates = locationCoordinates;
    }

    /* renamed from: a, reason: from getter */
    public final String getAirportCode() {
        return this.airportCode;
    }

    /* renamed from: b, reason: from getter */
    public final LocationCoordinates getCoordinates() {
        return this.coordinates;
    }

    /* renamed from: c, reason: from getter */
    public final String getRegionId() {
        return this.regionId;
    }

    /* renamed from: d, reason: from getter */
    public final String getSearchTerm() {
        return this.searchTerm;
    }

    /* renamed from: e, reason: from getter */
    public final Boolean getIsExactLocationSearch() {
        return this.isExactLocationSearch;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Location)) {
            return false;
        }
        Location location = (Location) other;
        return Intrinsics.m123810e(this.airportCode, location.airportCode) && Intrinsics.m123810e(this.isExactLocationSearch, location.isExactLocationSearch) && Intrinsics.m123810e(this.regionId, location.regionId) && Intrinsics.m123810e(this.searchTerm, location.searchTerm) && Intrinsics.m123810e(this.coordinates, location.coordinates);
    }

    public int hashCode() {
        String str = this.airportCode;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Boolean bool = this.isExactLocationSearch;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        String str2 = this.regionId;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.searchTerm;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        LocationCoordinates locationCoordinates = this.coordinates;
        return iHashCode4 + (locationCoordinates != null ? locationCoordinates.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "Location(airportCode=" + this.airportCode + ", isExactLocationSearch=" + this.isExactLocationSearch + ", regionId=" + this.regionId + ", searchTerm=" + this.searchTerm + ", coordinates=" + this.coordinates + ")";
    }
}
