package com.expedia.bookings.androidcommon.navigation;

import androidx.view.AbstractC4088e0;
import com.expedia.bookings.androidcommon.utils.Event;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsNavigationEventProducer.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b\u000b\u0010\fR \u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u000e0\r8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/navigation/TripsNavigationEventProducer;", "", "", "tripId", "", "launchTripOverview", "(Ljava/lang/String;)V", "launchTripList", "()V", "Lcom/expedia/bookings/androidcommon/navigation/TripsAction;", "action", "navigate", "(Lcom/expedia/bookings/androidcommon/navigation/TripsAction;)V", "Landroidx/lifecycle/e0;", "Lcom/expedia/bookings/androidcommon/utils/Event;", "getNavigateToTrips", "()Landroidx/lifecycle/e0;", "navigateToTrips", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface TripsNavigationEventProducer {
    @NotNull
    AbstractC4088e0<Event<TripsAction>> getNavigateToTrips();

    void launchTripList();

    void launchTripOverview(@NotNull String tripId);

    void navigate(@NotNull TripsAction action);
}
