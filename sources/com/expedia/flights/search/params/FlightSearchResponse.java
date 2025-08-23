package com.expedia.flights.search.params;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.Error;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightsSearchResultsData.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\u0010\b\u0087\b\u0018\u00002\u00020\u0001BA\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n¢\u0006\u0004\b\r\u0010\u000eJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0018\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nHÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018JN\u0010\u0019\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nHÆ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u001b\u0010\u0014J\u0010\u0010\u001d\u001a\u00020\u001cHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u001a\u0010 \u001a\u00020\b2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b \u0010!R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\"\u001a\u0004\b#\u0010\u0010R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010$\u001a\u0004\b%\u0010\u0012R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010&\u001a\u0004\b'\u0010\u0014R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010(\u001a\u0004\b)\u0010\u0016R\u001f\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\f\u0010*\u001a\u0004\b+\u0010\u0018¨\u0006,"}, m122960d2 = {"Lcom/expedia/flights/search/params/FlightSearchResponse;", "", "Lcom/expedia/flights/search/params/FlightsSearch;", "data", "Lcom/expedia/flights/search/params/FlightSearchMetrics;", "metrics", "", "paginationConfigHash", "", "loadingCallCacheHit", "", "Lma/h0;", "errors", "<init>", "(Lcom/expedia/flights/search/params/FlightsSearch;Lcom/expedia/flights/search/params/FlightSearchMetrics;Ljava/lang/String;ZLjava/util/List;)V", "component1", "()Lcom/expedia/flights/search/params/FlightsSearch;", "component2", "()Lcom/expedia/flights/search/params/FlightSearchMetrics;", "component3", "()Ljava/lang/String;", "component4", "()Z", "component5", "()Ljava/util/List;", "copy", "(Lcom/expedia/flights/search/params/FlightsSearch;Lcom/expedia/flights/search/params/FlightSearchMetrics;Ljava/lang/String;ZLjava/util/List;)Lcom/expedia/flights/search/params/FlightSearchResponse;", "toString", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Lcom/expedia/flights/search/params/FlightsSearch;", "getData", "Lcom/expedia/flights/search/params/FlightSearchMetrics;", "getMetrics", "Ljava/lang/String;", "getPaginationConfigHash", "Z", "getLoadingCallCacheHit", "Ljava/util/List;", "getErrors", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class FlightSearchResponse {
    public static final int $stable = 8;
    private final FlightsSearch data;
    private final List<Error> errors;
    private final boolean loadingCallCacheHit;

    @NotNull
    private final FlightSearchMetrics metrics;
    private final String paginationConfigHash;

    public FlightSearchResponse(FlightsSearch flightsSearch, @NotNull FlightSearchMetrics metrics, String str, boolean z14, List<Error> list) {
        Intrinsics.checkNotNullParameter(metrics, "metrics");
        this.data = flightsSearch;
        this.metrics = metrics;
        this.paginationConfigHash = str;
        this.loadingCallCacheHit = z14;
        this.errors = list;
    }

    public static /* synthetic */ FlightSearchResponse copy$default(FlightSearchResponse flightSearchResponse, FlightsSearch flightsSearch, FlightSearchMetrics flightSearchMetrics, String str, boolean z14, List list, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            flightsSearch = flightSearchResponse.data;
        }
        if ((i14 & 2) != 0) {
            flightSearchMetrics = flightSearchResponse.metrics;
        }
        if ((i14 & 4) != 0) {
            str = flightSearchResponse.paginationConfigHash;
        }
        if ((i14 & 8) != 0) {
            z14 = flightSearchResponse.loadingCallCacheHit;
        }
        if ((i14 & 16) != 0) {
            list = flightSearchResponse.errors;
        }
        List list2 = list;
        String str2 = str;
        return flightSearchResponse.copy(flightsSearch, flightSearchMetrics, str2, z14, list2);
    }

    /* renamed from: component1, reason: from getter */
    public final FlightsSearch getData() {
        return this.data;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final FlightSearchMetrics getMetrics() {
        return this.metrics;
    }

    /* renamed from: component3, reason: from getter */
    public final String getPaginationConfigHash() {
        return this.paginationConfigHash;
    }

    /* renamed from: component4, reason: from getter */
    public final boolean getLoadingCallCacheHit() {
        return this.loadingCallCacheHit;
    }

    public final List<Error> component5() {
        return this.errors;
    }

    @NotNull
    public final FlightSearchResponse copy(FlightsSearch data, @NotNull FlightSearchMetrics metrics, String paginationConfigHash, boolean loadingCallCacheHit, List<Error> errors) {
        Intrinsics.checkNotNullParameter(metrics, "metrics");
        return new FlightSearchResponse(data, metrics, paginationConfigHash, loadingCallCacheHit, errors);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightSearchResponse)) {
            return false;
        }
        FlightSearchResponse flightSearchResponse = (FlightSearchResponse) other;
        return Intrinsics.m123810e(this.data, flightSearchResponse.data) && Intrinsics.m123810e(this.metrics, flightSearchResponse.metrics) && Intrinsics.m123810e(this.paginationConfigHash, flightSearchResponse.paginationConfigHash) && this.loadingCallCacheHit == flightSearchResponse.loadingCallCacheHit && Intrinsics.m123810e(this.errors, flightSearchResponse.errors);
    }

    public final FlightsSearch getData() {
        return this.data;
    }

    public final List<Error> getErrors() {
        return this.errors;
    }

    public final boolean getLoadingCallCacheHit() {
        return this.loadingCallCacheHit;
    }

    @NotNull
    public final FlightSearchMetrics getMetrics() {
        return this.metrics;
    }

    public final String getPaginationConfigHash() {
        return this.paginationConfigHash;
    }

    public int hashCode() {
        FlightsSearch flightsSearch = this.data;
        int iHashCode = (((flightsSearch == null ? 0 : flightsSearch.hashCode()) * 31) + this.metrics.hashCode()) * 31;
        String str = this.paginationConfigHash;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Boolean.hashCode(this.loadingCallCacheHit)) * 31;
        List<Error> list = this.errors;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "FlightSearchResponse(data=" + this.data + ", metrics=" + this.metrics + ", paginationConfigHash=" + this.paginationConfigHash + ", loadingCallCacheHit=" + this.loadingCallCacheHit + ", errors=" + this.errors + ")";
    }

    public /* synthetic */ FlightSearchResponse(FlightsSearch flightsSearch, FlightSearchMetrics flightSearchMetrics, String str, boolean z14, List list, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(flightsSearch, flightSearchMetrics, (i14 & 4) != 0 ? null : str, (i14 & 8) != 0 ? false : z14, (i14 & 16) != 0 ? null : list);
    }
}
