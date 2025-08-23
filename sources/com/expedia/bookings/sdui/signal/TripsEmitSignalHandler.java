package com.expedia.bookings.sdui.signal;

import com.expedia.bookings.data.sdui.trips.SDUITripsEmitSignal;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsEmitSignalHandler.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\bæ\u0080\u0001\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H&¨\u0006\u0007"}, m122960d2 = {"Lcom/expedia/bookings/sdui/signal/TripsEmitSignalHandler;", "", "emit", "", "emitSignals", "", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsEmitSignal;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface TripsEmitSignalHandler {
    void emit(@NotNull List<SDUITripsEmitSignal> emitSignals);
}
