package com.expedia.flights.flightsInfoSite.data;

import com.expedia.cars.utils.Navigation;
import com.expedia.flights.search.params.FlightSearchParams;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightsInfoSiteQueryInput.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/flights/flightsInfoSite/data/FlightsMetaDeeplinkQueryInputs;", "", "journeyContinuationId", "", Navigation.CAR_SEARCH_PARAMS, "Lcom/expedia/flights/search/params/FlightSearchParams;", "<init>", "(Ljava/lang/String;Lcom/expedia/flights/search/params/FlightSearchParams;)V", "getJourneyContinuationId", "()Ljava/lang/String;", "getParams", "()Lcom/expedia/flights/search/params/FlightSearchParams;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class FlightsMetaDeeplinkQueryInputs {
    public static final int $stable = 8;

    @NotNull
    private final String journeyContinuationId;

    @NotNull
    private final FlightSearchParams params;

    public FlightsMetaDeeplinkQueryInputs(@NotNull String journeyContinuationId, @NotNull FlightSearchParams params) {
        Intrinsics.checkNotNullParameter(journeyContinuationId, "journeyContinuationId");
        Intrinsics.checkNotNullParameter(params, "params");
        this.journeyContinuationId = journeyContinuationId;
        this.params = params;
    }

    public static /* synthetic */ FlightsMetaDeeplinkQueryInputs copy$default(FlightsMetaDeeplinkQueryInputs flightsMetaDeeplinkQueryInputs, String str, FlightSearchParams flightSearchParams, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = flightsMetaDeeplinkQueryInputs.journeyContinuationId;
        }
        if ((i14 & 2) != 0) {
            flightSearchParams = flightsMetaDeeplinkQueryInputs.params;
        }
        return flightsMetaDeeplinkQueryInputs.copy(str, flightSearchParams);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getJourneyContinuationId() {
        return this.journeyContinuationId;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final FlightSearchParams getParams() {
        return this.params;
    }

    @NotNull
    public final FlightsMetaDeeplinkQueryInputs copy(@NotNull String journeyContinuationId, @NotNull FlightSearchParams params) {
        Intrinsics.checkNotNullParameter(journeyContinuationId, "journeyContinuationId");
        Intrinsics.checkNotNullParameter(params, "params");
        return new FlightsMetaDeeplinkQueryInputs(journeyContinuationId, params);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightsMetaDeeplinkQueryInputs)) {
            return false;
        }
        FlightsMetaDeeplinkQueryInputs flightsMetaDeeplinkQueryInputs = (FlightsMetaDeeplinkQueryInputs) other;
        return Intrinsics.m123810e(this.journeyContinuationId, flightsMetaDeeplinkQueryInputs.journeyContinuationId) && Intrinsics.m123810e(this.params, flightsMetaDeeplinkQueryInputs.params);
    }

    @NotNull
    public final String getJourneyContinuationId() {
        return this.journeyContinuationId;
    }

    @NotNull
    public final FlightSearchParams getParams() {
        return this.params;
    }

    public int hashCode() {
        return (this.journeyContinuationId.hashCode() * 31) + this.params.hashCode();
    }

    @NotNull
    public String toString() {
        return "FlightsMetaDeeplinkQueryInputs(journeyContinuationId=" + this.journeyContinuationId + ", params=" + this.params + ")";
    }
}
