package com.expedia.bookings.data.sdui.trips;

import com.expedia.bookings.data.sdui.SDUIAnalytics;
import com.expedia.bookings.data.sdui.trips.SDUITripsAction;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import s30.TripsFullScreenDialog;
import s30.TripsOpenFullScreenDialogAction;

/* compiled from: SDUITripsFullScreenDialogActionFactory.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J'\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUITripsFullScreenDialogActionFactoryImpl;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsFullScreenDialogActionFactory;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsFullScreenDialogFactory;", "tripsFullScreenDialogFactory", "<init>", "(Lcom/expedia/bookings/data/sdui/trips/SDUITripsFullScreenDialogFactory;)V", "Ls30/ch;", "action", "Lcom/expedia/bookings/data/sdui/SDUIAnalytics;", "analytics", "", "enabledForOfflineView", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsAction$OpenFullScreenDialogAction;", "create", "(Ls30/ch;Lcom/expedia/bookings/data/sdui/SDUIAnalytics;Z)Lcom/expedia/bookings/data/sdui/trips/SDUITripsAction$OpenFullScreenDialogAction;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsFullScreenDialogFactory;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class SDUITripsFullScreenDialogActionFactoryImpl implements SDUITripsFullScreenDialogActionFactory {

    @NotNull
    private final SDUITripsFullScreenDialogFactory tripsFullScreenDialogFactory;

    public SDUITripsFullScreenDialogActionFactoryImpl(@NotNull SDUITripsFullScreenDialogFactory tripsFullScreenDialogFactory) {
        Intrinsics.checkNotNullParameter(tripsFullScreenDialogFactory, "tripsFullScreenDialogFactory");
        this.tripsFullScreenDialogFactory = tripsFullScreenDialogFactory;
    }

    @Override // com.expedia.bookings.data.sdui.trips.SDUITripsFullScreenDialogActionFactory
    @NotNull
    public SDUITripsAction.OpenFullScreenDialogAction create(@NotNull TripsOpenFullScreenDialogAction action, @NotNull SDUIAnalytics analytics, boolean enabledForOfflineView) {
        TripsFullScreenDialog tripsFullScreenDialog;
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        TripsOpenFullScreenDialogAction.Dialog dialog = action.getDialog();
        return new SDUITripsAction.OpenFullScreenDialogAction(analytics, enabledForOfflineView, (dialog == null || (tripsFullScreenDialog = dialog.getTripsFullScreenDialog()) == null) ? null : this.tripsFullScreenDialogFactory.create(tripsFullScreenDialog));
    }
}
