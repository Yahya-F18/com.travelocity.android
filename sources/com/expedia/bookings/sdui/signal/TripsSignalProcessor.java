package com.expedia.bookings.sdui.signal;

import j23.AbstractC36062d;
import java.util.List;
import kotlin.Metadata;
import kotlin.SignalEvent;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsSignalProcessor.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J3\u0010\u0007\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0010\u0010\u0006\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u0004H&¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lcom/expedia/bookings/sdui/signal/TripsSignalProcessor;", "", "Lc53/y;", "signalEvent", "", "Lj23/d;", "items", "process", "(Lc53/y;Ljava/util/List;)Ljava/util/List;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface TripsSignalProcessor {
    @NotNull
    List<AbstractC36062d<?>> process(@NotNull SignalEvent signalEvent, @NotNull List<? extends AbstractC36062d<?>> items);
}
