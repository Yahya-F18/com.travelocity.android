package com.expedia.shopping.flights.mapper;

import com.expedia.legacy.data.FlightResultsMapper;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightMapper.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0017\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/shopping/flights/mapper/FlightMapper;", "", "flightResultsMapper", "Lcom/expedia/legacy/data/FlightResultsMapper;", "<init>", "(Lcom/expedia/legacy/data/FlightResultsMapper;)V", "getFlightResultsMapper", "()Lcom/expedia/legacy/data/FlightResultsMapper;", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public class FlightMapper {
    public static final int $stable = 8;

    @NotNull
    private final FlightResultsMapper flightResultsMapper;

    public FlightMapper(@NotNull FlightResultsMapper flightResultsMapper) {
        Intrinsics.checkNotNullParameter(flightResultsMapper, "flightResultsMapper");
        this.flightResultsMapper = flightResultsMapper;
    }

    @NotNull
    public final FlightResultsMapper getFlightResultsMapper() {
        return this.flightResultsMapper;
    }
}
