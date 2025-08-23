package com.expedia.bookings.sdui.triplist;

import com.expedia.bookings.androidcommon.navigation.TripsAction;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsObserverEvent.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/sdui/triplist/TripsObserverEvent;", "", "isObserveEvent", "", "action", "Lcom/expedia/bookings/androidcommon/navigation/TripsAction;", "emit", "", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface TripsObserverEvent {
    void emit(@NotNull TripsAction action);

    boolean isObserveEvent(@NotNull TripsAction action);
}
