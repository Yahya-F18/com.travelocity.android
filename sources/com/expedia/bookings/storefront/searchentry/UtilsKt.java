package com.expedia.bookings.storefront.searchentry;

import android.os.Bundle;
import com.expedia.bookings.data.ChildTraveler;
import com.expedia.bookings.data.Codes;
import com.expedia.bookings.data.Location;
import com.expedia.bookings.data.flights.FlightSearchParams;
import com.expedia.bookings.data.packages.PackageSearchParams;
import com.expedia.bookings.deeplink.DeeplinkRenderStrategy;
import com.expedia.bookings.packages.activity.PackageActivityV2;
import com.expedia.bookings.packages.deeplink.PackageExtras;
import com.expedia.flights.search.params.FlightSearchParams;
import com.expedia.legacy.data.FlightSearchLeg;
import com.expedia.legacy.utils.PackagesDataUtil;
import com.expedia.p125lx.common.SearchParamsInfo;
import com.expedia.search.utils.PackagesSearchUtilsKt;
import com.expedia.search.utils.SearchFormHelper;
import com.p063eg.shareduicomponents.searchtools.forms.internal.typeaheadservice.Coordinates;
import com.p063eg.shareduicomponents.searchtools.forms.internal.typeaheadservice.LodgingSRPParams;
import com.p063eg.shareduicomponents.searchtools.forms.internal.typeaheadservice.RegionNames;
import com.p063eg.shareduicomponents.searchtools.forms.internal.typeaheadservice.SuggestionV4;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ke.Date;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.C41404j;
import md0.ak2;
import md0.ud1;
import mo2.ActivitySearchParams;
import org.jetbrains.annotations.NotNull;
import org.joda.time.LocalDate;
import ro2.FlightSRPParams;
import ro2.LegData;

/* compiled from: Utils.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0006\u001a\u00020\u0005*\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0019\u0010\f\u001a\u00020\u000b*\u00020\b2\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\r\u001a\u0011\u0010\u000f\u001a\u00020\u000e*\u00020\b¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u0019\u0010\f\u001a\u00020\u000b*\u00020\u00002\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\u0011\u001a\u0011\u0010\u000f\u001a\u00020\u000e*\u00020\u0000¢\u0006\u0004\b\u000f\u0010\u0012\u001a\u0017\u0010\u0015\u001a\u0004\u0018\u00010\u0014*\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u0013\u0010\u0018\u001a\u00020\u0014*\u00020\u0017H\u0002¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, m122960d2 = {"Lro2/c;", "Lcom/expedia/flights/search/params/FlightSearchParams;", "toFlightSearchParams", "(Lro2/c;)Lcom/expedia/flights/search/params/FlightSearchParams;", "Lmo2/k;", "Lcom/expedia/lx/common/SearchParamsInfo;", "toSearchParamsInfo", "(Lmo2/k;)Lcom/expedia/lx/common/SearchParamsInfo;", "Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/LodgingSRPParams;", "Lcom/expedia/search/utils/SearchFormHelper;", "searchFormHelper", "Landroid/os/Bundle;", "toPackageBundle", "(Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/LodgingSRPParams;Lcom/expedia/search/utils/SearchFormHelper;)Landroid/os/Bundle;", "", "isSoftPackages", "(Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/LodgingSRPParams;)Z", "(Lro2/c;Lcom/expedia/search/utils/SearchFormHelper;)Landroid/os/Bundle;", "(Lro2/c;)Z", "Ljava/time/LocalDate;", "Lorg/joda/time/LocalDate;", "toJodaLocalDate", "(Ljava/time/LocalDate;)Lorg/joda/time/LocalDate;", "Lke/z;", "toLocalDate", "(Lke/z;)Lorg/joda/time/LocalDate;", "project_travelocityRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class UtilsKt {

    /* compiled from: Utils.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ud1.values().length];
            try {
                iArr[ud1.f202150h.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ud1.f202151i.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ud1.f202149g.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ud1.f202152j.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final boolean isSoftPackages(@NotNull LodgingSRPParams lodgingSRPParams) {
        Intrinsics.checkNotNullParameter(lodgingSRPParams, "<this>");
        return CollectionsKt.m123339k0(C41063f.m123530q(ak2.f187882k, ak2.f187879h, ak2.f187880i), lodgingSRPParams.getPackageType());
    }

    @NotNull
    public static final FlightSearchParams toFlightSearchParams(@NotNull FlightSRPParams flightSRPParams) {
        FlightSearchParams.TripType tripType;
        LocalDate localDateNow;
        SuggestionV4 destination;
        RegionNames regionNames;
        SuggestionV4 origin;
        RegionNames regionNames2;
        Date endDate;
        Date startDate;
        LocalDate localDateNow2;
        RegionNames regionNames3;
        RegionNames regionNames4;
        Intrinsics.checkNotNullParameter(flightSRPParams, "<this>");
        com.expedia.flights.search.params.FlightSearchParams flightSearchParams = new com.expedia.flights.search.params.FlightSearchParams();
        flightSearchParams.setNumAdults(flightSRPParams.getAdults());
        flightSearchParams.setInfantSeatingInLap(!flightSRPParams.m206374g().isEmpty());
        List<Integer> listM206371d = flightSRPParams.m206371d();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listM206371d, 10));
        Iterator<T> it = listM206371d.iterator();
        while (it.hasNext()) {
            arrayList.add(new ChildTraveler(((Number) it.next()).intValue(), false));
        }
        List<Integer> listM206374g = flightSRPParams.m206374g();
        ArrayList arrayList2 = new ArrayList(C41064g.m123540y(listM206374g, 10));
        Iterator<T> it4 = listM206374g.iterator();
        while (it4.hasNext()) {
            arrayList2.add(new ChildTraveler(((Number) it4.next()).intValue(), true));
        }
        List listV0 = CollectionsKt.m123319V0(arrayList, arrayList2);
        List<Integer> listM206373f = flightSRPParams.m206373f();
        ArrayList arrayList3 = new ArrayList(C41064g.m123540y(listM206373f, 10));
        Iterator<T> it5 = listM206373f.iterator();
        while (it5.hasNext()) {
            arrayList3.add(new ChildTraveler(((Number) it5.next()).intValue(), false));
        }
        flightSearchParams.setChildren(CollectionsKt.m123319V0(listV0, arrayList3));
        flightSearchParams.setFlightCabinClass(flightSRPParams.getCabinClass());
        int i14 = WhenMappings.$EnumSwitchMapping$0[flightSRPParams.getFlightsTripType().ordinal()];
        if (i14 == 1) {
            tripType = FlightSearchParams.TripType.ONE_WAY;
        } else if (i14 == 2) {
            tripType = FlightSearchParams.TripType.RETURN;
        } else if (i14 == 3) {
            tripType = FlightSearchParams.TripType.MULTI_DEST;
        } else {
            if (i14 != 4) {
                throw new NoWhenBranchMatchedException();
            }
            tripType = FlightSearchParams.TripType.UNKNOWN;
        }
        flightSearchParams.setTripType(tripType);
        String anyDetailedRegionName = null;
        if (flightSearchParams.getTripType() != FlightSearchParams.TripType.MULTI_DEST) {
            LegData legData = (LegData) CollectionsKt.firstOrNull(flightSRPParams.m206375h());
            if (legData == null || (startDate = legData.getStartDate()) == null || (localDateNow = toLocalDate(startDate)) == null) {
                localDateNow = LocalDate.now();
            }
            flightSearchParams.setDepartureDate(localDateNow);
            LegData legData2 = (LegData) CollectionsKt.firstOrNull(flightSRPParams.m206375h());
            flightSearchParams.setReturnDate((legData2 == null || (endDate = legData2.getEndDate()) == null) ? null : toLocalDate(endDate));
            Location location = new Location();
            LegData legData3 = (LegData) CollectionsKt.firstOrNull(flightSRPParams.m206375h());
            location.setDestinationId((legData3 == null || (origin = legData3.getOrigin()) == null || (regionNames2 = origin.getRegionNames()) == null) ? null : regionNames2.getAnyDetailedRegionName());
            flightSearchParams.setDepartureLocation(location);
            Location location2 = new Location();
            LegData legData4 = (LegData) CollectionsKt.firstOrNull(flightSRPParams.m206375h());
            if (legData4 != null && (destination = legData4.getDestination()) != null && (regionNames = destination.getRegionNames()) != null) {
                anyDetailedRegionName = regionNames.getAnyDetailedRegionName();
            }
            location2.setDestinationId(anyDetailedRegionName);
            flightSearchParams.setArrivalLocation(location2);
            return flightSearchParams;
        }
        List<LegData> listM206375h = flightSRPParams.m206375h();
        ArrayList arrayList4 = new ArrayList(C41064g.m123540y(listM206375h, 10));
        for (LegData legData5 : listM206375h) {
            FlightSearchLeg flightSearchLeg = new FlightSearchLeg();
            Date startDate2 = legData5.getStartDate();
            if (startDate2 == null || (localDateNow2 = toLocalDate(startDate2)) == null) {
                localDateNow2 = LocalDate.now();
            }
            flightSearchLeg.setDepartureDate(localDateNow2);
            Location location3 = new Location();
            SuggestionV4 origin2 = legData5.getOrigin();
            location3.setDestinationId((origin2 == null || (regionNames4 = origin2.getRegionNames()) == null) ? null : regionNames4.getAnyDetailedRegionName());
            flightSearchLeg.setDepartureLocation(location3);
            Location location4 = new Location();
            SuggestionV4 destination2 = legData5.getDestination();
            location4.setDestinationId((destination2 == null || (regionNames3 = destination2.getRegionNames()) == null) ? null : regionNames3.getAnyDetailedRegionName());
            flightSearchLeg.setArrivalLocation(location4);
            arrayList4.add(flightSearchLeg);
        }
        flightSearchParams.setQueryLegs(arrayList4);
        return flightSearchParams;
    }

    private static final LocalDate toJodaLocalDate(java.time.LocalDate localDate) {
        if (localDate != null) {
            return new LocalDate(localDate.getYear(), localDate.getMonthValue(), localDate.getDayOfMonth());
        }
        return null;
    }

    private static final LocalDate toLocalDate(Date date) {
        return new LocalDate(date.getYear(), date.getMonth(), date.getDay());
    }

    @NotNull
    public static final Bundle toPackageBundle(@NotNull LodgingSRPParams lodgingSRPParams, @NotNull SearchFormHelper searchFormHelper) {
        Intrinsics.checkNotNullParameter(lodgingSRPParams, "<this>");
        Intrinsics.checkNotNullParameter(searchFormHelper, "searchFormHelper");
        PackageSearchParams packageSearchParamsConvertPackagesSearchParams = searchFormHelper.convertPackagesSearchParams(PackagesSearchUtilsKt.toPackagesSearchParams(lodgingSRPParams));
        Bundle bundle = new Bundle();
        bundle.putString(PackageExtras.EXTRA_PACKAGE_SEARCH_PARAMS, PackagesDataUtil.INSTANCE.generateGsonForDeepLink().m53917x(PackagesSearchUtilsKt.toPackageDeepLink(packageSearchParamsConvertPackagesSearchParams)));
        bundle.putString(PackageActivityV2.EXTRA_DEEPLINK_RENDER_STRATEGY, DeeplinkRenderStrategy.SKIP_SEARCH.getValue());
        bundle.putBoolean(Codes.TAG_EXTERNAL_SEARCH_PARAMS, true);
        return bundle;
    }

    @NotNull
    public static final SearchParamsInfo toSearchParamsInfo(@NotNull ActivitySearchParams activitySearchParams) {
        Coordinates coordinates;
        String str;
        Coordinates coordinates2;
        String lat;
        RegionNames regionNames;
        Intrinsics.checkNotNullParameter(activitySearchParams, "<this>");
        SuggestionV4 location = activitySearchParams.getLocation();
        Double dM130396m = null;
        String gaiaId = location != null ? location.getGaiaId() : null;
        SuggestionV4 location2 = activitySearchParams.getLocation();
        String anyDetailedRegionName = (location2 == null || (regionNames = location2.getRegionNames()) == null) ? null : regionNames.getAnyDetailedRegionName();
        if (anyDetailedRegionName == null) {
            anyDetailedRegionName = "";
        }
        LocalDate jodaLocalDate = toJodaLocalDate(activitySearchParams.getStartDate());
        if (jodaLocalDate == null) {
            jodaLocalDate = LocalDate.now();
        }
        Intrinsics.m123812g(jodaLocalDate);
        LocalDate jodaLocalDate2 = toJodaLocalDate(activitySearchParams.getEndDate());
        if (jodaLocalDate2 == null) {
            jodaLocalDate2 = LocalDate.now();
        }
        Intrinsics.m123812g(jodaLocalDate2);
        SuggestionV4 location3 = activitySearchParams.getLocation();
        Double dM130396m2 = (location3 == null || (coordinates2 = location3.getCoordinates()) == null || (lat = coordinates2.getLat()) == null) ? null : C41404j.m130396m(lat);
        SuggestionV4 location4 = activitySearchParams.getLocation();
        if (location4 != null && (coordinates = location4.getCoordinates()) != null && (str = coordinates.getLong()) != null) {
            dM130396m = C41404j.m130396m(str);
        }
        return new SearchParamsInfo(gaiaId, anyDetailedRegionName, jodaLocalDate, jodaLocalDate2, false, null, false, dM130396m2, dM130396m, null, 624, null);
    }

    public static final boolean isSoftPackages(@NotNull FlightSRPParams flightSRPParams) {
        Intrinsics.checkNotNullParameter(flightSRPParams, "<this>");
        return CollectionsKt.m123339k0(C41062e.m123518e(ak2.f187879h), flightSRPParams.getPackageType());
    }

    @NotNull
    public static final Bundle toPackageBundle(@NotNull FlightSRPParams flightSRPParams, @NotNull SearchFormHelper searchFormHelper) {
        Intrinsics.checkNotNullParameter(flightSRPParams, "<this>");
        Intrinsics.checkNotNullParameter(searchFormHelper, "searchFormHelper");
        PackageSearchParams packageSearchParamsConvertPackagesSearchParams = searchFormHelper.convertPackagesSearchParams(PackagesSearchUtilsKt.toPackagesSearchParams(flightSRPParams));
        Bundle bundle = new Bundle();
        bundle.putString(PackageExtras.EXTRA_PACKAGE_SEARCH_PARAMS, PackagesDataUtil.INSTANCE.generateGsonForDeepLink().m53917x(PackagesSearchUtilsKt.toPackageDeepLink(packageSearchParamsConvertPackagesSearchParams)));
        bundle.putString(PackageActivityV2.EXTRA_DEEPLINK_RENDER_STRATEGY, DeeplinkRenderStrategy.SKIP_SEARCH.getValue());
        bundle.putBoolean(Codes.TAG_EXTERNAL_SEARCH_PARAMS, true);
        return bundle;
    }
}
