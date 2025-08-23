package com.expedia.flights.error.tracking;

import com.expedia.flights.shared.Screen;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightsErrorTracking.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0014\u0010\u0006\u001a\u00020\u00032\n\u0010\u0007\u001a\u00060\bj\u0002`\tH&¨\u0006\n"}, m122960d2 = {"Lcom/expedia/flights/error/tracking/FlightsErrorTracking;", "", "trackErrorButtonClick", "", "screen", "Lcom/expedia/flights/shared/Screen;", "updateLegNumber", "value", "", "Lcom/expedia/flights/results/LegNumber;", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface FlightsErrorTracking {
    void trackErrorButtonClick(@NotNull Screen screen);

    void updateLegNumber(int value);
}
