package com.expedia.p125lx.search.suggestion;

import android.content.SharedPreferences;
import com.expedia.bookings.androidcommon.itin.ItinFiltersSource;
import com.expedia.bookings.androidcommon.itin.ItinSource;
import com.expedia.bookings.androidcommon.utils.fetchresource.IFetchResources;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.itin.tripstore.data.Itin;
import com.expedia.bookings.utils.DateTimeSource;
import com.expedia.bookings.utils.time.BaseJodaUtils;
import com.expedia.cars.utils.Navigation;
import com.expedia.p125lx.C16007R;
import com.expedia.p125lx.common.HotelItin;
import com.expedia.p125lx.common.LXUtils;
import com.expedia.p125lx.search.LXSearchData;
import com.expedia.p125lx.search.LXSearchDataSource;
import com.expedia.p125lx.search.suggestion.LXSearchDataProvider;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.joda.time.LocalDate;

/* compiled from: LXSearchDataProvider.kt */
@Metadata(m122959d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020(H\u0002J\u0018\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020 2\u0006\u0010,\u001a\u00020-H\u0016J\n\u0010.\u001a\u0004\u0018\u00010 H\u0016J\b\u0010/\u001a\u00020*H\u0016J\u0010\u00100\u001a\u00020&2\u0006\u0010\u001e\u001a\u00020\u001aH\u0002J \u00101\u001a\u0004\u0018\u00010 2\u0014\u0010\u001f\u001a\u0010\u0012\u0004\u0012\u00020\u001a\u0012\u0006\u0012\u0004\u0018\u00010302H\u0002J$\u00104\u001a\u00020\u001a2\u0006\u00105\u001a\u00020\u001a2\b\u00106\u001a\u0004\u0018\u00010\u001a2\b\u00107\u001a\u0004\u0018\u00010\u001aH\u0002J\u0018\u00108\u001a\u00020\u001a2\u0006\u00105\u001a\u00020\u001a2\u0006\u00107\u001a\u00020\u001aH\u0002J\u0010\u00109\u001a\u00020-2\u0006\u0010:\u001a\u00020-H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u0010\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0012\u0010\u0013R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0017X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001aX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001aX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u001aX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001aX\u0082D¢\u0006\u0002\n\u0000R\u0016\u0010\u001f\u001a\u0004\u0018\u00010 8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\"R\u0016\u0010#\u001a\u0004\u0018\u00010 8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b$\u0010\"¨\u0006;"}, m122960d2 = {"Lcom/expedia/lx/search/suggestion/LXSearchDataProvider;", "Lcom/expedia/lx/search/LXSearchDataSource;", "fetchResources", "Lcom/expedia/bookings/androidcommon/utils/fetchresource/IFetchResources;", "jsonUtilProvider", "Lcom/expedia/bookings/androidcommon/itin/ItinSource;", "stringSource", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "itinFilters", "Lcom/expedia/bookings/androidcommon/itin/ItinFiltersSource;", "dateTimeSource", "Lcom/expedia/bookings/utils/DateTimeSource;", "lxUtils", "Lcom/expedia/lx/common/LXUtils;", "<init>", "(Lcom/expedia/bookings/androidcommon/utils/fetchresource/IFetchResources;Lcom/expedia/bookings/androidcommon/itin/ItinSource;Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;Lcom/expedia/bookings/androidcommon/itin/ItinFiltersSource;Lcom/expedia/bookings/utils/DateTimeSource;Lcom/expedia/lx/common/LXUtils;)V", "sharedPref", "Landroid/content/SharedPreferences;", "getSharedPref", "()Landroid/content/SharedPreferences;", "sharedPref$delegate", "Lkotlin/Lazy;", "maxNumberOfDays", "", "defaultEndDate", "startDate", "", "endDate", "regionId", "location", "timeStamp", Navigation.NAV_RECENT_SEARCH_KEY, "Lcom/expedia/lx/search/LXSearchData;", "getRecentSearch", "()Lcom/expedia/lx/search/LXSearchData;", "hotelTripData", "getHotelTripData", "isItineraryValid", "", "itinerary", "Lcom/expedia/lx/common/HotelItin;", "saveSearchData", "", "lxSearchData", "currentDate", "Lorg/joda/time/LocalDate;", "getSearchData", "clearSearchData", "isWithinAllowedDays", "getValidRecentSearch", "", "", "getLocation", "city", "countrySubdivision", "countryCode", "getAddress", "getInTripStartDate", "checkInDate", "lx_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class LXSearchDataProvider implements LXSearchDataSource {
    public static final int $stable = 8;

    @NotNull
    private final DateTimeSource dateTimeSource;
    private final int defaultEndDate;

    @NotNull
    private final String endDate;

    @NotNull
    private final ItinFiltersSource itinFilters;

    @NotNull
    private final ItinSource jsonUtilProvider;

    @NotNull
    private final String location;

    @NotNull
    private final LXUtils lxUtils;
    private final int maxNumberOfDays;

    @NotNull
    private final String regionId;

    /* renamed from: sharedPref$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy sharedPref;

    @NotNull
    private final String startDate;

    @NotNull
    private final StringSource stringSource;

    @NotNull
    private final String timeStamp;

    public LXSearchDataProvider(@NotNull final IFetchResources fetchResources, @NotNull ItinSource jsonUtilProvider, @NotNull StringSource stringSource, @NotNull ItinFiltersSource itinFilters, @NotNull DateTimeSource dateTimeSource, @NotNull LXUtils lxUtils) {
        Intrinsics.checkNotNullParameter(fetchResources, "fetchResources");
        Intrinsics.checkNotNullParameter(jsonUtilProvider, "jsonUtilProvider");
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        Intrinsics.checkNotNullParameter(itinFilters, "itinFilters");
        Intrinsics.checkNotNullParameter(dateTimeSource, "dateTimeSource");
        Intrinsics.checkNotNullParameter(lxUtils, "lxUtils");
        this.jsonUtilProvider = jsonUtilProvider;
        this.stringSource = stringSource;
        this.itinFilters = itinFilters;
        this.dateTimeSource = dateTimeSource;
        this.lxUtils = lxUtils;
        this.sharedPref = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: f83.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return LXSearchDataProvider.sharedPref_delegate$lambda$0(fetchResources);
            }
        });
        this.maxNumberOfDays = 3;
        this.defaultEndDate = 3;
        this.startDate = "startDate";
        this.endDate = "endDate";
        this.regionId = "regionId";
        this.location = "location";
        this.timeStamp = "timeStamp";
    }

    private final String getAddress(String city, String countryCode) {
        return this.stringSource.template(C16007R.string.lx_destination_TEMPLATE).arg(0, city).arg(1, countryCode).format().toString();
    }

    private final LXSearchData getHotelTripData() {
        List<Itin> itinList = this.jsonUtilProvider.getItinList();
        ArrayList arrayList = new ArrayList();
        for (Object obj : itinList) {
            if (this.itinFilters.getUpcomingAndCurrent().invoke((Itin) obj, this.dateTimeSource).booleanValue()) {
                arrayList.add(obj);
            }
        }
        HotelItin hotelItin = this.lxUtils.getHotelItin(arrayList);
        if (hotelItin == null || !isItineraryValid(hotelItin)) {
            return null;
        }
        LocalDate checkInDate = hotelItin.getCheckInDate();
        Intrinsics.m123813h(checkInDate, "null cannot be cast to non-null type org.joda.time.LocalDate");
        LocalDate inTripStartDate = getInTripStartDate(checkInDate);
        LocalDate checkOutDate = hotelItin.getCheckOutDate();
        Intrinsics.m123813h(checkOutDate, "null cannot be cast to non-null type org.joda.time.LocalDate");
        String regionId = hotelItin.getRegionId();
        Intrinsics.m123813h(regionId, "null cannot be cast to non-null type kotlin.String");
        String city = hotelItin.getCity();
        Intrinsics.m123813h(city, "null cannot be cast to non-null type kotlin.String");
        return new LXSearchData(inTripStartDate, checkOutDate, regionId, getLocation(city, hotelItin.getCountrySubdivisionCode(), hotelItin.getCountryCode()));
    }

    private final LocalDate getInTripStartDate(LocalDate checkInDate) {
        LocalDate localDateNow = LocalDate.now();
        if (!localDateNow.isAfter(checkInDate)) {
            return checkInDate;
        }
        Intrinsics.m123812g(localDateNow);
        return localDateNow;
    }

    private final String getLocation(String city, String countrySubdivision, String countryCode) {
        return (countrySubdivision == null || StringsKt.m130339n0(countrySubdivision)) ? (countryCode == null || StringsKt.m130339n0(countryCode)) ? city : getAddress(city, countryCode) : getAddress(city, countrySubdivision);
    }

    private final LXSearchData getRecentSearch() {
        Map<String, ?> all = getSharedPref().getAll();
        if (all == null || all.isEmpty() || !isWithinAllowedDays(String.valueOf(all.get(this.timeStamp)))) {
            return null;
        }
        return getValidRecentSearch(all);
    }

    private final SharedPreferences getSharedPref() {
        return (SharedPreferences) this.sharedPref.getValue();
    }

    private final LXSearchData getValidRecentSearch(Map<String, ? extends Object> recentSearch) {
        LocalDate localDateNow = LocalDate.now();
        LocalDate localDate = new LocalDate(String.valueOf(recentSearch.get(this.startDate)));
        LocalDate localDate2 = new LocalDate(String.valueOf(recentSearch.get(this.endDate)));
        if (localDateNow.isAfter(localDate)) {
            localDate = localDateNow;
        }
        if (localDateNow.isAfter(localDate2)) {
            localDate2 = localDateNow.plusDays(this.defaultEndDate);
        }
        return new LXSearchData(localDate, localDate2, String.valueOf(recentSearch.get(this.regionId)), String.valueOf(recentSearch.get(this.location)));
    }

    private final boolean isItineraryValid(HotelItin itinerary) {
        String city;
        return (itinerary.getCheckInDate() == null || itinerary.getCheckOutDate() == null || (city = itinerary.getCity()) == null || StringsKt.m130339n0(city) || itinerary.getRegionId() == null) ? false : true;
    }

    private final boolean isWithinAllowedDays(String timeStamp) {
        return BaseJodaUtils.daysBetween(new LocalDate(timeStamp), LocalDate.now()) <= this.maxNumberOfDays;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SharedPreferences sharedPref_delegate$lambda$0(IFetchResources iFetchResources) {
        return iFetchResources.sharedPreferences("lxSearchData", 0);
    }

    @Override // com.expedia.p125lx.search.LXSearchDataSource
    public void clearSearchData() {
        SharedPreferences.Editor editorEdit = getSharedPref().edit();
        editorEdit.clear();
        editorEdit.apply();
    }

    @Override // com.expedia.p125lx.search.LXSearchDataSource
    public LXSearchData getSearchData() {
        LXSearchData recentSearch = getRecentSearch();
        if (recentSearch != null) {
            return recentSearch;
        }
        LXSearchData hotelTripData = getHotelTripData();
        if (hotelTripData != null) {
            return hotelTripData;
        }
        return null;
    }

    @Override // com.expedia.p125lx.search.LXSearchDataSource
    public void saveSearchData(@NotNull LXSearchData lxSearchData, @NotNull LocalDate currentDate) {
        Intrinsics.checkNotNullParameter(lxSearchData, "lxSearchData");
        Intrinsics.checkNotNullParameter(currentDate, "currentDate");
        SharedPreferences.Editor editorEdit = getSharedPref().edit();
        editorEdit.putString(this.startDate, lxSearchData.getStartDate().toString());
        editorEdit.putString(this.endDate, lxSearchData.getEndDate().toString());
        editorEdit.putString(this.regionId, lxSearchData.getRegionId());
        editorEdit.putString(this.location, lxSearchData.getLocation());
        editorEdit.putString(this.timeStamp, currentDate.toString());
        editorEdit.apply();
    }

    public /* synthetic */ LXSearchDataProvider(IFetchResources iFetchResources, ItinSource itinSource, StringSource stringSource, ItinFiltersSource itinFiltersSource, DateTimeSource dateTimeSource, LXUtils lXUtils, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(iFetchResources, itinSource, stringSource, itinFiltersSource, dateTimeSource, (i14 & 32) != 0 ? LXUtils.INSTANCE : lXUtils);
    }
}
