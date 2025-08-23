package com.expedia.flights.flightsInfoSite.data;

import com.expedia.flights.shared.ToolbarData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.mc1;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightsInfoSiteToolbarData.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002¨\u0006\u0003"}, m122960d2 = {"toFlightsInfoSiteToolbarData", "Lcom/expedia/flights/flightsInfoSite/data/FlightsInfoSiteToolbarData;", "Lcom/expedia/flights/shared/ToolbarData;", "flights_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class FlightsInfoSiteToolbarDataKt {
    @NotNull
    public static final FlightsInfoSiteToolbarData toFlightsInfoSiteToolbarData(@NotNull ToolbarData toolbarData) {
        Intrinsics.checkNotNullParameter(toolbarData, "<this>");
        return new FlightsInfoSiteToolbarData(toolbarData.getTitle(), toolbarData.getSubtitle(), mc1.f195658i);
    }
}
