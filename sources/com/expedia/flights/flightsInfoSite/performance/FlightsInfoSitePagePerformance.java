package com.expedia.flights.flightsInfoSite.performance;

import c32.EnumC7468c;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightsInfoSitePagePerformance.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J+\u0010\u000b\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\n\u001a\u0004\u0018\u00010\tH&¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0002H&¢\u0006\u0004\b\r\u0010\u0004¨\u0006\u000e"}, m122960d2 = {"Lcom/expedia/flights/flightsInfoSite/performance/FlightsInfoSitePagePerformance;", "", "", "onScreenViewInit", "()V", "Lc32/c;", "flightsComponentsKey", "", "tripType", "", "supplyOverhead", "onScreenViewLoaded", "(Lc32/c;Ljava/lang/String;Ljava/lang/Long;)V", "onScreenViewCleared", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface FlightsInfoSitePagePerformance {
    void onScreenViewCleared();

    void onScreenViewInit();

    void onScreenViewLoaded(@NotNull EnumC7468c flightsComponentsKey, String tripType, Long supplyOverhead);
}
