package com.expedia.bookings.data.sdui.trips;

import com.expedia.bookings.data.sdui.SDUIAnalytics;
import com.expedia.bookings.data.sdui.trips.SDUITripsAction;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import s30.TripsAddToCalendarAction;
import s30.TripsAddToCalendarEventAttributes;

/* compiled from: SDUITripsAddToCalendarActionExtension.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a!\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Ls30/m2;", "Lcom/expedia/bookings/data/sdui/SDUIAnalytics;", "analytics", "", "enabledForOfflineView", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsAction$SDUITripsAddToCalendarAction;", "toSDUITripsAction", "(Ls30/m2;Lcom/expedia/bookings/data/sdui/SDUIAnalytics;Z)Lcom/expedia/bookings/data/sdui/trips/SDUITripsAction$SDUITripsAddToCalendarAction;", "ExpediaBookings_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class SDUITripsAddToCalendarActionExtensionKt {
    @NotNull
    public static final SDUITripsAction.SDUITripsAddToCalendarAction toSDUITripsAction(@NotNull TripsAddToCalendarAction tripsAddToCalendarAction, @NotNull SDUIAnalytics analytics, boolean z14) {
        Intrinsics.checkNotNullParameter(tripsAddToCalendarAction, "<this>");
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        String tripId = tripsAddToCalendarAction.getTripId();
        List<TripsAddToCalendarAction.Entry> listM211795a = tripsAddToCalendarAction.m211795a();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listM211795a, 10));
        Iterator<T> it = listM211795a.iterator();
        while (it.hasNext()) {
            TripsAddToCalendarEventAttributes tripsAddToCalendarEventAttributes = ((TripsAddToCalendarAction.Entry) it.next()).getTripsAddToCalendarEventAttributes();
            arrayList.add(new SDUITripsAddToCalendarEventAttributes(tripsAddToCalendarEventAttributes.getAddress(), tripsAddToCalendarEventAttributes.m212020b(), tripsAddToCalendarEventAttributes.getEndDateTime(), tripsAddToCalendarEventAttributes.getEventTimeZone(), tripsAddToCalendarEventAttributes.getProductId(), tripsAddToCalendarEventAttributes.getStartDateTime(), tripsAddToCalendarEventAttributes.getTitle()));
        }
        return new SDUITripsAction.SDUITripsAddToCalendarAction(analytics, z14, arrayList, tripId);
    }
}
