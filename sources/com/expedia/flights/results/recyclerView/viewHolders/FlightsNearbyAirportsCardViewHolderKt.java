package com.expedia.flights.results.recyclerView.viewHolders;

import com.expedia.bookings.data.SuggestionBuilder;
import com.expedia.bookings.data.SuggestionV4;
import k62.NearbyAirportsSheetData;
import ke.ClientSideAnalytics;
import ke.UisPrimeClientSideAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.vr0;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightsNearbyAirportsCardViewHolder.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0006\u001a\u00020\u0005*\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"", "Lcom/expedia/bookings/data/SuggestionV4;", "toAirportSuggestion", "(Ljava/lang/String;)Lcom/expedia/bookings/data/SuggestionV4;", "Lk62/b;", "Lke/l;", "toClientSideAnalytics", "(Lk62/b;)Lke/l;", "flights_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class FlightsNearbyAirportsCardViewHolderKt {
    @NotNull
    public static final SuggestionV4 toAirportSuggestion(String str) {
        return new SuggestionBuilder().gaiaId("").displayName(str).fullName(str).shortName(str).lastSearchName(str).airportCode(str).build();
    }

    @NotNull
    public static final ClientSideAnalytics toClientSideAnalytics(@NotNull NearbyAirportsSheetData nearbyAirportsSheetData) {
        Intrinsics.checkNotNullParameter(nearbyAirportsSheetData, "<this>");
        UisPrimeClientSideAnalytics uisPrimeClientSideAnalytics = nearbyAirportsSheetData.getAirportSelectionSheet().getSheet().getEgdsSheet().getCloseAnalytics().getUisPrimeClientSideAnalytics();
        return new ClientSideAnalytics(uisPrimeClientSideAnalytics.getLinkName(), uisPrimeClientSideAnalytics.getReferrerId(), vr0.f205000g);
    }
}
