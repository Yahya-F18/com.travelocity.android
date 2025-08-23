package kb2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import s30.CarCoordinatesFragment;
import s30.CarRentalLocationFragment;
import s30.DateTimeFragment;
import s30.TripsSaveCarOfferAttributes;

/* compiled from: CarsSearchCriteria.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0006\u001a\u00020\u0005*\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0011\u0010\n\u001a\u00020\t*\u00020\b¢\u0006\u0004\b\n\u0010\u000b\u001a\u0011\u0010\u000e\u001a\u00020\r*\u00020\f¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"Ls30/pj$e;", "Lkb2/d;", "b", "(Ls30/pj$e;)Lkb2/d;", "Ls30/s;", "Lkb2/c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ls30/s;)Lkb2/c;", "Ls30/e;", "Lkb2/u;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ls30/e;)Lkb2/u;", "Ls30/c;", "Lkb2/v;", "d", "(Ls30/c;)Lkb2/v;", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: kb2.e */
/* loaded from: classes19.dex */
public final class C39058e {
    @NotNull
    /* renamed from: a */
    public static final CarsDate m116627a(@NotNull DateTimeFragment dateTimeFragment) {
        Intrinsics.checkNotNullParameter(dateTimeFragment, "<this>");
        return new CarsDate(dateTimeFragment.getDay(), dateTimeFragment.getHour(), dateTimeFragment.getMinute(), dateTimeFragment.getMonth(), dateTimeFragment.getSecond(), dateTimeFragment.getYear());
    }

    @NotNull
    /* renamed from: b */
    public static final CarsSearchCriteria m116628b(@NotNull TripsSaveCarOfferAttributes.SearchCriteria searchCriteria) {
        Intrinsics.checkNotNullParameter(searchCriteria, "<this>");
        return new CarsSearchCriteria(m116627a(searchCriteria.getDropOffDateTime().getDateTimeFragment()), m116629c(searchCriteria.getPickUpLocation().getCarRentalLocationFragment()), m116627a(searchCriteria.getPickUpDateTime().getDateTimeFragment()), m116629c(searchCriteria.getPickUpLocation().getCarRentalLocationFragment()));
    }

    @NotNull
    /* renamed from: c */
    public static final Location m116629c(@NotNull CarRentalLocationFragment carRentalLocationFragment) {
        CarCoordinatesFragment carCoordinatesFragment;
        Intrinsics.checkNotNullParameter(carRentalLocationFragment, "<this>");
        String airportCode = carRentalLocationFragment.getAirportCode();
        Boolean isExactLocationSearch = carRentalLocationFragment.getIsExactLocationSearch();
        String searchTerm = carRentalLocationFragment.getSearchTerm();
        String regionId = carRentalLocationFragment.getRegionId();
        CarRentalLocationFragment.Coordinates coordinates = carRentalLocationFragment.getCoordinates();
        return new Location(airportCode, isExactLocationSearch, regionId, searchTerm, (coordinates == null || (carCoordinatesFragment = coordinates.getCarCoordinatesFragment()) == null) ? null : m116630d(carCoordinatesFragment));
    }

    @NotNull
    /* renamed from: d */
    public static final LocationCoordinates m116630d(@NotNull CarCoordinatesFragment carCoordinatesFragment) {
        Intrinsics.checkNotNullParameter(carCoordinatesFragment, "<this>");
        return new LocationCoordinates(carCoordinatesFragment.getLatitude(), carCoordinatesFragment.getLongitude());
    }
}
