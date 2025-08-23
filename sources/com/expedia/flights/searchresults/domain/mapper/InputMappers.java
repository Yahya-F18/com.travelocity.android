package com.expedia.flights.searchresults.domain.mapper;

import com.expedia.flights.searchresults.domain.FlightSearchResultInput;
import i32.FlightsSearchQueryInputs;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: InputMappers.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0011\u0010\u0006\u001a\u00020\u0005*\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/flights/searchresults/domain/mapper/InputMappers;", "", "<init>", "()V", "Lcom/expedia/flights/searchresults/domain/FlightSearchResultInput;", "Li32/d;", "toSearchCriteriaInput", "(Lcom/expedia/flights/searchresults/domain/FlightSearchResultInput;)Li32/d;", "search-results_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class InputMappers {
    public static final int $stable = 0;

    @NotNull
    public static final InputMappers INSTANCE = new InputMappers();

    private InputMappers() {
    }

    @NotNull
    public final FlightsSearchQueryInputs toSearchCriteriaInput(@NotNull FlightSearchResultInput flightSearchResultInput) {
        Intrinsics.checkNotNullParameter(flightSearchResultInput, "<this>");
        return new FlightsSearchQueryInputs(flightSearchResultInput.getLegNumber(), flightSearchResultInput.getTestCount());
    }
}
