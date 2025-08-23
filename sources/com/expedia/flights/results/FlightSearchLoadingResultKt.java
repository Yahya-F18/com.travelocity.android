package com.expedia.flights.results;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p415lq.PaginationFragment;
import ro.AndroidFlightsSearchResultsLoadingQuery;

/* compiled from: FlightSearchLoadingResult.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0006\u001a\u00020\u0005*\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0011\u0010\n\u001a\u00020\t*\u00020\b¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m122960d2 = {"Lro/d$b;", "Lcom/expedia/flights/results/FlightSearchLoadingResult;", "toFlightSearchLoadingResult", "(Lro/d$b;)Lcom/expedia/flights/results/FlightSearchLoadingResult;", "Llq/kg;", "Lcom/expedia/flights/results/Pagination;", "toPagination", "(Llq/kg;)Lcom/expedia/flights/results/Pagination;", "Lro/d$h;", "Lcom/expedia/flights/results/PaginationConfig;", "toPaginationConfig", "(Lro/d$h;)Lcom/expedia/flights/results/PaginationConfig;", "flights_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class FlightSearchLoadingResultKt {
    @NotNull
    public static final FlightSearchLoadingResult toFlightSearchLoadingResult(AndroidFlightsSearchResultsLoadingQuery.Data data) {
        AndroidFlightsSearchResultsLoadingQuery.FlightsSearch flightsSearch;
        AndroidFlightsSearchResultsLoadingQuery.ListingResult listingResult;
        AndroidFlightsSearchResultsLoadingQuery.OnFlightsLoadingListingResult onFlightsLoadingListingResult;
        List<AndroidFlightsSearchResultsLoadingQuery.PaginationConfig> listM206264b;
        AndroidFlightsSearchResultsLoadingQuery.FlightsSearch flightsSearch2;
        AndroidFlightsSearchResultsLoadingQuery.ListingResult listingResult2;
        AndroidFlightsSearchResultsLoadingQuery.OnFlightsLoadingListingResult onFlightsLoadingListingResult2;
        AndroidFlightsSearchResultsLoadingQuery.DetailsConfig detailsConfig;
        List<AndroidFlightsSearchResultsLoadingQuery.PaginationInfo> listM206259a;
        AndroidFlightsSearchResultsLoadingQuery.PaginationInfo paginationInfo;
        PaginationFragment paginationFragment;
        ArrayList arrayList = null;
        Pagination pagination = (data == null || (flightsSearch2 = data.getFlightsSearch()) == null || (listingResult2 = flightsSearch2.getListingResult()) == null || (onFlightsLoadingListingResult2 = listingResult2.getOnFlightsLoadingListingResult()) == null || (detailsConfig = onFlightsLoadingListingResult2.getDetailsConfig()) == null || (listM206259a = detailsConfig.m206259a()) == null || (paginationInfo = (AndroidFlightsSearchResultsLoadingQuery.PaginationInfo) CollectionsKt.m123361v0(listM206259a)) == null || (paginationFragment = paginationInfo.getPaginationFragment()) == null) ? null : toPagination(paginationFragment);
        if (data != null && (flightsSearch = data.getFlightsSearch()) != null && (listingResult = flightsSearch.getListingResult()) != null && (onFlightsLoadingListingResult = listingResult.getOnFlightsLoadingListingResult()) != null && (listM206264b = onFlightsLoadingListingResult.m206264b()) != null) {
            List<AndroidFlightsSearchResultsLoadingQuery.PaginationConfig> list = listM206264b;
            arrayList = new ArrayList(C41064g.m123540y(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(toPaginationConfig((AndroidFlightsSearchResultsLoadingQuery.PaginationConfig) it.next()));
            }
        }
        return new FlightSearchLoadingResult(pagination, arrayList, false, 4, null);
    }

    @NotNull
    public static final Pagination toPagination(@NotNull PaginationFragment paginationFragment) {
        Intrinsics.checkNotNullParameter(paginationFragment, "<this>");
        return new Pagination(paginationFragment.getSize(), paginationFragment.getStartingIndex());
    }

    @NotNull
    public static final PaginationConfig toPaginationConfig(@NotNull AndroidFlightsSearchResultsLoadingQuery.PaginationConfig paginationConfig) {
        Intrinsics.checkNotNullParameter(paginationConfig, "<this>");
        return new PaginationConfig(paginationConfig.getFaresSeparationType(), new Pagination(paginationConfig.getPagination().getPaginationFragment().getSize(), paginationConfig.getPagination().getPaginationFragment().getStartingIndex()));
    }
}
