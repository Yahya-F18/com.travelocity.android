package s30;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: CarRentalLocationFragment.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0011\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0017B9\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\rR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u0018\u0010\u001eR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u0016\u001a\u0004\b \u0010\rR\u0019\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b!\u0010\u0016\u001a\u0004\b\u0015\u0010\r¨\u0006\""}, m122960d2 = {"Ls30/e;", "Lma/m0;", "", "airportCode", "Ls30/e$a;", "coordinates", "", "isExactLocationSearch", "regionId", "searchTerm", "<init>", "(Ljava/lang/String;Ls30/e$a;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "e", "Ls30/e$a;", "b", "()Ls30/e$a;", PhoneLaunchActivity.TAG, "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", "g", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "h", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: s30.e, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class CarRentalLocationFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final String airportCode;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final Coordinates coordinates;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final Boolean isExactLocationSearch;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final String regionId;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final String searchTerm;

    /* compiled from: CarRentalLocationFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ls30/e$a;", "", "", "__typename", "Ls30/c;", "carCoordinatesFragment", "<init>", "(Ljava/lang/String;Ls30/c;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ls30/c;", "()Ls30/c;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: s30.e$a, reason: from toString */
    public static final /* data */ class Coordinates {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final CarCoordinatesFragment carCoordinatesFragment;

        public Coordinates(@NotNull String __typename, @NotNull CarCoordinatesFragment carCoordinatesFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(carCoordinatesFragment, "carCoordinatesFragment");
            this.__typename = __typename;
            this.carCoordinatesFragment = carCoordinatesFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CarCoordinatesFragment getCarCoordinatesFragment() {
            return this.carCoordinatesFragment;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Coordinates)) {
                return false;
            }
            Coordinates coordinates = (Coordinates) other;
            return Intrinsics.m123810e(this.__typename, coordinates.__typename) && Intrinsics.m123810e(this.carCoordinatesFragment, coordinates.carCoordinatesFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.carCoordinatesFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "Coordinates(__typename=" + this.__typename + ", carCoordinatesFragment=" + this.carCoordinatesFragment + ")";
        }
    }

    public CarRentalLocationFragment(String str, Coordinates coordinates, Boolean bool, String str2, String str3) {
        this.airportCode = str;
        this.coordinates = coordinates;
        this.isExactLocationSearch = bool;
        this.regionId = str2;
        this.searchTerm = str3;
    }

    /* renamed from: a, reason: from getter */
    public final String getAirportCode() {
        return this.airportCode;
    }

    /* renamed from: b, reason: from getter */
    public final Coordinates getCoordinates() {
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
        if (!(other instanceof CarRentalLocationFragment)) {
            return false;
        }
        CarRentalLocationFragment carRentalLocationFragment = (CarRentalLocationFragment) other;
        return Intrinsics.m123810e(this.airportCode, carRentalLocationFragment.airportCode) && Intrinsics.m123810e(this.coordinates, carRentalLocationFragment.coordinates) && Intrinsics.m123810e(this.isExactLocationSearch, carRentalLocationFragment.isExactLocationSearch) && Intrinsics.m123810e(this.regionId, carRentalLocationFragment.regionId) && Intrinsics.m123810e(this.searchTerm, carRentalLocationFragment.searchTerm);
    }

    public int hashCode() {
        String str = this.airportCode;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Coordinates coordinates = this.coordinates;
        int iHashCode2 = (iHashCode + (coordinates == null ? 0 : coordinates.hashCode())) * 31;
        Boolean bool = this.isExactLocationSearch;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str2 = this.regionId;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.searchTerm;
        return iHashCode4 + (str3 != null ? str3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CarRentalLocationFragment(airportCode=" + this.airportCode + ", coordinates=" + this.coordinates + ", isExactLocationSearch=" + this.isExactLocationSearch + ", regionId=" + this.regionId + ", searchTerm=" + this.searchTerm + ")";
    }
}
