package com.expedia.flights.results.tracking;

import com.expedia.flights.shared.FlightsConstants;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightsResultsTrackingProvider.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0014\u0010\u0002\u001a\u00020\u00032\n\u0010\u0004\u001a\u00060\u0005j\u0002`\u0006H&¨\u0006\u0007"}, m122960d2 = {"Lcom/expedia/flights/results/tracking/FlightsResultsTrackingProvider;", "", "provide", "Lcom/expedia/flights/results/tracking/FlightsResultsTracking;", FlightsConstants.LEG_NUMBER, "", "Lcom/expedia/flights/results/LegNumber;", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface FlightsResultsTrackingProvider {
    @NotNull
    FlightsResultsTracking provide(int legNumber);
}
