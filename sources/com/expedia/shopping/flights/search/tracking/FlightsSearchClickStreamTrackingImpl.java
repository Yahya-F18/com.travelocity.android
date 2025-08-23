package com.expedia.shopping.flights.search.tracking;

import com.expedia.flights.shared.FlightsConstants;
import com.p063eg.clickstream.Tracker;
import id1.Event;
import id1.Experience;
import id1.Typeahead;
import id1.TypeaheadFocused;
import jd1.Destination;
import jd1.TypeaheadSuggestionSelected;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightsSearchClickStreamTracking.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0016J\u0010\u0010\u000b\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\f"}, m122960d2 = {"Lcom/expedia/shopping/flights/search/tracking/FlightsSearchClickStreamTrackingImpl;", "Lcom/expedia/shopping/flights/search/tracking/FlightsSearchClickStreamTracking;", "clickStreamTracker", "Lcom/eg/clickstream/Tracker;", "<init>", "(Lcom/eg/clickstream/Tracker;)V", "trackFlightSearchFormInteractionTypeahead", "", "field", "", "dest", "trackFlightSearchFormFocusedTypeahead", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class FlightsSearchClickStreamTrackingImpl implements FlightsSearchClickStreamTracking {
    public static final int $stable = 8;

    @NotNull
    private Tracker clickStreamTracker;

    public FlightsSearchClickStreamTrackingImpl(@NotNull Tracker clickStreamTracker) {
        Intrinsics.checkNotNullParameter(clickStreamTracker, "clickStreamTracker");
        this.clickStreamTracker = clickStreamTracker;
    }

    @Override // com.expedia.shopping.flights.search.tracking.FlightsSearchClickStreamTracking
    public void trackFlightSearchFormFocusedTypeahead(@NotNull String field) {
        Intrinsics.checkNotNullParameter(field, "field");
        Tracker.DefaultImpls.track$default(this.clickStreamTracker, new TypeaheadFocused(new Event(null, null, null, null, null, 31, null), new Experience(FlightsConstants.FLIGHTS_SEARCH), null, new Typeahead(field)), null, 2, null);
    }

    @Override // com.expedia.shopping.flights.search.tracking.FlightsSearchClickStreamTracking
    public void trackFlightSearchFormInteractionTypeahead(@NotNull String field, @NotNull String dest) {
        Intrinsics.checkNotNullParameter(field, "field");
        Intrinsics.checkNotNullParameter(dest, "dest");
        jd1.Event event = new jd1.Event(null, null, null, null, null, 31, null);
        jd1.Experience experience = new jd1.Experience(FlightsConstants.FLIGHTS_SEARCH);
        jd1.Typeahead typeahead = new jd1.Typeahead(field);
        Tracker.DefaultImpls.track$default(this.clickStreamTracker, new TypeaheadSuggestionSelected(event, experience, new Destination(dest), typeahead), null, 2, null);
    }
}
