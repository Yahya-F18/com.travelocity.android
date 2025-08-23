package com.expedia.flights.results.priceInsights.domain;

import com.expedia.bookings.data.flights.FlightSearchParams;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import md0.ShoppingSearchCriteriaInput;
import org.jetbrains.annotations.NotNull;

/* compiled from: PriceInsightsCardContentRequest.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u001c\b\u0002\u0010\u0007\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005\u0018\u00010\u0004\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ$\u0010\u000e\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011JD\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u001c\b\u0002\u0010\u0007\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005\u0018\u00010\u00042\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001d\u001a\u0004\b\u001e\u0010\rR+\u0010\u0007\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001f\u001a\u0004\b \u0010\u000fR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\t\u0010!\u001a\u0004\b\"\u0010\u0011¨\u0006#"}, m122960d2 = {"Lcom/expedia/flights/results/priceInsights/domain/PriceInsightsCardContentRequest;", "", "Lcom/expedia/bookings/data/flights/FlightSearchParams;", "searchParams", "", "Lkotlin/Pair;", "", "queryParam", "Lmd0/ge3;", "filters", "<init>", "(Lcom/expedia/bookings/data/flights/FlightSearchParams;Ljava/util/List;Lmd0/ge3;)V", "component1", "()Lcom/expedia/bookings/data/flights/FlightSearchParams;", "component2", "()Ljava/util/List;", "component3", "()Lmd0/ge3;", "copy", "(Lcom/expedia/bookings/data/flights/FlightSearchParams;Ljava/util/List;Lmd0/ge3;)Lcom/expedia/flights/results/priceInsights/domain/PriceInsightsCardContentRequest;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/expedia/bookings/data/flights/FlightSearchParams;", "getSearchParams", "Ljava/util/List;", "getQueryParam", "Lmd0/ge3;", "getFilters", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class PriceInsightsCardContentRequest {
    public static final int $stable = 8;
    private final ShoppingSearchCriteriaInput filters;
    private final List<Pair<String, String>> queryParam;

    @NotNull
    private final FlightSearchParams searchParams;

    public PriceInsightsCardContentRequest(@NotNull FlightSearchParams searchParams, List<Pair<String, String>> list, ShoppingSearchCriteriaInput shoppingSearchCriteriaInput) {
        Intrinsics.checkNotNullParameter(searchParams, "searchParams");
        this.searchParams = searchParams;
        this.queryParam = list;
        this.filters = shoppingSearchCriteriaInput;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PriceInsightsCardContentRequest copy$default(PriceInsightsCardContentRequest priceInsightsCardContentRequest, FlightSearchParams flightSearchParams, List list, ShoppingSearchCriteriaInput shoppingSearchCriteriaInput, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            flightSearchParams = priceInsightsCardContentRequest.searchParams;
        }
        if ((i14 & 2) != 0) {
            list = priceInsightsCardContentRequest.queryParam;
        }
        if ((i14 & 4) != 0) {
            shoppingSearchCriteriaInput = priceInsightsCardContentRequest.filters;
        }
        return priceInsightsCardContentRequest.copy(flightSearchParams, list, shoppingSearchCriteriaInput);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final FlightSearchParams getSearchParams() {
        return this.searchParams;
    }

    public final List<Pair<String, String>> component2() {
        return this.queryParam;
    }

    /* renamed from: component3, reason: from getter */
    public final ShoppingSearchCriteriaInput getFilters() {
        return this.filters;
    }

    @NotNull
    public final PriceInsightsCardContentRequest copy(@NotNull FlightSearchParams searchParams, List<Pair<String, String>> queryParam, ShoppingSearchCriteriaInput filters) {
        Intrinsics.checkNotNullParameter(searchParams, "searchParams");
        return new PriceInsightsCardContentRequest(searchParams, queryParam, filters);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PriceInsightsCardContentRequest)) {
            return false;
        }
        PriceInsightsCardContentRequest priceInsightsCardContentRequest = (PriceInsightsCardContentRequest) other;
        return Intrinsics.m123810e(this.searchParams, priceInsightsCardContentRequest.searchParams) && Intrinsics.m123810e(this.queryParam, priceInsightsCardContentRequest.queryParam) && Intrinsics.m123810e(this.filters, priceInsightsCardContentRequest.filters);
    }

    public final ShoppingSearchCriteriaInput getFilters() {
        return this.filters;
    }

    public final List<Pair<String, String>> getQueryParam() {
        return this.queryParam;
    }

    @NotNull
    public final FlightSearchParams getSearchParams() {
        return this.searchParams;
    }

    public int hashCode() {
        int iHashCode = this.searchParams.hashCode() * 31;
        List<Pair<String, String>> list = this.queryParam;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        ShoppingSearchCriteriaInput shoppingSearchCriteriaInput = this.filters;
        return iHashCode2 + (shoppingSearchCriteriaInput != null ? shoppingSearchCriteriaInput.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PriceInsightsCardContentRequest(searchParams=" + this.searchParams + ", queryParam=" + this.queryParam + ", filters=" + this.filters + ")";
    }

    public /* synthetic */ PriceInsightsCardContentRequest(FlightSearchParams flightSearchParams, List list, ShoppingSearchCriteriaInput shoppingSearchCriteriaInput, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(flightSearchParams, (i14 & 2) != 0 ? null : list, (i14 & 4) != 0 ? null : shoppingSearchCriteriaInput);
    }
}
