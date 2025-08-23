package md0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import org.jetbrains.annotations.NotNull;

/* compiled from: CarRentalLocationInput.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u000f\b\u0086\b\u0018\u00002\u00020\u0001By\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0002\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0002\u0012\u0016\b\u0002\u0010\n\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\t0\u0002\u0012\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\u0010\b\u0002\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0082\u0001\u0010\u000f\u001a\u00020\u00002\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00022\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00022\u0010\b\u0002\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00022\u0016\b\u0002\u0010\n\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\t0\u00022\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00022\u0010\b\u0002\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002HÆ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0017\u001a\u00020\u00072\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u001f\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001f\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0019\u001a\u0004\b\u001d\u0010\u001bR\u001f\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0019\u001a\u0004\b\u001e\u0010\u001bR%\u0010\n\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\t0\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0019\u001a\u0004\b\u001f\u0010\u001bR\u001f\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u0019\u001a\u0004\b \u0010\u001bR\u001f\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b \u0010\u0019\u001a\u0004\b!\u0010\u001b¨\u0006\""}, m122960d2 = {"Lmd0/vx;", "", "Lma/w0;", "", "airportCode", "Lmd0/m50;", "coordinates", "", "isExactLocationSearch", "", "mapBounds", "regionId", "searchTerm", "<init>", "(Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;)Lmd0/vx;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Lma/w0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lma/w0;", "b", "d", "h", "e", PhoneLaunchActivity.TAG, "g", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.vx, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class CarRentalLocationInput {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> airportCode;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<CoordinatesInput> coordinates;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<Boolean> isExactLocationSearch;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<List<CoordinatesInput>> mapBounds;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> regionId;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> searchTerm;

    public CarRentalLocationInput() {
        this(null, null, null, null, null, null, 63, null);
    }

    /* renamed from: b */
    public static /* synthetic */ CarRentalLocationInput m161435b(CarRentalLocationInput carRentalLocationInput, AbstractC46506w0 abstractC46506w0, AbstractC46506w0 abstractC46506w02, AbstractC46506w0 abstractC46506w03, AbstractC46506w0 abstractC46506w04, AbstractC46506w0 abstractC46506w05, AbstractC46506w0 abstractC46506w06, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            abstractC46506w0 = carRentalLocationInput.airportCode;
        }
        if ((i14 & 2) != 0) {
            abstractC46506w02 = carRentalLocationInput.coordinates;
        }
        if ((i14 & 4) != 0) {
            abstractC46506w03 = carRentalLocationInput.isExactLocationSearch;
        }
        if ((i14 & 8) != 0) {
            abstractC46506w04 = carRentalLocationInput.mapBounds;
        }
        if ((i14 & 16) != 0) {
            abstractC46506w05 = carRentalLocationInput.regionId;
        }
        if ((i14 & 32) != 0) {
            abstractC46506w06 = carRentalLocationInput.searchTerm;
        }
        AbstractC46506w0 abstractC46506w07 = abstractC46506w05;
        AbstractC46506w0 abstractC46506w08 = abstractC46506w06;
        return carRentalLocationInput.m161436a(abstractC46506w0, abstractC46506w02, abstractC46506w03, abstractC46506w04, abstractC46506w07, abstractC46506w08);
    }

    @NotNull
    /* renamed from: a */
    public final CarRentalLocationInput m161436a(@NotNull AbstractC46506w0<String> airportCode, @NotNull AbstractC46506w0<CoordinatesInput> coordinates, @NotNull AbstractC46506w0<Boolean> isExactLocationSearch, @NotNull AbstractC46506w0<? extends List<CoordinatesInput>> mapBounds, @NotNull AbstractC46506w0<String> regionId, @NotNull AbstractC46506w0<String> searchTerm) {
        Intrinsics.checkNotNullParameter(airportCode, "airportCode");
        Intrinsics.checkNotNullParameter(coordinates, "coordinates");
        Intrinsics.checkNotNullParameter(isExactLocationSearch, "isExactLocationSearch");
        Intrinsics.checkNotNullParameter(mapBounds, "mapBounds");
        Intrinsics.checkNotNullParameter(regionId, "regionId");
        Intrinsics.checkNotNullParameter(searchTerm, "searchTerm");
        return new CarRentalLocationInput(airportCode, coordinates, isExactLocationSearch, mapBounds, regionId, searchTerm);
    }

    @NotNull
    /* renamed from: c */
    public final AbstractC46506w0<String> m161437c() {
        return this.airportCode;
    }

    @NotNull
    /* renamed from: d */
    public final AbstractC46506w0<CoordinatesInput> m161438d() {
        return this.coordinates;
    }

    @NotNull
    /* renamed from: e */
    public final AbstractC46506w0<List<CoordinatesInput>> m161439e() {
        return this.mapBounds;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CarRentalLocationInput)) {
            return false;
        }
        CarRentalLocationInput carRentalLocationInput = (CarRentalLocationInput) other;
        return Intrinsics.m123810e(this.airportCode, carRentalLocationInput.airportCode) && Intrinsics.m123810e(this.coordinates, carRentalLocationInput.coordinates) && Intrinsics.m123810e(this.isExactLocationSearch, carRentalLocationInput.isExactLocationSearch) && Intrinsics.m123810e(this.mapBounds, carRentalLocationInput.mapBounds) && Intrinsics.m123810e(this.regionId, carRentalLocationInput.regionId) && Intrinsics.m123810e(this.searchTerm, carRentalLocationInput.searchTerm);
    }

    @NotNull
    /* renamed from: f */
    public final AbstractC46506w0<String> m161440f() {
        return this.regionId;
    }

    @NotNull
    /* renamed from: g */
    public final AbstractC46506w0<String> m161441g() {
        return this.searchTerm;
    }

    @NotNull
    /* renamed from: h */
    public final AbstractC46506w0<Boolean> m161442h() {
        return this.isExactLocationSearch;
    }

    public int hashCode() {
        return (((((((((this.airportCode.hashCode() * 31) + this.coordinates.hashCode()) * 31) + this.isExactLocationSearch.hashCode()) * 31) + this.mapBounds.hashCode()) * 31) + this.regionId.hashCode()) * 31) + this.searchTerm.hashCode();
    }

    @NotNull
    public String toString() {
        return "CarRentalLocationInput(airportCode=" + this.airportCode + ", coordinates=" + this.coordinates + ", isExactLocationSearch=" + this.isExactLocationSearch + ", mapBounds=" + this.mapBounds + ", regionId=" + this.regionId + ", searchTerm=" + this.searchTerm + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public CarRentalLocationInput(@NotNull AbstractC46506w0<String> airportCode, @NotNull AbstractC46506w0<CoordinatesInput> coordinates, @NotNull AbstractC46506w0<Boolean> isExactLocationSearch, @NotNull AbstractC46506w0<? extends List<CoordinatesInput>> mapBounds, @NotNull AbstractC46506w0<String> regionId, @NotNull AbstractC46506w0<String> searchTerm) {
        Intrinsics.checkNotNullParameter(airportCode, "airportCode");
        Intrinsics.checkNotNullParameter(coordinates, "coordinates");
        Intrinsics.checkNotNullParameter(isExactLocationSearch, "isExactLocationSearch");
        Intrinsics.checkNotNullParameter(mapBounds, "mapBounds");
        Intrinsics.checkNotNullParameter(regionId, "regionId");
        Intrinsics.checkNotNullParameter(searchTerm, "searchTerm");
        this.airportCode = airportCode;
        this.coordinates = coordinates;
        this.isExactLocationSearch = isExactLocationSearch;
        this.mapBounds = mapBounds;
        this.regionId = regionId;
        this.searchTerm = searchTerm;
    }

    public /* synthetic */ CarRentalLocationInput(AbstractC46506w0 abstractC46506w0, AbstractC46506w0 abstractC46506w02, AbstractC46506w0 abstractC46506w03, AbstractC46506w0 abstractC46506w04, AbstractC46506w0 abstractC46506w05, AbstractC46506w0 abstractC46506w06, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w0, (i14 & 2) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w02, (i14 & 4) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w03, (i14 & 8) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w04, (i14 & 16) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w05, (i14 & 32) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w06);
    }
}
