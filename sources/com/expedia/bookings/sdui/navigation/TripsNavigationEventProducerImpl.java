package com.expedia.bookings.sdui.navigation;

import androidx.view.AbstractC4088e0;
import androidx.view.C4103j0;
import com.expedia.bookings.androidcommon.navigation.TripsAction;
import com.expedia.bookings.androidcommon.navigation.TripsNavigationEventProducer;
import com.expedia.bookings.androidcommon.navigation.TripsViewArgs;
import com.expedia.bookings.androidcommon.utils.Event;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsNavigationEventProducer.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\u0003J\u0017\u0010\f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rR&\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u000f0\u000e8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/bookings/sdui/navigation/TripsNavigationEventProducerImpl;", "Lcom/expedia/bookings/androidcommon/navigation/TripsNavigationEventProducer;", "<init>", "()V", "", "tripId", "", "launchTripOverview", "(Ljava/lang/String;)V", "launchTripList", "Lcom/expedia/bookings/androidcommon/navigation/TripsAction;", "action", "navigate", "(Lcom/expedia/bookings/androidcommon/navigation/TripsAction;)V", "Landroidx/lifecycle/e0;", "Lcom/expedia/bookings/androidcommon/utils/Event;", "navigateToTrips", "Landroidx/lifecycle/e0;", "getNavigateToTrips", "()Landroidx/lifecycle/e0;", "Companion", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class TripsNavigationEventProducerImpl implements TripsNavigationEventProducer {

    @NotNull
    private final AbstractC4088e0<Event<TripsAction>> navigateToTrips = singletonNavigateToTrips;
    public static final int $stable = 8;

    @NotNull
    private static final C4103j0<Event<TripsAction>> singletonNavigateToTrips = new C4103j0<>();

    @Override // com.expedia.bookings.androidcommon.navigation.TripsNavigationEventProducer
    @NotNull
    public AbstractC4088e0<Event<TripsAction>> getNavigateToTrips() {
        return this.navigateToTrips;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.expedia.bookings.androidcommon.navigation.TripsNavigationEventProducer
    public void launchTripList() {
        singletonNavigateToTrips.mo18675p(new Event<>(new TripsAction.DeepLinkAction(new TripsViewArgs.Trips((List) null, false, 3, (DefaultConstructorMarker) (0 == true ? 1 : 0)))));
    }

    @Override // com.expedia.bookings.androidcommon.navigation.TripsNavigationEventProducer
    public void launchTripOverview(@NotNull String tripId) {
        Intrinsics.checkNotNullParameter(tripId, "tripId");
        singletonNavigateToTrips.mo18675p(new Event<>(new TripsAction.DeepLinkAction(new TripsViewArgs.Overview(tripId, (String) null, (List) null, false, (Map) null, 30, (DefaultConstructorMarker) null))));
    }

    @Override // com.expedia.bookings.androidcommon.navigation.TripsNavigationEventProducer
    public void navigate(@NotNull TripsAction action) {
        Intrinsics.checkNotNullParameter(action, "action");
        singletonNavigateToTrips.mo18675p(new Event<>(action));
    }
}
