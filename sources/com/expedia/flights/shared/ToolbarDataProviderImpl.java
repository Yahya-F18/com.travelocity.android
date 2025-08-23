package com.expedia.flights.shared;

import com.expedia.bookings.androidcommon.utils.stringFetcher.IHtmlCompat;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.data.SuggestionV4;
import com.expedia.bookings.data.flights.FlightSearchParams;
import com.expedia.bookings.utils.SuggestionStrUtils;
import com.expedia.bookings.utils.time.LocaleBasedDateFormatUtils;
import com.expedia.flights.C14424R;
import com.google.android.libraries.places.api.model.PlaceTypes;
import com.salesforce.marketingcloud.storage.p158db.C20312i;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: ToolbarDataProviderImpl.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J.\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\n\u0010\f\u001a\u00060\rj\u0002`\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\u0018\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J\u0018\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J$\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u00102\n\u0010\f\u001a\u00060\rj\u0002`\u000e2\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J$\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u00102\n\u0010\f\u001a\u00060\rj\u0002`\u000e2\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J\u0010\u0010\u0018\u001a\u00020\u00142\u0006\u0010\u0019\u001a\u00020\u001aH\u0002J\u0010\u0010\u001b\u001a\u00020\r2\u0006\u0010\u001c\u001a\u00020\u0010H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001d"}, m122960d2 = {"Lcom/expedia/flights/shared/ToolbarDataProviderImpl;", "Lcom/expedia/flights/shared/ToolbarDataProvider;", "htmlCompat", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/IHtmlCompat;", "stringSource", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "<init>", "(Lcom/expedia/bookings/androidcommon/utils/stringFetcher/IHtmlCompat;Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;)V", "getToolbarData", "Lcom/expedia/flights/shared/ToolbarData;", "screen", "Lcom/expedia/flights/shared/ScreenType;", FlightsConstants.LEG_NUMBER, "", "Lcom/expedia/flights/results/LegNumber;", "searchParams", "Lcom/expedia/bookings/data/flights/FlightSearchParams;", "isFlightsStandalone", "", "getSubtitleForDetails", "", "getTitleForDetails", "getSubtitleForResults", "getTitleForResults", "getAirportName", PlaceTypes.AIRPORT, "Lcom/expedia/bookings/data/SuggestionV4;", "getTravelerCount", "flightSearchParams", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class ToolbarDataProviderImpl implements ToolbarDataProvider {
    public static final int $stable = 8;

    @NotNull
    private final IHtmlCompat htmlCompat;

    @NotNull
    private final StringSource stringSource;

    /* compiled from: ToolbarDataProviderImpl.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[FlightSearchParams.TripType.values().length];
            try {
                iArr[FlightSearchParams.TripType.ONE_WAY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[FlightSearchParams.TripType.RETURN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[FlightSearchParams.TripType.MULTI_DEST.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public ToolbarDataProviderImpl(@NotNull IHtmlCompat htmlCompat, @NotNull StringSource stringSource) {
        Intrinsics.checkNotNullParameter(htmlCompat, "htmlCompat");
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        this.htmlCompat = htmlCompat;
        this.stringSource = stringSource;
    }

    private final String getAirportName(SuggestionV4 airport) {
        SuggestionV4.Airport airport2;
        String str;
        SuggestionV4.HierarchyInfo hierarchyInfo = airport.hierarchyInfo;
        if (hierarchyInfo != null && (airport2 = hierarchyInfo.airport) != null && (str = airport2.airportCode) != null) {
            if (str.length() <= 0) {
                str = null;
            }
            if (str != null) {
                return str;
            }
        }
        IHtmlCompat iHtmlCompat = this.htmlCompat;
        String displayNameOrAnyAvailable = airport.regionNames.getDisplayNameOrAnyAvailable();
        Intrinsics.checkNotNullExpressionValue(displayNameOrAnyAvailable, "getDisplayNameOrAnyAvailable(...)");
        String cityName = SuggestionStrUtils.formatCityName(iHtmlCompat.stripHtml(displayNameOrAnyAvailable));
        Intrinsics.checkNotNullExpressionValue(cityName, "formatCityName(...)");
        return cityName;
    }

    private final String getSubtitleForDetails(FlightSearchParams searchParams, boolean isFlightsStandalone) {
        String strLocalDateToMMMd = LocaleBasedDateFormatUtils.localDateToMMMd(searchParams.getTravelStartDate());
        String strLocalDateToMMMd2 = LocaleBasedDateFormatUtils.localDateToMMMd(searchParams.getTravelEndDate());
        int travelerCount = getTravelerCount(searchParams);
        String strFetchQuantityString = this.stringSource.fetchQuantityString(C14424R.plurals.number_of_travelers_TEMPLATE, travelerCount, Integer.valueOf(travelerCount));
        if (isFlightsStandalone) {
            FlightSearchParams.TripType tripType = searchParams.getTripType();
            int i14 = tripType == null ? -1 : WhenMappings.$EnumSwitchMapping$0[tripType.ordinal()];
            String string = i14 != 1 ? i14 != 2 ? i14 != 3 ? null : this.stringSource.template(C14424R.string.flights_results_toolbar_info_site_subtitle_md_TEMPLATE).put(C20312i.a.f69505h, strLocalDateToMMMd).put(C20312i.a.f69506i, strLocalDateToMMMd2).put("travelers", strFetchQuantityString).format().toString() : this.stringSource.template(C14424R.string.flights_results_toolbar_info_site_subtitle_rt_TEMPLATE).put("origin", getAirportName(searchParams.getDepartureAirport())).put(C20312i.a.f69505h, strLocalDateToMMMd).put(C20312i.a.f69506i, strLocalDateToMMMd2).put("travelers", strFetchQuantityString).put("destination", getAirportName(searchParams.getArrivalAirport())).format().toString() : this.stringSource.template(C14424R.string.flights_results_toolbar_info_site_subtitle_ow_TEMPLATE).put("origin", getAirportName(searchParams.getDepartureAirport())).put("date", strLocalDateToMMMd).put("travelers", strFetchQuantityString).put("destination", getAirportName(searchParams.getArrivalAirport())).format().toString();
            if (string != null) {
                return string;
            }
        }
        return searchParams.getTripType() == FlightSearchParams.TripType.ONE_WAY ? this.stringSource.template(C14424R.string.rate_details_toolbar_subtitle_for_ow_TEMPLATE).put("departure_date", strLocalDateToMMMd).put("travelers", strFetchQuantityString).format().toString() : this.stringSource.template(C14424R.string.rate_details_toolbar_subtitle_for_rt_md_TEMPLATE).put(C20312i.a.f69505h, strLocalDateToMMMd).put(C20312i.a.f69506i, strLocalDateToMMMd2).put("travelers", strFetchQuantityString).format().toString();
    }

    private final String getSubtitleForResults(FlightSearchParams searchParams, int legNumber, boolean isFlightsStandalone) {
        int travelerCount = getTravelerCount(searchParams);
        String strFetchQuantityString = this.stringSource.fetchQuantityString(C14424R.plurals.number_of_travelers_TEMPLATE, travelerCount, Integer.valueOf(travelerCount));
        String airportName = getAirportName(searchParams.getDepartureAirport(legNumber));
        String airportName2 = getAirportName(searchParams.getArrivalAirport(legNumber));
        String strLocalDateToMMMd = LocaleBasedDateFormatUtils.localDateToMMMd(searchParams.getTravelDate(legNumber));
        return isFlightsStandalone ? searchParams.getTripType() == FlightSearchParams.TripType.MULTI_DEST ? this.stringSource.template(C14424R.string.flights_results_toolbar_fsr_subtitle_md_TEMPLATE).put("date", strLocalDateToMMMd).put("travelers", strFetchQuantityString).format().toString() : this.stringSource.template(C14424R.string.flights_results_toolbar_fsr_subtitle_TEMPLATE).put("origin", airportName).put("date", strLocalDateToMMMd).put("travelers", strFetchQuantityString).put("destination", airportName2).format().toString() : this.stringSource.template(C14424R.string.packages_toolbar_fsr_subtitle_TEMPLATE).put("date", strLocalDateToMMMd).put("travelers", strFetchQuantityString).format().toString();
    }

    private final String getTitleForDetails(FlightSearchParams searchParams, boolean isFlightsStandalone) {
        if (isFlightsStandalone) {
            return this.stringSource.fetch(C14424R.string.flights_results_toolbar_info_site_title);
        }
        if (searchParams.getTripType() == FlightSearchParams.TripType.MULTI_DEST) {
            return this.stringSource.fetch(C14424R.string.toolbar_title_for_md);
        }
        return this.stringSource.template(C14424R.string.rate_details_toolbar_title_for_ow_rt_TEMPLATE).put("destination_airport", getAirportName(searchParams.getArrivalAirport())).format().toString();
    }

    private final String getTitleForResults(FlightSearchParams searchParams, int legNumber, boolean isFlightsStandalone) {
        String airportName = getAirportName(searchParams.getDepartureAirport(legNumber));
        String airportName2 = getAirportName(searchParams.getArrivalAirport(legNumber));
        if (isFlightsStandalone) {
            FlightSearchParams.TripType tripType = searchParams.getTripType();
            int i14 = tripType == null ? -1 : WhenMappings.$EnumSwitchMapping$0[tripType.ordinal()];
            String string = i14 != 1 ? i14 != 2 ? i14 != 3 ? null : this.stringSource.template(C14424R.string.flights_results_toolbar_fsr_title_md_TEMPLATE).put("destination", airportName2).format().toString() : legNumber > 0 ? this.stringSource.fetch(C14424R.string.flights_results_toolbar_fsr_title_returning_rt_in) : this.stringSource.fetch(C14424R.string.flights_results_toolbar_fsr_title_departing_rt_out) : this.stringSource.fetch(C14424R.string.flights_results_toolbar_fsr_title_departing_ow);
            if (string != null) {
                return string;
            }
        }
        return searchParams.getTripType() == FlightSearchParams.TripType.MULTI_DEST ? this.stringSource.fetch(C14424R.string.toolbar_title_for_md) : this.stringSource.template(C14424R.string.flights_results_toolbar).put("departure_airport", airportName).put("arrival_airport", airportName2).format().toString();
    }

    private final int getTravelerCount(FlightSearchParams flightSearchParams) {
        return flightSearchParams.getAdults() + flightSearchParams.getChildren().size();
    }

    @Override // com.expedia.flights.shared.ToolbarDataProvider
    @NotNull
    public ToolbarData getToolbarData(@NotNull ScreenType screen, int legNumber, FlightSearchParams searchParams, boolean isFlightsStandalone) {
        Intrinsics.checkNotNullParameter(screen, "screen");
        return searchParams != null ? (screen == ScreenType.RESULTS || screen == ScreenType.ERROR_ON_RESULTS) ? new ToolbarData(getTitleForResults(searchParams, legNumber, isFlightsStandalone), getSubtitleForResults(searchParams, legNumber, isFlightsStandalone)) : new ToolbarData(getTitleForDetails(searchParams, isFlightsStandalone), getSubtitleForDetails(searchParams, isFlightsStandalone)) : new ToolbarData("", "");
    }
}
