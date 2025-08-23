package com.expedia.bookings.sdui.signal;

import com.expedia.bookings.data.sdui.trips.SDUITripsSignal;
import kotlin.Metadata;
import kotlin.Signal;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsSignalsRegistry.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/sdui/signal/TripsSignalsRegistry;", "", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsSignal;", "signal", "Lc53/x;", "add", "(Lcom/expedia/bookings/data/sdui/trips/SDUITripsSignal;)Lc53/x;", "get", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface TripsSignalsRegistry {
    @NotNull
    Signal add(@NotNull SDUITripsSignal signal);

    Signal get(@NotNull SDUITripsSignal signal);
}
