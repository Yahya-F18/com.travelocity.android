package com.expedia.bookings.data.sdui.trips;

import com.expedia.bookings.data.sdui.SDUIAnalytics;
import com.expedia.bookings.data.sdui.SDUIAnalyticsExtensionsKt;
import com.expedia.bookings.data.sdui.trips.SDUITripsSideEffectsAction;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import s30.TripsActionFields;
import s30.TripsNavigateToViewAction;
import s30.TripsOpenRequestSystemNotificationDialogAction;
import s30.TripsSideEffectAction;

/* compiled from: SDUITripsSideEffectActionFactory.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUITripsSideEffectActionImpl;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsSideEffectActionFactory;", "<init>", "()V", "Ls30/dm;", "action", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsSideEffectsAction;", "create", "(Ls30/dm;)Lcom/expedia/bookings/data/sdui/trips/SDUITripsSideEffectsAction;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class SDUITripsSideEffectActionImpl implements SDUITripsSideEffectActionFactory {
    @Override // com.expedia.bookings.data.sdui.trips.SDUITripsSideEffectActionFactory
    public SDUITripsSideEffectsAction create(@NotNull TripsSideEffectAction action) {
        Intrinsics.checkNotNullParameter(action, "action");
        SDUIAnalytics sDUIAnalytics$default = SDUIAnalyticsExtensionsKt.toSDUIAnalytics$default(action.getTripsActionFields().getAnalytics().getUisPrimeClientSideAnalytics(), null, 1, null);
        boolean enabledForOfflineView = action.getTripsActionFields().getEnabledForOfflineView();
        TripsActionFields tripsActionFields = action.getTripsActionFields();
        TripsOpenRequestSystemNotificationDialogAction tripsOpenRequestSystemNotificationDialogAction = action.getTripsOpenRequestSystemNotificationDialogAction();
        TripsNavigateToViewAction tripsNavigateToViewAction = action.getTripsNavigateToViewAction();
        if (tripsNavigateToViewAction != null) {
            return SDUITripsSideEffectActionExtensionsKt.toSDUITripsSideEffectsAction(tripsNavigateToViewAction, sDUIAnalytics$default, enabledForOfflineView);
        }
        if (tripsActionFields != null) {
            return new SDUITripsSideEffectsAction.TripsActionFields(sDUIAnalytics$default, enabledForOfflineView);
        }
        if (tripsOpenRequestSystemNotificationDialogAction != null) {
            return new SDUITripsSideEffectsAction.OpenRequestSystemNotificationDialogAction(sDUIAnalytics$default, enabledForOfflineView);
        }
        return null;
    }
}
