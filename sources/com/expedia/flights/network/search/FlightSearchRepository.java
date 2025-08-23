package com.expedia.flights.network.search;

import com.expedia.bookings.androidcommon.repository.Result;
import com.expedia.bookings.platformfeatures.result.EGResult;
import com.expedia.flights.data.FlightsSearchQueryParams;
import com.expedia.flights.network.search.FlightSearchNetworkDataSource;
import com.expedia.flights.results.FlightSearchLoadingResult;
import com.expedia.flights.search.params.FlightSearchQueryParams;
import com.expedia.flights.shared.FlightsConstants;
import kotlin.Metadata;
import kotlin.Pair;
import ma.C46469e;
import org.jetbrains.annotations.NotNull;
import p573rf.AndroidPriceAlertsOptInMutation;
import p749xq.PackagesNearbyAirportsQuery;
import ro.AndroidFlightsResultsFlightsSearchQuery;
import ro.AndroidFlightsSearchResultsLoadingQuery;
import vt3.AbstractC78335e;
import ws3.AbstractC80849q;
import ws3.InterfaceC80856x;
import xs3.InterfaceC83962c;

/* compiled from: FlightSearchRepository.kt */
@Metadata(m122959d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001JG\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00042\u0006\u0010\t\u001a\u00020\b2\n\u0010\f\u001a\u00060\nj\u0002`\u000b2\u0006\u0010\u000e\u001a\u00020\rH&¢\u0006\u0004\b\u0010\u0010\u0011JO\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0013\u001a\u00020\u00122\"\u0010\u0018\u001a\u001e\u0012\u001a\u0012\u0018\u0012\b\u0012\u00060\nj\u0002`\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u00160\u00150\u00142\u0006\u0010\t\u001a\u00020\b2\n\u0010\f\u001a\u00060\nj\u0002`\u000bH&¢\u0006\u0004\b\u001a\u0010\u001bJS\u0010 \u001a\u00020\u00192\u0006\u0010\u0013\u001a\u00020\u00122\"\u0010\u0018\u001a\u001e\u0012\u001a\u0012\u0018\u0012\b\u0012\u00060\nj\u0002`\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u00160\u00150\u00142\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u001eH&¢\u0006\u0004\b \u0010!J%\u0010&\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010%0$0#2\u0006\u0010\u0013\u001a\u00020\"H&¢\u0006\u0004\b&\u0010'J-\u0010,\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010+0$0#2\u0006\u0010)\u001a\u00020(2\u0006\u0010*\u001a\u00020\bH&¢\u0006\u0004\b,\u0010-J-\u00100\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010.\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010/\u001a\u00020\u001eH&¢\u0006\u0004\b0\u00101¨\u00062"}, m122960d2 = {"Lcom/expedia/flights/network/search/FlightSearchRepository;", "", "Lcom/expedia/flights/data/FlightsSearchQueryParams;", "queryParams", "Lws3/x;", "Lma/e;", "Lro/c$f;", "observer", "", "pageHeaderValue", "", "Lcom/expedia/flights/results/LegNumber;", FlightsConstants.LEG_NUMBER, "Lcom/expedia/flights/network/search/FlightSearchNetworkDataSource$LogMetadata;", "logMetadata", "Lxs3/c;", "flightSearch", "(Lcom/expedia/flights/data/FlightsSearchQueryParams;Lws3/x;Ljava/lang/String;ILcom/expedia/flights/network/search/FlightSearchNetworkDataSource$LogMetadata;)Lxs3/c;", "Lro/d;", "query", "Lvt3/e;", "Lkotlin/Pair;", "Lcom/expedia/bookings/androidcommon/repository/Result;", "Lcom/expedia/flights/results/FlightSearchLoadingResult;", "subject", "", "flightsLoadingSearch", "(Lro/d;Lvt3/e;Ljava/lang/String;I)V", "Lcom/expedia/flights/search/params/FlightSearchQueryParams;", "flightSearchQueryParams", "", "isSilentLoadingSearchCacheHydrationRequired", "flightsLoadingSearchWithCaching", "(Lro/d;Lvt3/e;Ljava/lang/String;Lcom/expedia/flights/search/params/FlightSearchQueryParams;Z)V", "Lxq/a;", "Lws3/q;", "Lcom/expedia/bookings/platformfeatures/result/EGResult;", "Lxq/a$c;", "flightsPackagesNearbyAirportsSearch", "(Lxq/a;)Lws3/q;", "Lrf/d;", "priceAlertsMutation", "pageHeaders", "Lrf/d$b;", "updatePriceAlert", "(Lrf/d;Ljava/lang/String;)Lws3/q;", "sliceIndex", "shouldLogNetworkCall", "getLogMetadataFromQuery", "(Lcom/expedia/flights/data/FlightsSearchQueryParams;Ljava/lang/Integer;Z)Lcom/expedia/flights/network/search/FlightSearchNetworkDataSource$LogMetadata;", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface FlightSearchRepository {

    /* compiled from: FlightSearchRepository.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ FlightSearchNetworkDataSource.LogMetadata getLogMetadataFromQuery$default(FlightSearchRepository flightSearchRepository, FlightsSearchQueryParams flightsSearchQueryParams, Integer num, boolean z14, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getLogMetadataFromQuery");
            }
            if ((i14 & 2) != 0) {
                num = null;
            }
            if ((i14 & 4) != 0) {
                z14 = true;
            }
            return flightSearchRepository.getLogMetadataFromQuery(flightsSearchQueryParams, num, z14);
        }
    }

    @NotNull
    InterfaceC83962c flightSearch(@NotNull FlightsSearchQueryParams queryParams, @NotNull InterfaceC80856x<C46469e<AndroidFlightsResultsFlightsSearchQuery.Data>> observer, @NotNull String pageHeaderValue, int legNumber, @NotNull FlightSearchNetworkDataSource.LogMetadata logMetadata);

    void flightsLoadingSearch(@NotNull AndroidFlightsSearchResultsLoadingQuery query, @NotNull AbstractC78335e<Pair<Integer, Result<FlightSearchLoadingResult>>> subject, @NotNull String pageHeaderValue, int legNumber);

    void flightsLoadingSearchWithCaching(@NotNull AndroidFlightsSearchResultsLoadingQuery query, @NotNull AbstractC78335e<Pair<Integer, Result<FlightSearchLoadingResult>>> subject, @NotNull String pageHeaderValue, @NotNull FlightSearchQueryParams flightSearchQueryParams, boolean isSilentLoadingSearchCacheHydrationRequired);

    @NotNull
    AbstractC80849q<EGResult<PackagesNearbyAirportsQuery.Data>> flightsPackagesNearbyAirportsSearch(@NotNull PackagesNearbyAirportsQuery query);

    @NotNull
    FlightSearchNetworkDataSource.LogMetadata getLogMetadataFromQuery(@NotNull FlightsSearchQueryParams queryParams, Integer sliceIndex, boolean shouldLogNetworkCall);

    @NotNull
    AbstractC80849q<EGResult<AndroidPriceAlertsOptInMutation.Data>> updatePriceAlert(@NotNull AndroidPriceAlertsOptInMutation priceAlertsMutation, @NotNull String pageHeaders);
}
