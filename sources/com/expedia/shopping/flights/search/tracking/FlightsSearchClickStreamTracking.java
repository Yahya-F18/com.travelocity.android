package com.expedia.shopping.flights.search.tracking;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightsSearchClickStreamTracking.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H&J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\b"}, m122960d2 = {"Lcom/expedia/shopping/flights/search/tracking/FlightsSearchClickStreamTracking;", "", "trackFlightSearchFormInteractionTypeahead", "", "field", "", "dest", "trackFlightSearchFormFocusedTypeahead", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public interface FlightsSearchClickStreamTracking {
    void trackFlightSearchFormFocusedTypeahead(@NotNull String field);

    void trackFlightSearchFormInteractionTypeahead(@NotNull String field, @NotNull String dest);
}
