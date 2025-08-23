package com.expedia.flights.fdo.domain;

import com.expedia.flights.network.search.builder.SearchQueryParamsBuilder;
import com.expedia.flights.results.Pagination;
import com.expedia.flights.search.params.FlightSearchQueryParams;
import com.expedia.flights.shared.FlightsConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import md0.FlightsSearchContextInput;
import md0.ShoppingContextInput;
import md0.ShoppingSearchCriteriaInput;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightsDetailSearchParams.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0087\b\u0018\u00002\u00020\u0001BI\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\fHÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ^\u0010 \u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\r\u001a\u00020\f2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÆ\u0001¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\"\u0010\u0013J\u0010\u0010$\u001a\u00020#HÖ\u0001¢\u0006\u0004\b$\u0010%J\u001a\u0010(\u001a\u00020'2\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b(\u0010)R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010*\u001a\u0004\b+\u0010\u0013R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010,\u001a\u0004\b-\u0010\u0015R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010.\u001a\u0004\b/\u0010\u0017R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\t\u00100\u001a\u0004\b1\u0010\u0019R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u000b\u00102\u001a\u0004\b3\u0010\u001bR\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u00104\u001a\u0004\b5\u0010\u001dR\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u00106\u001a\u0004\b7\u0010\u001f¨\u00068"}, m122960d2 = {"Lcom/expedia/flights/fdo/domain/FlightsDetailSearchParams;", "", "", "journeyIdentifier", "Lcom/expedia/flights/search/params/FlightSearchQueryParams;", "flightSearchQueryParams", "Lcom/expedia/flights/network/search/builder/SearchQueryParamsBuilder;", "searchQueryParamsBuilder", "Lcom/expedia/flights/results/Pagination;", "detailConfig", "Lmd0/db3;", FlightsConstants.SHOPPING_CONTEXT, "Lmd0/o91;", "flightsSearchContextInput", "Lmd0/ge3;", "shoppingSearchCriteriaInput", "<init>", "(Ljava/lang/String;Lcom/expedia/flights/search/params/FlightSearchQueryParams;Lcom/expedia/flights/network/search/builder/SearchQueryParamsBuilder;Lcom/expedia/flights/results/Pagination;Lmd0/db3;Lmd0/o91;Lmd0/ge3;)V", "component1", "()Ljava/lang/String;", "component2", "()Lcom/expedia/flights/search/params/FlightSearchQueryParams;", "component3", "()Lcom/expedia/flights/network/search/builder/SearchQueryParamsBuilder;", "component4", "()Lcom/expedia/flights/results/Pagination;", "component5", "()Lmd0/db3;", "component6", "()Lmd0/o91;", "component7", "()Lmd0/ge3;", "copy", "(Ljava/lang/String;Lcom/expedia/flights/search/params/FlightSearchQueryParams;Lcom/expedia/flights/network/search/builder/SearchQueryParamsBuilder;Lcom/expedia/flights/results/Pagination;Lmd0/db3;Lmd0/o91;Lmd0/ge3;)Lcom/expedia/flights/fdo/domain/FlightsDetailSearchParams;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getJourneyIdentifier", "Lcom/expedia/flights/search/params/FlightSearchQueryParams;", "getFlightSearchQueryParams", "Lcom/expedia/flights/network/search/builder/SearchQueryParamsBuilder;", "getSearchQueryParamsBuilder", "Lcom/expedia/flights/results/Pagination;", "getDetailConfig", "Lmd0/db3;", "getShoppingContext", "Lmd0/o91;", "getFlightsSearchContextInput", "Lmd0/ge3;", "getShoppingSearchCriteriaInput", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class FlightsDetailSearchParams {
    public static final int $stable = 8;
    private final Pagination detailConfig;

    @NotNull
    private final FlightSearchQueryParams flightSearchQueryParams;

    @NotNull
    private final FlightsSearchContextInput flightsSearchContextInput;
    private final String journeyIdentifier;

    @NotNull
    private final SearchQueryParamsBuilder searchQueryParamsBuilder;
    private final ShoppingContextInput shoppingContext;
    private final ShoppingSearchCriteriaInput shoppingSearchCriteriaInput;

    public FlightsDetailSearchParams(String str, @NotNull FlightSearchQueryParams flightSearchQueryParams, @NotNull SearchQueryParamsBuilder searchQueryParamsBuilder, Pagination pagination, ShoppingContextInput shoppingContextInput, @NotNull FlightsSearchContextInput flightsSearchContextInput, ShoppingSearchCriteriaInput shoppingSearchCriteriaInput) {
        Intrinsics.checkNotNullParameter(flightSearchQueryParams, "flightSearchQueryParams");
        Intrinsics.checkNotNullParameter(searchQueryParamsBuilder, "searchQueryParamsBuilder");
        Intrinsics.checkNotNullParameter(flightsSearchContextInput, "flightsSearchContextInput");
        this.journeyIdentifier = str;
        this.flightSearchQueryParams = flightSearchQueryParams;
        this.searchQueryParamsBuilder = searchQueryParamsBuilder;
        this.detailConfig = pagination;
        this.shoppingContext = shoppingContextInput;
        this.flightsSearchContextInput = flightsSearchContextInput;
        this.shoppingSearchCriteriaInput = shoppingSearchCriteriaInput;
    }

    public static /* synthetic */ FlightsDetailSearchParams copy$default(FlightsDetailSearchParams flightsDetailSearchParams, String str, FlightSearchQueryParams flightSearchQueryParams, SearchQueryParamsBuilder searchQueryParamsBuilder, Pagination pagination, ShoppingContextInput shoppingContextInput, FlightsSearchContextInput flightsSearchContextInput, ShoppingSearchCriteriaInput shoppingSearchCriteriaInput, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = flightsDetailSearchParams.journeyIdentifier;
        }
        if ((i14 & 2) != 0) {
            flightSearchQueryParams = flightsDetailSearchParams.flightSearchQueryParams;
        }
        if ((i14 & 4) != 0) {
            searchQueryParamsBuilder = flightsDetailSearchParams.searchQueryParamsBuilder;
        }
        if ((i14 & 8) != 0) {
            pagination = flightsDetailSearchParams.detailConfig;
        }
        if ((i14 & 16) != 0) {
            shoppingContextInput = flightsDetailSearchParams.shoppingContext;
        }
        if ((i14 & 32) != 0) {
            flightsSearchContextInput = flightsDetailSearchParams.flightsSearchContextInput;
        }
        if ((i14 & 64) != 0) {
            shoppingSearchCriteriaInput = flightsDetailSearchParams.shoppingSearchCriteriaInput;
        }
        FlightsSearchContextInput flightsSearchContextInput2 = flightsSearchContextInput;
        ShoppingSearchCriteriaInput shoppingSearchCriteriaInput2 = shoppingSearchCriteriaInput;
        ShoppingContextInput shoppingContextInput2 = shoppingContextInput;
        SearchQueryParamsBuilder searchQueryParamsBuilder2 = searchQueryParamsBuilder;
        return flightsDetailSearchParams.copy(str, flightSearchQueryParams, searchQueryParamsBuilder2, pagination, shoppingContextInput2, flightsSearchContextInput2, shoppingSearchCriteriaInput2);
    }

    /* renamed from: component1, reason: from getter */
    public final String getJourneyIdentifier() {
        return this.journeyIdentifier;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final FlightSearchQueryParams getFlightSearchQueryParams() {
        return this.flightSearchQueryParams;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final SearchQueryParamsBuilder getSearchQueryParamsBuilder() {
        return this.searchQueryParamsBuilder;
    }

    /* renamed from: component4, reason: from getter */
    public final Pagination getDetailConfig() {
        return this.detailConfig;
    }

    /* renamed from: component5, reason: from getter */
    public final ShoppingContextInput getShoppingContext() {
        return this.shoppingContext;
    }

    @NotNull
    /* renamed from: component6, reason: from getter */
    public final FlightsSearchContextInput getFlightsSearchContextInput() {
        return this.flightsSearchContextInput;
    }

    /* renamed from: component7, reason: from getter */
    public final ShoppingSearchCriteriaInput getShoppingSearchCriteriaInput() {
        return this.shoppingSearchCriteriaInput;
    }

    @NotNull
    public final FlightsDetailSearchParams copy(String journeyIdentifier, @NotNull FlightSearchQueryParams flightSearchQueryParams, @NotNull SearchQueryParamsBuilder searchQueryParamsBuilder, Pagination detailConfig, ShoppingContextInput shoppingContext, @NotNull FlightsSearchContextInput flightsSearchContextInput, ShoppingSearchCriteriaInput shoppingSearchCriteriaInput) {
        Intrinsics.checkNotNullParameter(flightSearchQueryParams, "flightSearchQueryParams");
        Intrinsics.checkNotNullParameter(searchQueryParamsBuilder, "searchQueryParamsBuilder");
        Intrinsics.checkNotNullParameter(flightsSearchContextInput, "flightsSearchContextInput");
        return new FlightsDetailSearchParams(journeyIdentifier, flightSearchQueryParams, searchQueryParamsBuilder, detailConfig, shoppingContext, flightsSearchContextInput, shoppingSearchCriteriaInput);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightsDetailSearchParams)) {
            return false;
        }
        FlightsDetailSearchParams flightsDetailSearchParams = (FlightsDetailSearchParams) other;
        return Intrinsics.m123810e(this.journeyIdentifier, flightsDetailSearchParams.journeyIdentifier) && Intrinsics.m123810e(this.flightSearchQueryParams, flightsDetailSearchParams.flightSearchQueryParams) && Intrinsics.m123810e(this.searchQueryParamsBuilder, flightsDetailSearchParams.searchQueryParamsBuilder) && Intrinsics.m123810e(this.detailConfig, flightsDetailSearchParams.detailConfig) && Intrinsics.m123810e(this.shoppingContext, flightsDetailSearchParams.shoppingContext) && Intrinsics.m123810e(this.flightsSearchContextInput, flightsDetailSearchParams.flightsSearchContextInput) && Intrinsics.m123810e(this.shoppingSearchCriteriaInput, flightsDetailSearchParams.shoppingSearchCriteriaInput);
    }

    public final Pagination getDetailConfig() {
        return this.detailConfig;
    }

    @NotNull
    public final FlightSearchQueryParams getFlightSearchQueryParams() {
        return this.flightSearchQueryParams;
    }

    @NotNull
    public final FlightsSearchContextInput getFlightsSearchContextInput() {
        return this.flightsSearchContextInput;
    }

    public final String getJourneyIdentifier() {
        return this.journeyIdentifier;
    }

    @NotNull
    public final SearchQueryParamsBuilder getSearchQueryParamsBuilder() {
        return this.searchQueryParamsBuilder;
    }

    public final ShoppingContextInput getShoppingContext() {
        return this.shoppingContext;
    }

    public final ShoppingSearchCriteriaInput getShoppingSearchCriteriaInput() {
        return this.shoppingSearchCriteriaInput;
    }

    public int hashCode() {
        String str = this.journeyIdentifier;
        int iHashCode = (((((str == null ? 0 : str.hashCode()) * 31) + this.flightSearchQueryParams.hashCode()) * 31) + this.searchQueryParamsBuilder.hashCode()) * 31;
        Pagination pagination = this.detailConfig;
        int iHashCode2 = (iHashCode + (pagination == null ? 0 : pagination.hashCode())) * 31;
        ShoppingContextInput shoppingContextInput = this.shoppingContext;
        int iHashCode3 = (((iHashCode2 + (shoppingContextInput == null ? 0 : shoppingContextInput.hashCode())) * 31) + this.flightsSearchContextInput.hashCode()) * 31;
        ShoppingSearchCriteriaInput shoppingSearchCriteriaInput = this.shoppingSearchCriteriaInput;
        return iHashCode3 + (shoppingSearchCriteriaInput != null ? shoppingSearchCriteriaInput.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "FlightsDetailSearchParams(journeyIdentifier=" + this.journeyIdentifier + ", flightSearchQueryParams=" + this.flightSearchQueryParams + ", searchQueryParamsBuilder=" + this.searchQueryParamsBuilder + ", detailConfig=" + this.detailConfig + ", shoppingContext=" + this.shoppingContext + ", flightsSearchContextInput=" + this.flightsSearchContextInput + ", shoppingSearchCriteriaInput=" + this.shoppingSearchCriteriaInput + ")";
    }

    public /* synthetic */ FlightsDetailSearchParams(String str, FlightSearchQueryParams flightSearchQueryParams, SearchQueryParamsBuilder searchQueryParamsBuilder, Pagination pagination, ShoppingContextInput shoppingContextInput, FlightsSearchContextInput flightsSearchContextInput, ShoppingSearchCriteriaInput shoppingSearchCriteriaInput, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : str, flightSearchQueryParams, searchQueryParamsBuilder, pagination, shoppingContextInput, flightsSearchContextInput, shoppingSearchCriteriaInput);
    }
}
