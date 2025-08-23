package com.expedia.flights.shared;

import com.expedia.bookings.data.flights.FlightSearchParams;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: ToolbarDataProvider.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J0\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\n\u0010\u0006\u001a\u00060\u0007j\u0002`\b2\b\u0010\t\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u000b\u001a\u00020\fH&¨\u0006\r"}, m122960d2 = {"Lcom/expedia/flights/shared/ToolbarDataProvider;", "", "getToolbarData", "Lcom/expedia/flights/shared/ToolbarData;", "screen", "Lcom/expedia/flights/shared/ScreenType;", FlightsConstants.LEG_NUMBER, "", "Lcom/expedia/flights/results/LegNumber;", "searchParams", "Lcom/expedia/bookings/data/flights/FlightSearchParams;", "isFlightsStandalone", "", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface ToolbarDataProvider {

    /* compiled from: ToolbarDataProvider.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ ToolbarData getToolbarData$default(ToolbarDataProvider toolbarDataProvider, ScreenType screenType, int i14, FlightSearchParams flightSearchParams, boolean z14, int i15, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getToolbarData");
            }
            if ((i15 & 8) != 0) {
                z14 = false;
            }
            return toolbarDataProvider.getToolbarData(screenType, i14, flightSearchParams, z14);
        }
    }

    @NotNull
    ToolbarData getToolbarData(@NotNull ScreenType screen, int legNumber, FlightSearchParams searchParams, boolean isFlightsStandalone);
}
