package com.expedia.flights.results.recyclerView.utils;

import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p415lq.FlightsAnalytics;

/* compiled from: FlightsListingExtensions.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lke/l;", "Llq/q2;", "toFlightsAnalytics", "(Lke/l;)Llq/q2;", "flights_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class FlightsListingExtensionsKt {
    @NotNull
    public static final FlightsAnalytics toFlightsAnalytics(@NotNull ClientSideAnalytics clientSideAnalytics) {
        Intrinsics.checkNotNullParameter(clientSideAnalytics, "<this>");
        return new FlightsAnalytics(clientSideAnalytics.getReferrerId(), clientSideAnalytics.getLinkName());
    }
}
