package com.expedia.flights.data;

import com.expedia.bookings.data.flights.FlightSearchParams;
import com.expedia.bookings.growth.utils.ShareLogConstants;
import com.expedia.flights.results.LegNumberKt;
import com.expedia.flights.search.params.FlightSearchQueryParams;
import com.expedia.flights.search.params.converter.JourneySearchCriteriaConverter;
import com.expedia.flights.shared.FlightsConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import md0.ContextInput;
import md0.FlightsJourneyCriteriaInput;
import md0.FlightsSearchComponentCriteriaInput;
import md0.FlightsSearchContextInput;
import md0.FlightsSearchFilterValuesInput;
import md0.FlightsSortOptionTypeInput;
import md0.InsuranceCriteriaInput;
import md0.PaginationInput;
import md0.ShoppingContextInput;
import md0.ShoppingSearchCriteriaInput;
import md0.SideSheetQueryContextInput;
import md0.b41;
import md0.i91;
import md0.q91;
import org.jetbrains.annotations.NotNull;
import p415lq.FlightsJourneySearchCriteria;
import ro.AndroidFlightsResultsFlightsSearchQuery;
import to.AndroidFlightsSearchCodeShareResultsQuery;

/* compiled from: FlightsSearchQueryParams.kt */
@Metadata(m122959d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0005\u001a\u00020\u0004*\u00020\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u008f\u0001\u0010\u001d\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\u0013\u001a\u00020\u00122\u000e\b\u0002\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u000f2\u000e\b\u0002\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u000f2\u000e\b\u0002\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u000f2\u000e\b\u0002\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u000f2\u0006\u0010\u001c\u001a\u00020\u0012¢\u0006\u0004\b\u001d\u0010\u001e\u001aí\u0001\u0010/\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010 \u001a\u00020\u001f2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010!2\u0010\b\u0002\u0010%\u001a\n\u0012\u0004\u0012\u00020$\u0018\u00010#2\n\b\u0002\u0010'\u001a\u0004\u0018\u00010&2\n\b\u0002\u0010)\u001a\u0004\u0018\u00010(2\u000e\b\u0002\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u000f2\b\u0010+\u001a\u0004\u0018\u00010*2\u000e\b\u0002\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u000f2\u000e\b\u0002\u0010-\u001a\b\u0012\u0004\u0012\u00020,0\u000f2\b\b\u0002\u0010.\u001a\u00020\u00122\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u000f2\u0010\b\u0002\u0010\u0019\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00180\u000f2\u0010\b\u0002\u0010\u001b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u000f2\u0006\u0010\u001c\u001a\u00020\u0012H\u0002¢\u0006\u0004\b/\u00100¨\u00061"}, m122960d2 = {"Lcom/expedia/flights/data/FlightsSearchQueryParams;", "Lro/c;", "toAndroidFlightsResultsFlightsSearchQuery", "(Lcom/expedia/flights/data/FlightsSearchQueryParams;)Lro/c;", "Lto/a;", "toAndroidCodeShareFlightsSearchQuery", "(Lcom/expedia/flights/data/FlightsSearchQueryParams;)Lto/a;", "Lmd0/u40;", "contextInput", "Lcom/expedia/flights/search/params/FlightSearchQueryParams;", "flightSearchQueryParams", "Lcom/expedia/flights/search/params/converter/JourneySearchCriteriaConverter;", "journeySearchCriteriaConverter", "Lmd0/db3;", FlightsConstants.SHOPPING_CONTEXT, "Lma/w0;", "Lmd0/o91;", "flightsSearchContextInput", "", "faresOnSearchResultsEnabled", "Lmd0/fm2;", "searchPagination", "Lmd0/b41;", "faresSeparationType", "Lmd0/ff3;", "sideSheetQueryContext", "Lmd0/q91;", "flightsSearchExperienceType", "hideDetailsExpando", "getLoadedSearchQuery", "(Lmd0/u40;Lcom/expedia/flights/search/params/FlightSearchQueryParams;Lcom/expedia/flights/search/params/converter/JourneySearchCriteriaConverter;Lmd0/db3;Lma/w0;ZLma/w0;Lma/w0;Lma/w0;Lma/w0;Z)Lcom/expedia/flights/data/FlightsSearchQueryParams;", "Lcom/expedia/bookings/data/flights/FlightSearchParams;", "searchParams", "Lmd0/dc1;", ShareLogConstants.SORT_TYPE, "", "Lmd0/r91;", "filtersList", "Lmd0/ge3;", "shoppingSearchCriteriaInput", "Lmd0/m91;", "searchComponentCriteria", "Lmd0/i91;", "queryState", "Lmd0/hq1;", "insuranceCriteriaInput", "includeCarryOverFilter", "getFlightSearchQuery", "(Lmd0/u40;Lcom/expedia/bookings/data/flights/FlightSearchParams;Lmd0/db3;Lma/w0;Lmd0/dc1;Ljava/util/List;Lmd0/ge3;Lmd0/m91;Lma/w0;Lmd0/i91;Lma/w0;Lma/w0;ZLma/w0;Lma/w0;Lma/w0;Z)Lcom/expedia/flights/data/FlightsSearchQueryParams;", "flights_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class FlightsSearchQueryParamsKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final FlightsSearchQueryParams getFlightSearchQuery(ContextInput contextInput, FlightSearchParams flightSearchParams, ShoppingContextInput shoppingContextInput, AbstractC46506w0<FlightsSearchContextInput> abstractC46506w0, FlightsSortOptionTypeInput flightsSortOptionTypeInput, List<FlightsSearchFilterValuesInput> list, ShoppingSearchCriteriaInput shoppingSearchCriteriaInput, FlightsSearchComponentCriteriaInput flightsSearchComponentCriteriaInput, AbstractC46506w0<PaginationInput> abstractC46506w02, i91 i91Var, AbstractC46506w0<? extends b41> abstractC46506w03, AbstractC46506w0<InsuranceCriteriaInput> abstractC46506w04, boolean z14, AbstractC46506w0<Boolean> abstractC46506w05, AbstractC46506w0<SideSheetQueryContextInput> abstractC46506w06, AbstractC46506w0<? extends q91> abstractC46506w07, boolean z15) {
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        AbstractC46506w0 abstractC46506w0M146519c = companion.m146519c(flightSearchParams.getTravelerDetails());
        AbstractC46506w0 abstractC46506w0M146519c2 = companion.m146519c(flightSearchParams.getSearchPreferences());
        AbstractC46506w0 abstractC46506w0M146519c3 = companion.m146519c(flightsSortOptionTypeInput);
        AbstractC46506w0 abstractC46506w0M146519c4 = companion.m146519c(list);
        AbstractC46506w0 abstractC46506w0M146519c5 = companion.m146519c(shoppingSearchCriteriaInput);
        List<FlightsJourneyCriteriaInput> journeyCriteria = flightSearchParams.getJourneyCriteria();
        return new FlightsSearchQueryParams(contextInput, companion.m146519c(flightsSearchComponentCriteriaInput), journeyCriteria, abstractC46506w0M146519c3, abstractC46506w0M146519c4, abstractC46506w0M146519c, abstractC46506w0, companion.m146519c(i91Var), abstractC46506w0M146519c2, abstractC46506w0M146519c5, companion.m146519c(shoppingContextInput), abstractC46506w03, null, abstractC46506w02, abstractC46506w04, companion.m146517a(), abstractC46506w06, abstractC46506w07, z14, abstractC46506w05, z15, 4096, null);
    }

    @NotNull
    public static final FlightsSearchQueryParams getLoadedSearchQuery(@NotNull ContextInput contextInput, @NotNull FlightSearchQueryParams flightSearchQueryParams, @NotNull JourneySearchCriteriaConverter journeySearchCriteriaConverter, ShoppingContextInput shoppingContextInput, @NotNull AbstractC46506w0<FlightsSearchContextInput> flightsSearchContextInput, boolean z14, @NotNull AbstractC46506w0<PaginationInput> searchPagination, @NotNull AbstractC46506w0<? extends b41> faresSeparationType, @NotNull AbstractC46506w0<SideSheetQueryContextInput> sideSheetQueryContext, @NotNull AbstractC46506w0<? extends q91> flightsSearchExperienceType, boolean z15) {
        Intrinsics.checkNotNullParameter(contextInput, "contextInput");
        Intrinsics.checkNotNullParameter(flightSearchQueryParams, "flightSearchQueryParams");
        Intrinsics.checkNotNullParameter(journeySearchCriteriaConverter, "journeySearchCriteriaConverter");
        Intrinsics.checkNotNullParameter(flightsSearchContextInput, "flightsSearchContextInput");
        Intrinsics.checkNotNullParameter(searchPagination, "searchPagination");
        Intrinsics.checkNotNullParameter(faresSeparationType, "faresSeparationType");
        Intrinsics.checkNotNullParameter(sideSheetQueryContext, "sideSheetQueryContext");
        Intrinsics.checkNotNullParameter(flightsSearchExperienceType, "flightsSearchExperienceType");
        boolean z16 = flightSearchQueryParams.getSearchParams().getTripType() == FlightSearchParams.TripType.RETURN && LegNumberKt.isSecondLeg(flightSearchQueryParams.getLegNumber());
        if (flightSearchQueryParams.getFlightsJourneySearchCriteria() != null) {
            FlightsJourneySearchCriteria flightsJourneySearchCriteria = flightSearchQueryParams.getFlightsJourneySearchCriteria();
            String str = flightSearchQueryParams.getSearchParams().getArrivalAirport().gaiaId;
            Intrinsics.m123812g(str);
            AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
            FlightsSearchQueryParams flightSearchQuery = journeySearchCriteriaConverter.toFlightSearchQuery(flightsJourneySearchCriteria, str, searchPagination, faresSeparationType, companion.m146519c(flightSearchQueryParams.getInsuranceCriteriaInput()), z16, companion.m146519c(Boolean.valueOf(z14)), sideSheetQueryContext, flightsSearchExperienceType, z15);
            if (flightSearchQuery != null) {
                return flightSearchQuery;
            }
        }
        FlightSearchParams searchParams = flightSearchQueryParams.getSearchParams();
        FlightsSortOptionTypeInput sortType = flightSearchQueryParams.getSortType();
        List<FlightsSearchFilterValuesInput> filtersList = flightSearchQueryParams.getFiltersList();
        ShoppingSearchCriteriaInput shoppingSearchCriteriaInput = flightSearchQueryParams.getShoppingSearchCriteriaInput();
        FlightsSearchComponentCriteriaInput searchComponentCriteria = flightSearchQueryParams.getSearchComponentCriteria();
        i91 queryState = flightSearchQueryParams.getQueryState();
        AbstractC46506w0.Companion companion2 = AbstractC46506w0.INSTANCE;
        return getFlightSearchQuery(contextInput, searchParams, shoppingContextInput, flightsSearchContextInput, sortType, filtersList, shoppingSearchCriteriaInput, searchComponentCriteria, searchPagination, queryState, faresSeparationType, companion2.m146519c(flightSearchQueryParams.getInsuranceCriteriaInput()), z16, companion2.m146519c(Boolean.valueOf(z14)), sideSheetQueryContext, flightsSearchExperienceType, z15);
    }

    @NotNull
    public static final AndroidFlightsSearchCodeShareResultsQuery toAndroidCodeShareFlightsSearchQuery(@NotNull FlightsSearchQueryParams flightsSearchQueryParams) {
        Intrinsics.checkNotNullParameter(flightsSearchQueryParams, "<this>");
        return new AndroidFlightsSearchCodeShareResultsQuery(flightsSearchQueryParams.getContext(), flightsSearchQueryParams.getFlightsSearchComponentCriteria(), flightsSearchQueryParams.getJourneyCriteria(), flightsSearchQueryParams.getSortOption(), flightsSearchQueryParams.getSearchFiltersList(), flightsSearchQueryParams.getTravelerDetails(), flightsSearchQueryParams.getFlightsSearchContext(), flightsSearchQueryParams.getQueryState(), flightsSearchQueryParams.getSearchPreferences(), flightsSearchQueryParams.getShoppingSearchCriteria(), flightsSearchQueryParams.getShoppingContext(), flightsSearchQueryParams.getFaresSeparationType(), flightsSearchQueryParams.getInsuranceCriteria(), flightsSearchQueryParams.getFlightsListingsViewType(), flightsSearchQueryParams.getSideSheetQueryContext(), flightsSearchQueryParams.getFlightsSearchExperienceType(), flightsSearchQueryParams.getFaresOnSearchResultsEnabled(), null, 131072, null);
    }

    @NotNull
    public static final AndroidFlightsResultsFlightsSearchQuery toAndroidFlightsResultsFlightsSearchQuery(@NotNull FlightsSearchQueryParams flightsSearchQueryParams) {
        Intrinsics.checkNotNullParameter(flightsSearchQueryParams, "<this>");
        return new AndroidFlightsResultsFlightsSearchQuery(flightsSearchQueryParams.getContext(), flightsSearchQueryParams.getFlightsSearchComponentCriteria(), flightsSearchQueryParams.getJourneyCriteria(), flightsSearchQueryParams.getSortOption(), flightsSearchQueryParams.getSearchFiltersList(), flightsSearchQueryParams.getTravelerDetails(), flightsSearchQueryParams.getFlightsSearchContext(), flightsSearchQueryParams.getQueryState(), flightsSearchQueryParams.getSearchPreferences(), flightsSearchQueryParams.getShoppingSearchCriteria(), flightsSearchQueryParams.getShoppingContext(), flightsSearchQueryParams.getFaresSeparationType(), flightsSearchQueryParams.getFlightsDevicePermissionsInput(), flightsSearchQueryParams.getSearchPagination(), flightsSearchQueryParams.getInsuranceCriteria(), flightsSearchQueryParams.getFlightsListingsViewType(), flightsSearchQueryParams.getFaresOnSearchResultsEnabled(), flightsSearchQueryParams.getIncludeCarryOverFilter(), flightsSearchQueryParams.getHideDetailsExpando());
    }
}
