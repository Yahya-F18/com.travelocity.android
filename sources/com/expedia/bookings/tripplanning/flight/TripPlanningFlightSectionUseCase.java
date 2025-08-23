package com.expedia.bookings.tripplanning.flight;

import com.expedia.android.trips.C9867R;
import com.expedia.bookings.C9869R;
import com.expedia.bookings.androidcommon.calendar.CalendarDateFormatter;
import com.expedia.bookings.androidcommon.pos.PointOfSaleSource;
import com.expedia.bookings.androidcommon.utils.LaunchDataItem;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.data.ChildTraveler;
import com.expedia.bookings.data.Location;
import com.expedia.bookings.navigation.FlightLauncher;
import com.expedia.bookings.p090vo.FlightSearchDetails;
import com.expedia.bookings.p090vo.RecentSearchSection;
import com.expedia.bookings.p090vo.SearchHistoryLobItems;
import com.expedia.bookings.platformfeatures.LineOfBusiness;
import com.expedia.bookings.shared.data.LaunchTextDataItem;
import com.expedia.bookings.tripplanning.TripPlanningFoldersDataKeys;
import com.expedia.bookings.tripplanning.TripPlanningFoldersTracking;
import com.expedia.bookings.tripplanning.searchcard.TripPlanningSearchCardDataItem;
import com.expedia.bookings.utils.time.LocaleBasedDateFormatUtils;
import com.expedia.flights.C14424R;
import com.expedia.flights.search.params.FlightSearchParams;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.C41068k;
import kotlin.collections.C41077t;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.joda.time.DateTimeZone;
import org.joda.time.LocalDate;
import vt3.C78332b;

/* compiled from: TripPlanningFlightSectionUseCase.kt */
@Metadata(m122959d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ/\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J'\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J/\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ'\u0010 \u001a\u00020\u001f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u001c\u001a\u00020\u00122\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b \u0010!J\u0017\u0010#\u001a\u00020\"2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b#\u0010$J\u0017\u0010%\u001a\u00020\"2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b%\u0010$J\u0017\u0010&\u001a\u00020\"2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b&\u0010$J/\u0010*\u001a\u00020)2\u0006\u0010\u000b\u001a\u00020\n2\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010(\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b*\u0010+J!\u0010,\u001a\u00020)2\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0011\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u00020\fH\u0002¢\u0006\u0004\b.\u0010/J2\u00103\u001a\u0004\u0018\u0001022\u0006\u00101\u001a\u0002002\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u001c\u001a\u00020\u0012H\u0086\u0002¢\u0006\u0004\b3\u00104J.\u00103\u001a\b\u0012\u0004\u0012\u000206052\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u001c\u001a\u00020\u0012H\u0086\u0002¢\u0006\u0004\b3\u00107R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u00108R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u00109R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010:R%\u0010=\u001a\u0010\u0012\f\u0012\n <*\u0004\u0018\u00010\n0\n0;8\u0006¢\u0006\f\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@¨\u0006A"}, m122960d2 = {"Lcom/expedia/bookings/tripplanning/flight/TripPlanningFlightSectionUseCase;", "", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "stringSource", "Lcom/expedia/bookings/tripplanning/TripPlanningFoldersTracking;", "tripPlanningFoldersTracking", "Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;", "posSource", "<init>", "(Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;Lcom/expedia/bookings/tripplanning/TripPlanningFoldersTracking;Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;)V", "Lcom/expedia/bookings/vo/FlightSearchDetails;", "flightSearchDetails", "", "isOneWay", "(Lcom/expedia/bookings/vo/FlightSearchDetails;)Z", "Lorg/joda/time/LocalDate;", "startDate", "endDate", "Lcom/expedia/bookings/navigation/FlightLauncher;", "launcher", "Lcom/expedia/bookings/tripplanning/searchcard/TripPlanningSearchCardDataItem;", "getIntendedSearchCard", "(Lcom/expedia/bookings/vo/FlightSearchDetails;Lorg/joda/time/LocalDate;Lorg/joda/time/LocalDate;Lcom/expedia/bookings/navigation/FlightLauncher;)Lcom/expedia/bookings/tripplanning/searchcard/TripPlanningSearchCardDataItem;", "getUnintendedSearchCard", "(Lorg/joda/time/LocalDate;Lorg/joda/time/LocalDate;Lcom/expedia/bookings/navigation/FlightLauncher;)Lcom/expedia/bookings/tripplanning/searchcard/TripPlanningSearchCardDataItem;", "Lcom/expedia/bookings/tripplanning/flight/TripPlanningFlightSearchCardViewModel;", "getSearchCardViewModel", "(Lorg/joda/time/LocalDate;Lorg/joda/time/LocalDate;ZLcom/expedia/bookings/navigation/FlightLauncher;)Lcom/expedia/bookings/tripplanning/flight/TripPlanningFlightSearchCardViewModel;", "flightLauncher", "", "cardPosition", "Lcom/expedia/bookings/tripplanning/flight/TripPlanningFlightDetailViewModel;", "getTripPlanningFlightDetailViewModel", "(Lcom/expedia/bookings/vo/FlightSearchDetails;Lcom/expedia/bookings/navigation/FlightLauncher;I)Lcom/expedia/bookings/tripplanning/flight/TripPlanningFlightDetailViewModel;", "", "getDetailTitle", "(Lcom/expedia/bookings/vo/FlightSearchDetails;)Ljava/lang/CharSequence;", "getDetailSubtitle", "getDetailSecondSubtitle", "departureDate", "arrivalDate", "Lcom/expedia/flights/search/params/FlightSearchParams;", "createIntendedFlightSearchParam", "(Lcom/expedia/bookings/vo/FlightSearchDetails;Lorg/joda/time/LocalDate;Lorg/joda/time/LocalDate;)Lcom/expedia/flights/search/params/FlightSearchParams;", "createUnintendedFlightSearchParam", "(Lorg/joda/time/LocalDate;Lorg/joda/time/LocalDate;)Lcom/expedia/flights/search/params/FlightSearchParams;", "isPOSSupported", "()Z", "Lcom/expedia/bookings/vo/SearchHistoryLobItems$FlightDetails;", "details", "Lcom/expedia/bookings/vo/RecentSearchSection$Flight;", "invoke", "(Lcom/expedia/bookings/vo/SearchHistoryLobItems$FlightDetails;Lorg/joda/time/LocalDate;Lorg/joda/time/LocalDate;Lcom/expedia/bookings/navigation/FlightLauncher;)Lcom/expedia/bookings/vo/RecentSearchSection$Flight;", "", "Lcom/expedia/bookings/androidcommon/utils/LaunchDataItem;", "(Lorg/joda/time/LocalDate;Lorg/joda/time/LocalDate;Lcom/expedia/bookings/navigation/FlightLauncher;)Ljava/util/List;", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "Lcom/expedia/bookings/tripplanning/TripPlanningFoldersTracking;", "Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;", "Lvt3/b;", "kotlin.jvm.PlatformType", "removeItemObservable", "Lvt3/b;", "getRemoveItemObservable", "()Lvt3/b;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class TripPlanningFlightSectionUseCase {
    public static final int $stable = 8;

    @NotNull
    private final PointOfSaleSource posSource;

    @NotNull
    private final C78332b<FlightSearchDetails> removeItemObservable;

    @NotNull
    private final StringSource stringSource;

    @NotNull
    private final TripPlanningFoldersTracking tripPlanningFoldersTracking;

    public TripPlanningFlightSectionUseCase(@NotNull StringSource stringSource, @NotNull TripPlanningFoldersTracking tripPlanningFoldersTracking, @NotNull PointOfSaleSource posSource) {
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        Intrinsics.checkNotNullParameter(tripPlanningFoldersTracking, "tripPlanningFoldersTracking");
        Intrinsics.checkNotNullParameter(posSource, "posSource");
        this.stringSource = stringSource;
        this.tripPlanningFoldersTracking = tripPlanningFoldersTracking;
        this.posSource = posSource;
        C78332b<FlightSearchDetails> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        this.removeItemObservable = c78332bM246056c;
    }

    private final FlightSearchParams createIntendedFlightSearchParam(FlightSearchDetails flightSearchDetails, LocalDate departureDate, LocalDate arrivalDate) {
        FlightSearchParams flightSearchParams = new FlightSearchParams();
        LocalDate localDate = departureDate == null ? new LocalDate(flightSearchDetails.getStartDate(), DateTimeZone.UTC) : departureDate;
        if (Intrinsics.m123810e(arrivalDate, departureDate)) {
            arrivalDate = isOneWay(flightSearchDetails) ? null : new LocalDate(flightSearchDetails.getEndDate(), DateTimeZone.UTC);
        }
        Location location = new Location();
        location.setDestinationId(flightSearchDetails.getOriginAirportCode());
        flightSearchParams.setDepartureLocation(location);
        Location location2 = new Location();
        location2.setDestinationId(flightSearchDetails.getDestinationAirportCode());
        flightSearchParams.setArrivalLocation(location2);
        flightSearchParams.setDepartureDate(localDate);
        flightSearchParams.setReturnDate(arrivalDate);
        flightSearchParams.setNumAdults(flightSearchDetails.getAdults());
        List<Integer> agesOfChildren = flightSearchDetails.getAgesOfChildren();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(agesOfChildren, 10));
        Iterator<T> it = agesOfChildren.iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            boolean z14 = true;
            if (iIntValue <= 1) {
                z14 = false;
            }
            arrayList.add(new ChildTraveler(iIntValue, z14));
        }
        flightSearchParams.setChildren(arrayList);
        return flightSearchParams;
    }

    public static /* synthetic */ FlightSearchParams createIntendedFlightSearchParam$default(TripPlanningFlightSectionUseCase tripPlanningFlightSectionUseCase, FlightSearchDetails flightSearchDetails, LocalDate localDate, LocalDate localDate2, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            localDate = null;
        }
        if ((i14 & 4) != 0) {
            localDate2 = null;
        }
        return tripPlanningFlightSectionUseCase.createIntendedFlightSearchParam(flightSearchDetails, localDate, localDate2);
    }

    private final FlightSearchParams createUnintendedFlightSearchParam(LocalDate startDate, LocalDate endDate) {
        FlightSearchParams flightSearchParams = new FlightSearchParams();
        flightSearchParams.setDepartureDate(startDate);
        flightSearchParams.setReturnDate(endDate);
        return flightSearchParams;
    }

    private final CharSequence getDetailSecondSubtitle(FlightSearchDetails flightSearchDetails) {
        String routeTypeEnum = flightSearchDetails.getRouteTypeEnum();
        String strFetch = Intrinsics.m123810e(routeTypeEnum, "ONE_WAY") ? this.stringSource.fetch(C14424R.string.flights_one_way_label) : Intrinsics.m123810e(routeTypeEnum, "ROUND_TRIP") ? this.stringSource.fetch(C14424R.string.flights_round_trip_label) : this.stringSource.fetch(C9869R.string.flights_multi_city_label);
        int adults = flightSearchDetails.getAdults() + flightSearchDetails.getAgesOfChildren().size();
        return this.stringSource.template(C9869R.string.flight_trip_planning_second_subtitle_TEMPLATE).put("flight_type_string", strFetch).put("traveler_string", this.stringSource.template(C14424R.plurals.recent_search_travelers_cont_desc_TEMPLATE, adults).put("travelers", adults).format().toString()).format().toString();
    }

    private final CharSequence getDetailSubtitle(FlightSearchDetails flightSearchDetails) {
        boolean zIsOneWay = isOneWay(flightSearchDetails);
        long startDate = flightSearchDetails.getStartDate();
        DateTimeZone dateTimeZone = DateTimeZone.UTC;
        LocalDate localDate = new LocalDate(startDate, dateTimeZone);
        LocalDate localDate2 = zIsOneWay ? null : new LocalDate(flightSearchDetails.getEndDate(), dateTimeZone);
        return localDate2 != null ? CalendarDateFormatter.INSTANCE.formatStartDashEnd(this.stringSource, localDate, localDate2) : LocaleBasedDateFormatUtils.localDateToMMMd(localDate);
    }

    private final CharSequence getDetailTitle(FlightSearchDetails flightSearchDetails) {
        return this.stringSource.fetchWithPhrase(C9867R.string.itin_flight_leg_detail_widget_title_TEMPLATE, C41077t.m123594n(TuplesKt.m122991a("departure", flightSearchDetails.getOriginAirportCode()), TuplesKt.m122991a("arrival", flightSearchDetails.getDestinationAirportCode())));
    }

    private final TripPlanningSearchCardDataItem getIntendedSearchCard(FlightSearchDetails flightSearchDetails, LocalDate startDate, LocalDate endDate, FlightLauncher launcher) {
        TripPlanningFlightSearchCardViewModel searchCardViewModel = getSearchCardViewModel(startDate, endDate, isOneWay(flightSearchDetails) && Intrinsics.m123810e(startDate, endDate), launcher);
        searchCardViewModel.setSearchParams(createIntendedFlightSearchParam(flightSearchDetails, startDate, endDate));
        return new TripPlanningSearchCardDataItem(4, searchCardViewModel);
    }

    private final TripPlanningFlightSearchCardViewModel getSearchCardViewModel(LocalDate startDate, LocalDate endDate, boolean isOneWay, FlightLauncher launcher) {
        return new TripPlanningFlightSearchCardViewModel(this.stringSource.fetch(C9869R.string.trip_planning_folder_flight_search_card_title_see_all_flights), isOneWay ? LocaleBasedDateFormatUtils.localDateToMMMd(startDate) : CalendarDateFormatter.INSTANCE.formatStartDashEnd(this.stringSource, startDate, endDate), "", launcher, this.tripPlanningFoldersTracking);
    }

    private final TripPlanningFlightDetailViewModel getTripPlanningFlightDetailViewModel(FlightSearchDetails flightSearchDetails, FlightLauncher flightLauncher, int cardPosition) {
        TripPlanningFlightDetailViewModel tripPlanningFlightDetailViewModel = new TripPlanningFlightDetailViewModel(getDetailTitle(flightSearchDetails), getDetailSubtitle(flightSearchDetails), getDetailSecondSubtitle(flightSearchDetails), "", flightLauncher, this.tripPlanningFoldersTracking, cardPosition);
        tripPlanningFlightDetailViewModel.setFlightSearchParams(createIntendedFlightSearchParam$default(this, flightSearchDetails, null, null, 6, null));
        return tripPlanningFlightDetailViewModel;
    }

    private final TripPlanningSearchCardDataItem getUnintendedSearchCard(LocalDate startDate, LocalDate endDate, FlightLauncher launcher) {
        TripPlanningFlightSearchCardViewModel searchCardViewModel = getSearchCardViewModel(startDate, endDate, Intrinsics.m123810e(startDate, endDate), launcher);
        searchCardViewModel.setSearchParams(createUnintendedFlightSearchParam(startDate, endDate));
        return new TripPlanningSearchCardDataItem(4, searchCardViewModel);
    }

    private final boolean isOneWay(FlightSearchDetails flightSearchDetails) {
        return Intrinsics.m123810e(flightSearchDetails.getRouteTypeEnum(), "ONE_WAY");
    }

    private final boolean isPOSSupported() {
        return this.posSource.getPointOfSale().supports(LineOfBusiness.FLIGHTS);
    }

    @NotNull
    public final C78332b<FlightSearchDetails> getRemoveItemObservable() {
        return this.removeItemObservable;
    }

    public final RecentSearchSection.Flight invoke(@NotNull SearchHistoryLobItems.FlightDetails details, @NotNull LocalDate startDate, @NotNull LocalDate endDate, @NotNull FlightLauncher flightLauncher) {
        Intrinsics.checkNotNullParameter(details, "details");
        Intrinsics.checkNotNullParameter(startDate, "startDate");
        Intrinsics.checkNotNullParameter(endDate, "endDate");
        Intrinsics.checkNotNullParameter(flightLauncher, "flightLauncher");
        if (details.getItems().isEmpty()) {
            return null;
        }
        int i14 = 0;
        List listM123533t = C41063f.m123533t(new LaunchTextDataItem(this.stringSource.fetch(C9869R.string.trip_planning_flight_section_header), 0, 2, null), getIntendedSearchCard((FlightSearchDetails) CollectionsKt.m123361v0(details.getItems()), startDate, endDate, flightLauncher), new LaunchTextDataItem(this.stringSource.fetch(C9869R.string.trip_planning_properties_carousel_title), TripPlanningFoldersDataKeys.SECTION_SUBHEADER_VIEW.getKey()));
        List list = listM123533t;
        List<FlightSearchDetails> items = details.getItems();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(items, 10));
        for (Object obj : items) {
            int i15 = i14 + 1;
            if (i14 < 0) {
                C41063f.m123537x();
            }
            arrayList.add(new TripPlanningFlightDetailDataItem(getTripPlanningFlightDetailViewModel((FlightSearchDetails) obj, flightLauncher, i14)));
            i14 = i15;
        }
        C41068k.m123544E(list, arrayList);
        return new RecentSearchSection.Flight(listM123533t);
    }

    @NotNull
    public final List<LaunchDataItem> invoke(@NotNull LocalDate startDate, @NotNull LocalDate endDate, @NotNull FlightLauncher flightLauncher) {
        Intrinsics.checkNotNullParameter(startDate, "startDate");
        Intrinsics.checkNotNullParameter(endDate, "endDate");
        Intrinsics.checkNotNullParameter(flightLauncher, "flightLauncher");
        if (isPOSSupported()) {
            return C41063f.m123530q(new LaunchTextDataItem(this.stringSource.fetch(C9869R.string.trip_planning_flight_section_header), 0, 2, null), getUnintendedSearchCard(startDate, endDate, flightLauncher));
        }
        return C41063f.m123527n();
    }
}
